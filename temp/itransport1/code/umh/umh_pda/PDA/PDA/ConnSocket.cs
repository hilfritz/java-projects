// <copyright file="ConnSocket.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA
{
    using System;
    using System.Collections.Generic;
    using System.Net;
    using System.Net.Sockets;
    using System.Text;
    using System.Threading;
    using System.Windows.Forms;
    using PDA.MessageTypes;
    using Share;

    /// <summary>
    /// Class directly related to socket connection, including sending and receiving messages from the socket.
    /// </summary>
    public class ConnSocket
    {
        private IPEndPoint remoteEndPoint;
        private Socket clientSocket = null;
        private AsyncCallback connectCallBack;
        private IAsyncResult connAsynResult = null;
        private AutoResetEvent autoReset = new AutoResetEvent(false);
        
        private AsyncCallback pfnCallBack = null;
        private IAsyncResult asynResult = null;
        private SocketPacket socketPacket = null;

        private System.Threading.Timer connTimer;
        private System.Threading.TimerCallback connTimerCB;

        private byte[] receivedData = null;
        private string receivedStr = string.Empty;

        private DateTime lastReadDT = Common.DTForm(string.Empty);
        private byte[] lastSentBytes = null;

        public ConnSocket()
        {
            IPAddress ipAd = System.Net.IPAddress.Parse(Shared.IPAddress);
            this.remoteEndPoint = new IPEndPoint(ipAd, Shared.PortNumber);
            Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:ConnSocket:ConnSocket:IPAddress: {0}, Port: {1}.", Shared.IPAddress, Shared.PortNumber.ToString()));

            this.connectCallBack = new AsyncCallback(this.ConnectedCallBack);
            this.connTimerCB = new System.Threading.TimerCallback(this.ConnTimer_Tick);
            this.connTimer = new System.Threading.Timer(connTimerCB, null, TimeSpan.FromMilliseconds(-1), TimeSpan.FromSeconds(Common.SocketConnTimeout));
        }

        public static event EventHandler DataReceived;

        public Socket ClientSocket
        {
            get { return this.clientSocket; }
            set { this.clientSocket = value; }
        }

        #region Timers
        private void EnableTimer()
        {
            this.connTimer.Change(TimeSpan.FromSeconds(Common.SocketConnTimeout), TimeSpan.FromSeconds(Common.SocketConnTimeout));
        }

        private void DisableTimer()
        {
            this.connTimer.Change(TimeSpan.FromMilliseconds(-1), TimeSpan.FromSeconds(Common.SocketConnTimeout));
        }

        private void ConnTimer_Tick(object sender)
        {
            this.DisableTimer();
            this.clientSocket.Close();
            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ConnSocket:ConnTimer_Tick:Socket connection request time out.");
        }
        #endregion Timer

        #region Connection
        /// <summary>
        /// Check the socket status before the data is sent and attempt to reconnect the socket if it is not created and connected.
        /// </summary>
        /// <param name="bytes">bytes to be sent</param>
        /// <returns>boolean result</returns>
        public bool StartToSendData(byte[] bytes)
        {
            try
            {
                if (this.clientSocket == null)
                    this.ConnectSocket();

                if (this.clientSocket != null)
                    return this.SendData(bytes);
                else
                    throw new Exception("Cannot establish the socket connection.");
            }
            catch (SocketException ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:ConnSocket:StartToSendDate:" + ex.Message);
                this.ConnectionException(false);
                return false;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:ConnSocket:StartToSendDate:" + ex.Message);
                this.ConnectionException(false);
                return false;
            }
        }

        /// <summary>
        /// Establish the connection
        /// </summary>
        private void ConnectSocket()
        {
            try
            {
                Shared.Connect();

                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ConnSocket:ConnectSocket:Connecting...");
                this.EnableTimer();
                this.clientSocket = new Socket(AddressFamily.InterNetwork, SocketType.Stream, ProtocolType.Tcp);

                // Use WaitOne() to block the original thread
                this.connAsynResult = this.clientSocket.BeginConnect(this.remoteEndPoint, this.connectCallBack, this.clientSocket);
                this.autoReset.WaitOne();

                // Can also use direct connect to block the original thread
                ////this.clientSocket.Connect(this.remoteEndPoint);
                ////this.DisableTimer();
                ////Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ConnSocket:ConnectSocket:Socket connected.");
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:ConnSocket:ConnectSocket:" + ex.Message);
                this.clientSocket = null;
            }
        }

        private void ConnectedCallBack(IAsyncResult asynResult)
        {
            try
            {
                this.DisableTimer();
                this.clientSocket = (Socket)asynResult.AsyncState;
                this.clientSocket.EndConnect(asynResult);
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ConnSocket:ConnectedCallBack:Socket connected.");
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:ConnSocket:ConnectedCallBack:" + ex.Message);
                this.clientSocket = null;
            }
            finally
            {
                this.autoReset.Set();
            }
        }
        #endregion Connection

        #region Sending
        /// <summary>
        /// Send the bytes through the socket and wait for the reply from the back-end
        /// </summary>
        /// <param name="bytes">bytes to sent</param>
        /// <returns>boolean result</returns>
        private bool SendData(byte[] bytes)
        {
            try
            {
                this.clientSocket.Send(bytes);
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ConnSocket:SendData:" + Encoding.ASCII.GetString(bytes, 0, bytes.Length));

                this.lastSentBytes = new byte[bytes.Length];
                this.receivedStr = string.Empty;
                bytes.CopyTo(this.lastSentBytes, 0);

                // The user is at logging out process and this the last message in the stack.
                if (Common.LoggingOut && SocketController.DataStack.Count == 1)
                {
                    this.ConnectionException(false);
                    Common.LoggingOut = false;
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:ConnSocket:SendData:Logged out.");
                    return false;
                }
                else
                {
                    this.WaitForData();
                    return true;
                }
            }
            catch (SocketException ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:ConnSocket:SendData:SocketException:" + ex.Message);
                this.ConnectionException(false);
                return false;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:ConnSocket:SendData:" + ex.Message);
                this.ConnectionException(false);
                return false;
            }
        }

        /// <summary>
        /// Resend the bytes if SERVERNACK is received (not used)
        /// the message can only be re-sent once.
        /// </summary>
        /// <param name="bytes">bytes to be re-sent</param>
        public void ResendData(byte[] bytes)
        {
            try
            {
                if (Common.MsgScrn != null)
                    Common.MsgScrn.ExtendTime(10);
                this.clientSocket.Send(bytes);
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ConnSocket:ResendData:" + Encoding.ASCII.GetString(bytes, 0, bytes.Length));

                this.lastSentBytes = null;
                this.WaitForData();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:ConnSocket:ResendData:" + ex.Message);
                this.ConnectionException(false);
            }
        }
        #endregion Sending

        #region Reading
        /// <summary>
        /// Wait for the data from back-end using Asynchronous call back
        /// </summary>
        private void WaitForData()
        {
            try
            {
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ConnSocket:WaitForData.");
                if (this.pfnCallBack == null)
                {
                    this.pfnCallBack = new AsyncCallback(this.OnDataReceived);
                }

                this.socketPacket = new SocketPacket();
                this.socketPacket.ClientSocket = this.clientSocket;
                this.asynResult = this.clientSocket.BeginReceive(this.socketPacket.DataBuffer, 0, this.socketPacket.DataBuffer.Length, SocketFlags.None, this.pfnCallBack, this.socketPacket);
            }
            catch (SocketException ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:ConnSocket:WaitForData:Socket Exception:" + ex.Message);
                this.ConnectionException(true);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:ConnSocket:WaitForData:" + ex.Message);
                this.ConnectionException(true);
            }
        }

        /// <summary>
        /// Event handler when data is received.<para/>
        /// The message will be appended after data received previously and validation check is applied.<para/>
        /// If the message is validated, following event will be triggered,<para/>
        /// otherwise the application will continue to wait for data.
        /// </summary>
        /// <param name="asyn">Asynchronous result</param>
        private void OnDataReceived(IAsyncResult asyn)
        {
            try
            {
                SocketPacket theSockId = (SocketPacket)asyn.AsyncState;
                theSockId.ClientSocket.EndReceive(asyn);
                this.receivedData = this.GetBytes(theSockId.DataBuffer);

                if (this.receivedData != null)
                {
                    ////logAsString(this._ReceivedData);

                    this.receivedStr += Encoding.ASCII.GetString(this.receivedData, 0, this.receivedData.Length);

                    if (SocketController.ActiveScrnQueue.Count > 0)
                    {
                        if (!this.receivedStr.Equals(string.Empty))
                        {
                            if (this.MsgCheck(this.receivedStr))
                            {   // The receiving process stops when the whole session times out 
                                // or a valid message is received.
                                // Otherwise the message will be appended.
                                string message = this.receivedStr;
                                this.receivedStr = string.Empty;

                                if (Shared.NetworkTest1()) return;
                                else if (Shared.NetworkTest2()) throw new Exception("Testing exception.");

                                this.lastSentBytes = null;

                                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ConnSocket:OnDataReceived:Valid message received.");
                                DataReceived.Invoke((object)message, new EventArgs());

                                ////if (this._clientSocket != null)
                                ////{
                                ////    this._clientSocket.Close();
                                ////    this._clientSocket = null;
                                ////}
                            }
                            else this.WaitForData();
                        }
                        else this.WaitForData();
                    }
                    else
                    {
                        if (!this.receivedStr.Equals(string.Empty))
                        {
                            this.receivedStr = string.Empty;
                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ConnSocket:OnDataReceived:Message received after timeout.");
                        }
                    }
                }
            }
            catch (ObjectDisposedException ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:ConnSocket:OnDataReceived:Socket has been closed.\n" + ex.Message);
                this.ConnectionException(true);
            }
            catch (SocketException ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:ConnSocket:OnDataReceived:Socket Exception:" + ex.Message);
                this.ConnectionException(true);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:ConnSocket:OnDataReceived:" + ex.Message);
                this.ConnectionException(true);
            }
        }

        /// <summary>
        /// Trim the byte array and delete the 0x0 on the two sides.
        /// </summary>
        /// <param name="input">raw bytes received</param>
        /// <returns>trimmed bytes</returns>
        private byte[] GetBytes(byte[] input)
        {
            try
            {
                bool inside = false;
                int start = 0;
                int end = 0;

                for (int i = 0; i < input.Length; i++)
                {
                    if (inside)
                    {
                        if (input[i] == 0)
                        {
                            inside = false;
                            end = i;
                            break;
                        }
                        else if (i == input.Length - 1)
                        {
                            inside = false;
                            end = i + 1;
                            break;
                        }
                    }
                    else
                    {
                        if (input[i] != 0)
                        {
                            inside = true;
                            start = i;
                        }
                    }
                }

                if (end > start)
                {
                    byte[] output = new byte[end - start];
                    for (int i = 0; i < output.Length; i++)
                    {
                        output[i] = input[i + start];
                    }

                    return output;
                }
                else
                {
                    return null;
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:ConnSocket:GetBytes:" + ex.Message);
                return null;
            }
        }

        /// <summary>
        /// CRC check for the message assembled.
        /// </summary>
        /// <param name="msg">message string</param>
        /// <returns>boolean result</returns>
        private bool MsgCheck(string msg)
        {
            string message = string.Empty;
            if (Shared.FullEncryption)
                message = DES.Decrypt(msg);
            else
                message = msg;

            if (message.IndexOf((char)0x1f) < 0 || message.Split((char)0x1f).Length != 3)
            {
                return false;
            }

            Message msgObject = new Message(message);
            string calCheckSum = msgObject.CalculateCRC();
            if (calCheckSum.Equals(msgObject.CheckSum.ToUpper()))
            {
                return true;
            }
            else
            {
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ConnSocket:MsgCheck:Original Checksum:" + msgObject.CheckSum);
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ConnSocket:MsgCheck:Calculated Checksum:" + calCheckSum);
                return false;
            }
        }

        /// <summary>
        /// Assemble the bytes into string and log into the file
        /// </summary>
        /// <param name="bytes">byte array</param>
        private void LogAsString(byte[] bytes)
        {
            string result = string.Empty;
            for (int i = 0; i < bytes.Length; i++)
            {
                result += bytes[i].ToString() + ",";
            }

            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ConnSocket:LogAsString:" + result);
        }
        #endregion Reading

        #region Exception
        /// <summary>
        /// Exception handling method when any exception regarding the socket connection happens;<para/>
        /// - Remove the top screen from ActiveScreenStack;<para/>
        /// - Remove the top message from DataStack;<para/>
        /// - Clear the ActiveScreenQueue<para/>
        /// - Force the message screen to timeout and update the message screen to ACK style.
        /// <para/>
        /// Ensures the method can only be called at most once throught the sending and reading process.
        /// </summary>
        private void ConnectionException(bool readingStage)
        {
            try
            {
                if (SocketController.DataStack.Count > 0)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ConnSocket:ConnectionException:Removed data from DataStack.");
                    SocketController.DataStack.Pop();
                }

                if (SocketController.ActiveScrnStack.Count > 0)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:ConnSocket:ConnectionException:Remove ActiveScrnStack screen {0}.", SocketController.ActiveScrnStack.Peek()));
                    SocketController.ActiveScrnStack.Pop();
                }

                // Clear all the waiting screens when socket exception occurrs.
                // (Current flow tracks the stacks and queues closed and should not rely on this method to clear ActiveScrnQueue)
                // (However, it may be Uncommentted when the mismatching of message and waiting screen happens frequently)
                ////if (SocketController.ActiveScrnQueue.Count > 0)
                ////{
                ////    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ConnSocket:ConnectionException:clear active screen queue.");
                ////    SocketController.ActiveScrnQueue.Clear();
                ////}

                this.clientSocket = null;

                // If the exception happend during the Reading stage, the ActiveScrnQueue will be removed.
                if (Common.MsgScrn != null) Common.MsgScrn.ImmediateTimeout(readingStage);
                if (Common.SocketController != null) Common.SocketController.ImmediateTimeout(readingStage);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:ConnSocket:ConnectionException:" + ex.Message);
            }
        }
        #endregion Exception
    }
}
