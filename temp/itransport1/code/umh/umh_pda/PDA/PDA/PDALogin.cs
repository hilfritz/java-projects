// <copyright file="PDALogin.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA
{
    using System;
    using System.Collections.Generic;
    using System.ComponentModel;
    using System.Data;
    using System.Drawing;
    using System.IO;
    using System.Text;
    using System.Windows.Forms;
    using PDA.MessageTypes;
    using Share;

    /// <summary>
    /// User log in screen
    /// </summary>
    public partial class PDALogin : Form
    {
        // Screen layout
        private PDAWO woSelScrn = null;
        private DelegateDataReceived loginDataReceived;

        public PDALogin()
        {
            try
            {
                Common.AppRunning = true;
                log4net.Config.XmlConfigurator.Configure(new FileInfo(Shared.UIlogConfigPath));
                InitializeComponent();
                this.DefaultStyle();

                Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:PDALogin:Login:Start----->");
                Common.SetCurrentScrn(Common.Screen.LOGIN);

                Shared.LoadConfigFile();
                Common.Initialization();
                
                if (!Shared.TEST())
                    Shared.Connect();

                Application.DoEvents();

                Common.SocketController = new SocketController();
                ReceivedDataPackets.PassControl(this);

                this.CreatForms();
                this.SubscribeEvents();

                ////Common._RFIDIntf = new RFIDIntf(this);
                // Map the Left HB (28) to the Left Menu button (112)
                Shared.KeyMap(28, 112, 1);
                Shared.KeyMap(29, 112, 1);

                // Map the Right HB (29) to the Right Menu button (113)
                ////Shared.KeyMap(29, 113, 1);

                Common.DisableClock();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDALogin:Login:" + ex.Message);
            }
        }

        public delegate void DelegateDataReceived(string str);

        public DelegateDataReceived LoginDataReceived
        {
            get { return this.loginDataReceived; }
            set { this.loginDataReceived = value; }
        }

        public PDAWO WOSelScrn
        {
            get { return this.woSelScrn; }
            set { this.woSelScrn = value; }
        }

        #region Form style
        // Defalt style
        public void DefaultStyle()
        {
            this.FirstLoginStyle();
        }

        // Styles
        private void FirstLoginStyle()
        {
            this.labelInfo.Text = string.Empty;
        }

        private void ReturnLoginStyle(string message)
        {
            this.labelInfo.Text = message;
        }
        #endregion Form style

        #region Forms structure
        private void CreatForms()
        {
            try
            {
                this.WOSelScrn = new PDAWO();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDALogin:CreateForms: " + ex.Message);
            }
        }
        #endregion Forms structure

        #region Event actions
        private void SubscribeEvents()
        {
            this.SubscribeWOEvents();
            this.LoginDataReceived = new DelegateDataReceived(this.OnDataReceived);
            this.Closed += new EventHandler(this.PDALogin_Closed);
        }

        private void PDALogin_Closed(object sender, EventArgs e)
        {
            try
            {
                Common.RemoveCurrentScrn();

                if (Common.SocketController.ConnSocket.ClientSocket != null)
                {
                    Common.SocketController.ConnSocket.ClientSocket.Close();
                    Common.SocketController.ConnSocket.ClientSocket = null;
                }

                if (Common.SocketController != null)
                    Common.SocketController.Dispose();

                Shared.Disconnect();

                if (Common.RFIDIntf != null)
                {
                    Common.RFIDIntf.CloseIntf();
                    Common.RFIDIntf = null;
                }

                Shared.DefaultKeyMap();
                Common.EnableClock();
                Common.AppRunning = false;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDALogin:PDALogin_Closed:" + ex.Message);
            }
        }

        private void OnDataReceived(string msg)
        {
            Message message = new Message(msg);

            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDALogin:OnDataReceived:" + message.Header.ToString());
            switch (message.Header)
            {
                case Message.HEADER.SERVERACK:
                    break;

                case Message.HEADER.SERVERNACK:
                    break;

                case Message.HEADER.LOGINSUCCESS:
                    Common.LoginSuccess = true;
                    LoginSuccess loginSuccess = new LoginSuccess();
                    loginSuccess = LoginSuccess.GetObj(message.Content);

                    Common.SessionID = loginSuccess.SessionID;
                    Common.LoginDateTime = loginSuccess.CurrentDT;
                    Shared.LEVEL = loginSuccess.LogLevel;
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:PDALogin:OnDataReceived:Session ID:" + Common.SessionID);
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:PDALogin:OnDataReceived:Login DateTime:" + Common.DTForm(Common.LoginDateTime));
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:PDALogin:OnDataReceived:Logging Level:" + Shared.LEVEL.ToString());

                    if (loginSuccess.SessionDuration <= 0)
                    {
                        Common.SessionDuration = 30;
                        Shared.PDALogger(Shared.LOGLEVEL.ERROR, string.Format("PDA:PDALogin:OnDataReceived:Session Duration:Received:{0}, Set:{1}.", loginSuccess.SessionDuration, Common.SessionDuration));
                    }
                    else
                    {
                        Common.SessionDuration = loginSuccess.SessionDuration;
                        Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:PDALogin:OnDataReceived:Session Duration:" + Common.SessionDuration.ToString());
                    }

                    if (loginSuccess.SendFQ <= 0)
                    {
                        Common.SendingLoopFQ = 1;
                        Shared.PDALogger(Shared.LOGLEVEL.ERROR, string.Format("PDA:PDALogin:OnDataReceived:Sending Frequency:Received:{0}, Set:{1}.", loginSuccess.SendFQ, Common.SendingLoopFQ));
                    }
                    else
                    {
                        Common.SendingLoopFQ = loginSuccess.SendFQ;
                        Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:PDALogin:OnDataReceived:Sending Frequency:" + Common.SendingLoopFQ.ToString());
                    }

                    Common.SocketController.UpdateTimer(Common.SendingLoopFQ);
                    Common.UpdateDT(Common.LoginDateTime, 10);
                    Common.ActivateTimer();

                    if (Common.MsgScrn != null) Common.MsgScrn.DialogResult = DialogResult.Ignore;
                    this.ShowWOSearchScreen();
                    break;

                case Message.HEADER.LOGINFAIL:
                    LoginFail loginFail = new LoginFail();
                    loginFail = LoginFail.GetObj(message.Content);
                    Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, loginFail.Message);
                    break;

                case Message.HEADER.LOGINFAIL1:
                    break;

                case Message.HEADER.LOGINFIAL2:
                    break;

                case Message.HEADER.SESSIONTIMEOUT:
                    this.OnLogoutRequest("TIMEOUT", EventArgs.Empty);
                    break;
            }
        }

        private void SubscribeWOEvents()
        {
            try
            {
                Common.LogoutRequest += new EventHandler(this.OnLogoutRequest);
                this.WOSelScrn.LogoutRequest += new EventHandler(this.OnLogoutRequest);
                this.WOSelScrn.Closed += new EventHandler(this.WOSelScrn_Closed);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDALogin:SubscribeWOEvents:" + ex.Message);
            }
        }

        private void OnLogoutRequest(object sender, EventArgs e)
        {
            try
            {
                Common.LoginSuccess = false;
                Common.SessionID = string.Empty;
                Common.SocketController.DisableTimer();
                Common.DeactivateTimer();

                FileInfo file = new FileInfo(Shared.OutboxPath);
                FileInfo bfile = new FileInfo(Shared.BackupPath);
                while (Common.CMWOQueue.Count > 0 || Common.PMWOQueue.Count > 0)
                {
                    lock (Common.OutboxListLocker)
                    {
                        if (Common.CMWOQueue.Count > 0)
                        {   // Queue CM WO into OutboxList.xml
                            if (Common.QueueCMWO(file, Common.CMWOQueue.Peek()))
                            {
                                Common.CMWOQueue.Dequeue();
                                continue;
                            }
                            else if (Common.QueueCMWO(bfile, Common.CMWOQueue.Peek()))
                            {
                                Common.CMWOQueue.Dequeue();
                                continue;
                            }
                            else
                            {
                                Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:PDALogin:OnLogoutRequest:Fail to save CMWO {0}.", Common.CMWOQueue.Peek().WONumber));
                                Common.CMWOQueue.Dequeue();
                                continue;
                            }
                        }

                        if (Common.PMWOQueue.Count > 0)
                        {   // Queue PM WO into OutboxList.xml
                            if (Common.QueuePMWO(file, Common.PMWOQueue.Peek()))
                            {
                                Common.PMWOQueue.Dequeue();
                                continue;
                            }
                            else if (Common.QueuePMWO(bfile, Common.PMWOQueue.Peek()))
                            {
                                Common.PMWOQueue.Dequeue();
                                continue;
                            }
                            else
                            {
                                Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:PDALogin:OnLogoutRequest:Fail to save PMWO {0}.", Common.PMWOQueue.Peek().WONumber));
                                Common.PMWOQueue.Dequeue();
                            }
                        }
                    }
                }

                switch (((string)sender).ToUpper())
                {
                    case "LOGOUT":
                        Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:PDALogin:OnLogoutRequest:LOG OUT.");
                        this.ReturnLoginStyle(Shared.LogoutMsg01);
                        Common.LoggingOut = true;
                        break;

                    case "TIMEOUT":
                        Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:PDALogin:OnLogoutRequest:SESSION TIME OUT.");
                        this.ReturnLoginStyle(Shared.LogoutMsg02);
                        if (this.WOSelScrn != null)
                        {
                            if (this.WOSelScrn.TaskScrnCM != null)
                            {
                                this.WOSelScrn.TaskScrnCM.Close();
                            }

                            if (this.WOSelScrn.TaskScrnPM != null)
                            {
                                this.WOSelScrn.TaskScrnPM.Close();
                            }

                            this.WOSelScrn.Close();
                        }

                        break;
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDALogin:OnLogoutRequest:" + ex.Message);
            }
        }

        private void WOSelScrn_Closed(object sender, EventArgs e)
        {
            this.Show();
            Common.RemoveCurrentScrn();
            this.WOSelScrn = null;
        }
        #endregion Event actions

        #region Control actions
        private void ClearTextBox()
        {
            this.textBoxUserID.Text = string.Empty;
            this.textBoxPwd.Text = string.Empty;
        }

        private void ButtonSignIn_Click(object sender, EventArgs e)
        {
            try
            {
                if (!Shared.TEST())
                {
                    if (this.textBoxUserID.Text.Equals(string.Empty))
                    {
                        Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.LoginMsg01);
                        this.labelInfo.Text = string.Empty;
                        return;
                    }
                    else if (this.textBoxPwd.Text.Equals(string.Empty))
                    {
                        Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.LoginMsg02);
                        this.labelInfo.Text = string.Empty;
                        return;
                    }
                }

                // Check whether the BackupList.xml exists and transfer the WOs to OutboxList.xml
                FileInfo backupFile = new FileInfo(Shared.BackupPath);
                FileInfo outboxFile = new FileInfo(Shared.OutboxPath);
                lock (Common.OutboxListLocker)
                {
                    Common.ImportWORecords(backupFile, outboxFile);
                }

                // Send Login message
                LoginRequest loginrequest;
                if (Shared.FullEncryption)
                    loginrequest = new LoginRequest(textBoxUserID.Text, textBoxPwd.Text);
                else
                    loginrequest = new LoginRequest(DES.Encrypt(textBoxUserID.Text), DES.Encrypt(textBoxPwd.Text));

                this.ClearTextBox();

                #region Debug code
                ////Message message = new Message(Message.HEADER.LOGINREQUEST, loginfo.ToString());
                ////clearTextBox();
                ////Shared.PDALogger(Shared.LOGLEVEL.DEBUG, message.ToString());

                ////string msgBytes = string.Empty;
                ////byte[] bytes_log = message.GetBytes();
                ////for (int i = 0; i < bytes_log.Length; i++)
                ////{
                ////    msgBytes += bytes_log[i].ToString() + ", ";
                ////}
                ////Shared.PDALogger(Shared.LOGLEVEL.DEBUG, msgBytes);
                #endregion Debug code

                if (Shared.TEST())
                {
                    LoginSuccess loginsuccess = new LoginSuccess();
                    loginsuccess.CurrentDT = DateTime.Now.AddHours(2);
                    loginsuccess.LogLevel = Shared.LOGLEVEL.DEBUG;
                    loginsuccess.SendFQ = 2;
                    loginsuccess.SessionDuration = 5;

                    SocketController.ActiveScrnQueue.Enqueue(Common.Screen.LOGIN);
                    Message testMessage = new Message(Message.HEADER.LOGINSUCCESS, loginsuccess.ToString());
                    ReceivedDataPackets.ParseMessage(testMessage.ToString());
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, testMessage.ToString());
                }
                else
                {
                    byte[] bytes = SendDataPackets.SetDataPackets(Message.HEADER.LOGINREQUEST, loginrequest.ToString());
                    if (bytes != null)
                    {
                        Common.SocketController.SendData(bytes, Common.Screen.LOGIN);
                        Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:PDALogin:ButtonSignIn_Click:Request to log in");
                        Common.DisplayMsgScrn();
                    }
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDALogin:ButtonSignIn_Click:" + ex.Message);
            }
        }

        private void ButtonExit_Click(object sender, EventArgs e)
        {
            Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:PDALogin:ButtonExit_Click:User exits application.");
            this.Close();
            this.Dispose();
        }
        #endregion Control actions

        #region Functions
        private void ShowWOSearchScreen()
        {
            if (this.WOSelScrn == null)
            {
                this.WOSelScrn = new PDAWO();
                this.SubscribeWOEvents();
            }

            Common.SetCurrentScrn(Common.Screen.WOSEARCH);
            this.WOSelScrn.DefaultStyle();
            this.WOSelScrn.Show();
            this.Hide();
        }
        #endregion Functions
    }
}