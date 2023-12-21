// <copyright file="SocketController.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA
{
    using System;
    using System.Collections;
    using System.Collections.Generic;
    using System.IO;
    using System.Text;
    using System.Threading;
    using System.Windows.Forms;
    using System.Xml;
    using Share;
    using PDA.MessageTypes;

    /// <summary>
    /// Implement the communication thread and resend timer and control the message stack, screen stack and screen queue
    /// </summary>
    public class SocketController
    {
        /// <summary>
        /// A list of data to be sent and stack structure ensures the immediate response for UI actions over backend WO re-sending
        /// </summary>
        public static Stack<byte[]> DataStack;

        /// <summary>
        /// A list of screens where the corresponding messages were sent. Use the same storing structure as DataStack
        /// </summary>
        public static Stack<Common.Screen> ActiveScrnStack;

        /// <summary>
        /// A list of screens by which the reply for the corresponding messages will be received.
        /// Queue structure is first-in-first-out, the same as querying flow
        /// </summary>
        public static Queue<Common.Screen> ActiveScrnQueue;

        public ConnSocket ConnSocket;
        public bool BGWaitForReplay = false;
        public long BGSendTickStamp = 0;
        private int BGSendTimeout = 0;
        private bool readingStage = true;

        private Thread threadSendData;
        private System.Threading.Timer oneSecondTimer;

        public static XMLProperty OutboxXML;

        /// <summary>
        /// Two cases to be reset to -1: WO resending times out; end of file has been reached.
        /// Two cases to be increased by 1: Reading of current WO encounters exception; SERVERNACK reply for resending of previous WO is received.
        /// Two cases to be initialized as 0: Timer triggers the resending process; reply for sending of UI WO is received.
        /// One case to keep the value: SERVERACK reply for resending or previous WO is received.
        /// </summary>
        private static int woIndex = -1;

        private int timerInterval = 1;
        private TimerCallback timerCB;
        private int resendInterval = 60;

        public SocketController()
        {
            try
            {
                DataStack = new Stack<byte[]>();
                ActiveScrnStack = new Stack<Common.Screen>();
                ActiveScrnQueue = new Queue<Common.Screen>();
                this.ConnSocket = new ConnSocket();

                lock (Common.OutboxListLocker)
                {
                    OutboxXML = new XMLProperty(Shared.OutboxPath, "WO");
                }

                this.timerCB = new TimerCallback(this.OneSecondTimer_Tick);
                this.oneSecondTimer = new System.Threading.Timer(timerCB, null, TimeSpan.FromMilliseconds(-1), TimeSpan.FromSeconds(this.timerInterval));

                this.threadSendData = new Thread(new ThreadStart(this.ThreadSendDataImplement));
                this.threadSendData.IsBackground = true;
                this.threadSendData.Start();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:SocketController:SocketController:" + ex.Message);
            }
        }

        public void Dispose()
        {
            this.oneSecondTimer.Dispose();
        }

        #region Timer
        public void ImmediateTimeout(bool readingStage)
        {
            this.readingStage = readingStage;
            this.BGSendTimeout = 0;
        }

        public void UpdateTimer(int min)
        {
            this.resendInterval = min * 60;
            this.EnableTimer();
        }

        public void EnableTimer()
        {
            this.oneSecondTimer.Change(TimeSpan.FromSeconds(this.timerInterval), TimeSpan.FromSeconds(this.timerInterval));
        }

        public void DisableTimer()
        {
            this.oneSecondTimer.Change(TimeSpan.FromMilliseconds(-1), TimeSpan.FromSeconds(this.timerInterval));
        }

        private void OneSecondTimer_Tick(object sender)
        {
            try
            {
                if (Shared.TEST())
                {
                    if (Common.TickPassed % 10 == 0)
                    {
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:SocketController:ResendWOTimer_Tick:Time is up");
                    }
                }
                else
                {
                    if (this.BGWaitForReplay)
                    {   // Even if the resendInterval is very short, timer will not send the pending WO before the BGWaitForReply has been cleared.
                        if (Common.TickPassed - this.BGSendTickStamp >= this.BGSendTimeout)
                        {
                            this.BGWaitForReplay = false;
                            this.BGSendTickStamp = 0;
                            woIndex = -1;
                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:SocketController:OneSecondTimer_Tick:Request timeout.");

                            if (this.readingStage && ActiveScrnQueue.Count > 0)
                            {
                                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:SocketController:OneSecondTimer_Tick:Remove ActiveScrnQueue screen {0}.", ActiveScrnQueue.Peek().ToString()));
                                ActiveScrnQueue.Dequeue();
                            }
                        }
                    }
                    else if (this.resendInterval <= 0)
                    {
                        string message = string.Format("PDA:SocketController:OneSecondTimer_Tick:resendInterval was {0}.", this.resendInterval);
                        this.resendInterval = 60;
                        message += string.Format("Value is reset to {0} seconds.", this.resendInterval);
                        Shared.PDALogger(Shared.LOGLEVEL.ERROR, message);
                    }
                    else if (Common.TickPassed % this.resendInterval == 0)
                    {
                        this.BGSendTickStamp = 0;
                        this.BGSendTimeout = Common.BGReplyTimeout;
                        this.readingStage = true;
                        this.AppendWO();
                    }
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:SocketController:OneSecondTimer_Tick:" + ex.Message);
            }
        }
        #endregion Timer

        #region WO Resend
        /// <summary>
        /// Send only one WO at a time, if one WO is sent successfully (i.e. replies are received from backend), second WO will be sent, 
        /// otherwise timer will hold for another one minute.
        /// </summary>
        public void AppendWO()
        {
            try
            {
                this.DisableTimer();

                lock (Common.OutboxListLocker)
                {
                    if (!Common.LoginSuccess)
                    {
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:SocketController:AppendWO:Application is not logged in.");
                        return;
                    }

                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:SocketController:AppendWO:Resend pending WOs");

                    FileInfo file = new FileInfo(Shared.OutboxPath);
                    DirectoryInfo directory = file.Directory;
                    if (!directory.Exists)
                    {
                        Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:SocketController:AppendWO:{0} is not found.", directory.ToString()));
                        Directory.CreateDirectory(directory.ToString());
                    }

                    if (!file.Exists)
                    {
                        XmlDocument doc = new XmlDocument();
                        XmlNode wosNode = doc.CreateElement("WOs");
                        doc.AppendChild(wosNode);
                        doc.Save(file.FullName);
                        this.EnableTimer();
                        return;
                    }

                    // Initialize the index as 0 when the sending of WO starts.
                    // Otherwise will follow the previous index and append the WOs.
                    if (woIndex < 0) woIndex = 0;

                    while (true)
                    {
                        XmlNode selectedNode = OutboxXML.GetNode(woIndex);
                        if (selectedNode != null)
                        {
                            string woString = string.Empty;
                            string woJsonString = string.Empty;
                            Common.LastBGSentWOID = selectedNode.Attributes[0].Value;
                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:SocketController:AppendWO:" + Common.LastBGSentWOID);

                            woString = Common.LoadOutboxWO(file, selectedNode.Attributes[0].Value);
                            if (!woString.Equals(string.Empty))
                            {
                                woJsonString = woString.Split('|')[1];
                                Message message = new Message(woJsonString);
                                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:SocketController:AppendWO:WO Type:" + woString.Split('|')[0]);
                                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:SocketController:AppendWO:WO JsonString:" + message.Content);

                                if (woString.Split('|')[0].Equals("CM"))
                                {
                                    CMWOSubmit cmwosubmit = new CMWOSubmit();
                                    cmwosubmit = CMWOSubmit.GetObj(message.Content);
                                    Common.LastBGSentCMWO = cmwosubmit.GetCMWO();
                                }
                                else
                                {
                                    PMWOSubmit pmwosubmit = new PMWOSubmit();
                                    pmwosubmit = PMWOSubmit.GetObj(message.Content);
                                    Common.LastBGSentPMWO = pmwosubmit.GetPMWO();
                                }

                                byte[] bytes = SendDataPackets.SetDataPackets(woJsonString);
                                if (bytes != null)
                                {
                                    Common.SocketController.SendData(bytes, Common.Screen.BACKGROUND);
                                    break;
                                }
                            }
                            else woIndex++;
                        }
                        else
                        {
                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:SocketController:AppendWO:No pending valid WOs.");
                            woIndex = -1;
                            break;
                        }
                    }
                }

                this.EnableTimer();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:SocketController:AppendWO:" + ex.Message);
            }
        }

        /// <summary>
        /// Ensure there is always only one WO been resent from the background.<para/>
        /// <para/>
        /// If this resending is firstly triggered by submission of WO from UI,
        /// the function blocks the background sending by disabling the timer;<para/>
        /// If this resending is firstly triggered by submission of WO from BG,
        /// the function blocks the resending of pending WOs by setting woIndex as positive in AppendWO().
        /// </summary>
        /// <param name="bgWOSubmission">reply for background WO submission</param>
        /// <param name="removeLastWO">last WO is successfully sent</param>
        public void SendNextWO(bool bgWOSubmission, bool removeLastWO)
        {
            this.DisableTimer();

            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:SocketController:SendNextWO:last sent WO:" + Common.LastUISentWOID);

            lock (Common.OutboxListLocker)
            {
                if (bgWOSubmission)
                {   // ACK or NACK for background submission received.
                    FileInfo file = new FileInfo(Shared.OutboxPath);
                    if (Common.ExistenceCheck(file, Common.LastBGSentWOID))
                    {
                        Common.RemoveWO(file, Common.LastBGSentWOID);
                        OutboxXML.ReloadXMLProperty();
                    }
                    else
                    {
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:SocketController:SendNextWO:WO {0} doesn't exist in {1}.", Common.LastUISentWOID, file.Name));
                    }

                    if (!removeLastWO)
                    {   // NACK for background submission received.
                        file = new FileInfo(Shared.NACKPath);
                        if (Common.LastBGSentCMWO != null)
                        {
                            Common.QueueCMWO(file, Common.LastBGSentCMWO);
                            Common.LastBGSentCMWO = null;
                        }

                        if (Common.LastBGSentPMWO != null)
                        {
                            Common.QueuePMWO(file, Common.LastBGSentPMWO);
                            Common.LastBGSentPMWO = null;
                        }
                    }

                    this.AppendWO();
                }
                else
                {   // ACK or NACK for UI submission received.
                    if (woIndex < 0)
                    {
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:SocketController:SendNextWO:Resending triggered by UI submission.");
                        this.AppendWO();   // Backend resending has not started yet.
                    }
                    else
                    {
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:SocketController:SendNextWO:Resending has already triggered by BG timer.");
                        this.EnableTimer();
                    }
                }
            }
        }
        #endregion WO Resend

        #region Connection
        public void SendData(byte[] bytes, Common.Screen screen)
        {
            try
            {
                if (bytes != null)
                {
                    DataStack.Push(bytes);
                    ActiveScrnStack.Push(screen);
                    switch (screen)
                    {
                        case Common.Screen.BACKGROUND:
                            this.BGSendTickStamp = Common.TickPassed;
                            this.BGWaitForReplay = true;
                            break;

                        case Common.Screen.UNKNOWN:
                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:SocketController:SendData:screen:" + screen.ToString());
                            break;

                        default:
                            Common.UIWaitForReply = true;
                            break;
                    }

                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:SocketController:SendData:item added.");
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:SocketController:SendData:" + ex.Message);
            }
        }

        private void ThreadSendDataImplement()
        {
            try
            {
                ConnSocket.DataReceived += new EventHandler(this.ConnSocket_dataReceived);

                while (Common.AppRunning)
                {
                    if (DataStack.Count > 0)
                    {
                        // TODO: shif the radio check and pinging server to a separate thread and monitor the connection.
                        ////if (Shared.radioConnected())
                        {
                            ////int result = Shared.ping(Shared.IPAddress, Shared.pingTimeout);
                            ////Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:SocketController:_ThreadSendDataImplement:Ping time:" + result.ToString());
                            ////if (result != 0)
                            {
                                while (DataStack.Count > 0)
                                {
                                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:SocketController:ThreadSendDataImplement:{0} item(s), start sending.", DataStack.Count));

                                    if (this.ConnSocket.StartToSendData(DataStack.Peek()))
                                    {
                                        if (ActiveScrnStack.Count > 0)
                                        {
                                            ActiveScrnQueue.Enqueue(ActiveScrnStack.Peek());
                                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:SocketController:ThreadSendDataImplement:item sent from {0}.", ActiveScrnStack.Peek().ToString()));
                                            ActiveScrnStack.Pop();
                                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:SocketController:ThreadSendDataImplement:ActiveScrnStack number:{0}.", ActiveScrnStack.Count.ToString()));
                                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:SocketController:ThreadSendDataImplement:ActiveScrnQueue number:{0}.", ActiveScrnQueue.Count.ToString()));
                                        }

                                        if (DataStack.Count > 0)
                                        {
                                            DataStack.Pop();
                                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:SocketController:ThreadSendDataImplement:Removed data from DataStack.");
                                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:SocketController:ThreadSendDataImplement:DataStack number:{0}.", DataStack.Count.ToString()));
                                        }
                                    }

                                    Application.DoEvents();
                                    Thread.Sleep(300);
                                }
                            }
                        }
                    }

                    Thread.Sleep(1000);
                }
            }
            catch (ThreadAbortException)
            {
                Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:SocketController:ThreadSendDataImplement:Main application is closed and thread is aborted.");
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:SocketController:ThreadSendDataImplement:" + ex.Message);
            }
        }

        private void ConnSocket_dataReceived(object sender, EventArgs e)
        {
            string str = (string)sender;
            ReceivedDataPackets.ParseMessage(str);
        }
        #endregion Connection
    }
}
