// <copyright file="PDAMessage.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA
{
    using System;
    using System.Collections.Generic;
    using System.ComponentModel;
    using System.Data;
    using System.Drawing;
    using System.Text;
    using System.Windows.Forms;
    using PDA.MessageTypes;

    /// <summary>
    /// Message screen
    /// </summary>
    public partial class PDAMessage : Form
    {
        private int timeout = 0;
        private string scrnMsg = string.Empty;
        private string timeoutMsg = string.Empty;
        private int timepassed = 0;
        private Common.DefectCodes code = Common.DefectCodes.NULL;
        private ListView codeList = null;
        private string[] listItems = null;

        public delegate void OnItemSelectedDelegate(Common.DefectCodes code, string item);
        public event OnItemSelectedDelegate OnItemSelected;
        public event EventHandler OnMsgClosed;


        /// <summary>
        /// To indicate at which stage the Message screen times out, sending stage or reading stage.
        /// ActionScrnQueue will be dequeued at reading stage, otherwise it will not be dequeued.
        /// Self-timeout: true, 
        /// connection exception at reading stage: true, 
        /// connection exception at sending stage: false
        /// </summary>
        private bool readingStage = true;
        private Common.MsgScrnStyle style;

        public PDAMessage()
        {
            this.InitializeComponent();
            this.DefaultStyle();
        }

        public PDAMessage(Common.MsgScrnStyle style, string msg, string timeoutMsg, int time)
        {
            this.InitializeComponent();
            this.UpdateView(style, msg, timeoutMsg, time);
        }

        public PDAMessage(Common.MsgScrnStyle style, Common.DefectCodes code, string[] items)
        {
            this.InitializeComponent();
            this.UpdateView(style, code, items);
        }

        public void UpdateView(Common.MsgScrnStyle style, string msg, string timeoutMsg, int time)
        {
            try
            {
                this.scrnMsg = msg;
                this.timeoutMsg = timeoutMsg;
                this.timeout = time;
                this.style = style;

                switch (this.style)
                {
                    case Common.MsgScrnStyle.TEMP:
                        this.TempStyle();
                        break;
                    case Common.MsgScrnStyle.ACK:
                        this.ACKStyle();
                        break;
                    case Common.MsgScrnStyle.CONFIRM:
                        this.ConfirmStyle();
                        break;
                    case Common.MsgScrnStyle.REQUEST:
                        this.RequestStyle();
                        break;
                }
            }
            catch (Exception ex)
            {
                Share.Shared.PDALogger(Share.Shared.LOGLEVEL.ERROR, "PDA:PDAMessage:UpdateView:" + ex.Message);
            }
        }

        public void UpdateView(Common.MsgScrnStyle style, Common.DefectCodes code, string[] items)
        {
            try
            {
                this.scrnMsg = code.ToString();
                this.code = code;
                this.timeoutMsg = string.Empty;
                this.timeout = 0;
                if (items != null)
                {
                    this.listItems = new string[items.Length];
                    items.CopyTo(this.listItems, 0);
                }
                else
                {
                    this.listItems = null;
                }

                this.style = style;

                if (this.style == Common.MsgScrnStyle.LIST)
                {
                    this.ListStyle();
                }
                else
                {
                    Share.Shared.PDALogger(Share.Shared.LOGLEVEL.ERROR, "PDA:PDAMessage:UpdateView(List):Incorrect screen style:" + style.ToString());
                }
            }
            catch (Exception ex)
            {
                Share.Shared.PDALogger(Share.Shared.LOGLEVEL.ERROR, "PDA:PDAMessage:UpdateView(List):" + ex.Message);
            }
        }

        #region Form Style
        public void DefaultStyle()
        {
            this.ACKStyle();
        }

        private void TempStyle()
        {
            this.timerOneSec.Enabled = true;

            this.labelMsg.Text = this.scrnMsg;
            this.labelMsg.Location = Common.Scaler(new Point(25, 71));
            this.labelMsg.Size = Common.Scaler(new Size(190, 60));

            this.buttonYes.Visible = false;
            this.buttonNO.Visible = false;
            this.buttonCancel.Visible = false;
            this.style = Common.MsgScrnStyle.TEMP;
        }

        private void ACKStyle()
        {
            this.timerOneSec.Enabled = false;

            this.labelMsg.Text = this.scrnMsg;
            this.labelMsg.Location = Common.Scaler(new Point(25, 71));
            this.labelMsg.Size = Common.Scaler(new Size(190, 60));

            this.buttonYes.Visible = false;
            this.buttonNO.Visible = true;
            this.buttonNO.Text = "OK";
            this.buttonNO.Location = Common.Scaler(new Point(90, 177));
            this.buttonCancel.Visible = false;
            this.style = Common.MsgScrnStyle.ACK;
        }

        private void ConfirmStyle()
        {
            this.timerOneSec.Enabled = false;

            this.labelMsg.Text = this.scrnMsg;
            this.labelMsg.Location = Common.Scaler(new Point(25, 71));
            this.labelMsg.Size = Common.Scaler(new Size(190, 60));

            this.buttonYes.Visible = true;
            this.buttonYes.Location = Common.Scaler(new Point(55, 177));
            this.buttonNO.Visible = true;
            this.buttonNO.Text = "NO";
            this.buttonNO.Location = Common.Scaler(new Point(125, 177));
            this.buttonCancel.Visible = false;
            this.style = Common.MsgScrnStyle.CONFIRM;
        }

        private void RequestStyle()
        {
            this.timerOneSec.Enabled = false;

            this.labelMsg.Text = this.scrnMsg;
            this.labelMsg.Location = Common.Scaler(new Point(25, 71));
            this.labelMsg.Size = Common.Scaler(new Size(190, 60));

            this.buttonYes.Visible = true;
            this.buttonYes.Location = Common.Scaler(new Point(25, 177));
            this.buttonNO.Visible = true;
            this.buttonNO.Text = "NO";
            this.buttonNO.Location = Common.Scaler(new Point(90, 177));
            this.buttonCancel.Visible = true;
            this.buttonCancel.Location = Common.Scaler(new Point(155, 177));
            this.style = Common.MsgScrnStyle.REQUEST;
        }

        private void ListStyle()
        {
            this.timerOneSec.Enabled = false;

            this.labelMsg.Visible = false;

            ColumnHeader colHeader = new ColumnHeader();
            colHeader.Text = this.scrnMsg;
            colHeader.Width = Common.Scaler(205);

            if (this.codeList == null)
            {
                this.codeList = new ListView();
                this.codeList.Location = Common.Scaler(new Point(10, 10));
                this.codeList.Size = Common.Scaler(new Size(220, 225));
                this.codeList.View = View.Details;
                this.codeList.Columns.Add(colHeader);
                this.Controls.Add(this.codeList);

                if (this.listItems != null)
                {
                    ListViewItem item;
                    for (int i = 0; i < this.listItems.Length; i++)
                    {
                        item = new ListViewItem(listItems[i]);
                        this.codeList.Items.Add(item);
                    }
                }
            }
            else
            {
                this.codeList.Clear();
                if (this.listItems != null)
                {
                    ListViewItem item;
                    for (int i = 0; i < this.listItems.Length; i++)
                    {
                        item = new ListViewItem(listItems[i]);
                        this.codeList.Items.Add(item);
                    }
                }
            }

            this.buttonYes.Visible = true;
            this.buttonYes.Location = Common.Scaler(new Point(105, 240));
            this.buttonYes.Text = "Select";
            this.buttonCancel.Visible = true;
            this.buttonCancel.Location = Common.Scaler(new Point(170, 240));
            this.buttonCancel.Text = "Cancel";
            this.buttonNO.Visible = false;

            this.style = Common.MsgScrnStyle.LIST;
        }
        #endregion Form Style

        #region Timer
        /// <summary>
        /// Extend the timer timeout period, when the data is re-sent.
        /// </summary>
        /// <param name="seconds">extension time</param>
        public void ExtendTime(int seconds)
        {
            this.timeout += seconds;
        }

        /// <summary>
        /// Immediately make the timer time out (when the socket exception occurred).
        /// </summary>
        public void ImmediateTimeout(bool readingStage)
        {
            this.readingStage = readingStage;
            this.timeout = 0;
        }

        /// <summary>
        /// Valid message is received from back-end, i.e. Common.UIWaitForReply is set as false before timeout
        /// No valid messge is recieved, i.e. timer times out when Common.UIWaitForReply is still true
        /// Socket exception occurred, i.e. forced to time out.
        /// </summary>
        /// <param name="sender">event sender</param>
        /// <param name="e">event argument</param>
        private void TimerOneSec_Tick(object sender, EventArgs e)
        {
            if (this.timepassed >= this.timeout)
            {   // Socket exception or no network connection times out
                this.timerOneSec.Enabled = false;
                Common.UIWaitForReply = false;
                this.timepassed = 0;
                Share.Shared.PDALogger(Share.Shared.LOGLEVEL.DEBUG, "PDA:PDAMessage:TimerOneSec_Tick:Request timeout.");

                if (this.readingStage && SocketController.ActiveScrnQueue.Count > 0)
                {
                    Share.Shared.PDALogger(Share.Shared.LOGLEVEL.DEBUG, string.Format("PDA:PDAMessage:TimerOneSec_Tick:Remove ActiveScrnQueue screen {0}.", SocketController.ActiveScrnQueue.Peek().ToString()));
                    SocketController.ActiveScrnQueue.Dequeue();
                }

                this.UpdateView(Common.MsgScrnStyle.ACK, this.timeoutMsg, string.Empty, -1);
            }
            else
            {
                if (Common.UIWaitForReply)
                {   // Still waiting for the back-end reply
                    this.timepassed++;
                    if (this.timepassed % 4 == 0)
                    {
                        this.labelMsg.Text = this.labelMsg.Text.Substring(0, this.labelMsg.Text.Length - 4) + "\t";
                    }
                    else
                    {
                        this.labelMsg.Text = this.labelMsg.Text.Substring(0, this.labelMsg.Text.Length - 1) + ".\t";
                    }
                }
                else
                {   // In case the message screen is not closed by the event.
                    // The message screen is closed before the UIWaitForReply is reset.
                    this.timerOneSec.Enabled = false;
                    this.timepassed = 0;
                    this.DialogResult = DialogResult.Ignore;
                }
            }
        }
        #endregion Timer

        #region Buttons
        private void ButtonYes_Click(object sender, EventArgs e)
        {
            try
            {
                Share.Shared.PDALogger(Share.Shared.LOGLEVEL.DEBUG, "PDA:PDAMessage:ButtonYes_Click.");
                if (this.style == Common.MsgScrnStyle.LIST)
                {
                    if (this.codeList.SelectedIndices.Count > 0)
                    {
                        this.timepassed = 0;
                        this.timerOneSec.Enabled = false;
                        this.OnItemSelected.Invoke(this.code, this.codeList.FocusedItem.Text);
                        this.OnMsgClosed(this.code, EventArgs.Empty);
                    }
                    else
                    {
                        Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, "Please select a " + this.code.ToString() + " item.");
                    }
                }
                else
                {
                    this.timepassed = 0;
                    this.timerOneSec.Enabled = false;
                    this.DialogResult = DialogResult.Yes;
                }
            }
            catch (Exception ex)
            {
                Share.Shared.PDALogger(Share.Shared.LOGLEVEL.ERROR, "PDA:PDAMessage:ButtonYes_Click:" + ex.Message);
            }
        }

        private void ButtonNO_Click(object sender, EventArgs e)
        {
            this.timepassed = 0;
            this.timerOneSec.Enabled = false;
            switch (this.style)
            {
                case Common.MsgScrnStyle.ACK:
                    this.DialogResult = DialogResult.OK;
                    break;
                case Common.MsgScrnStyle.CONFIRM:
                case Common.MsgScrnStyle.REQUEST:
                    this.DialogResult = DialogResult.No;
                    break;
            }
        }

        private void ButtonCancel_Click(object sender, EventArgs e)
        {
            Share.Shared.PDALogger(Share.Shared.LOGLEVEL.DEBUG, "PDA:PDAMessage:ButtonCancel_Click.");
            this.timepassed = 0;
            this.timerOneSec.Enabled = false;
            if (this.style == Common.MsgScrnStyle.LIST)
            {
                this.OnMsgClosed(this.code, EventArgs.Empty);
            }
            else
            {
                this.DialogResult = DialogResult.Cancel;
            }
        }
        #endregion Buttons
    }
}