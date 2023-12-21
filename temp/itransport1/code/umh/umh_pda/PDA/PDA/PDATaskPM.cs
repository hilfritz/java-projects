// <copyright file="PDATaskPM.cs" company="Steria Asia">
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
    using RFIDLib;
    using Share;
    
    /// <summary>
    /// Screen displaying PM WO details
    /// </summary>
    public partial class PDATaskPM : Form
    {
        public DelegateRFIDScanned PMWORFIDScanned;

        private PMWO savedWO = null;
        private bool autoSave = false;

        private PDAMessage listMsg = null;

        // True: the save action is performed by user clicking Save button.
        // False: the save action is performed after application informs the user to save.
        private bool activeSave = true;

        // Page 1
        private DateTime acCompDateTime = Common.DTForm(string.Empty);
        private string equipRFID = string.Empty;
        private string siteID = string.Empty;

        // Page2
        private string[] savedFailureList = null;
        private string nullValue = "N/A";

        public PDATaskPM()
        {
            this.InitializeComponent();
            this.SubscribeEvents();
        }

        public PDATaskPM(PMWO wo)
        {
            this.InitializeComponent();
            this.SubscribeEvents();

            // Page 1
            this.textBox11.Text = wo.WONumber;
            this.textBox12.Text = wo.TaskNubmer;
            this.textBox13.Text = wo.EquipID;
            this.equipRFID = wo.EquipRFID;
            this.textBox14.Text = wo.Location;
            this.siteID = wo.SiteID;
            this.textBox15.Text = wo.EquipType;

            this.RefreshDTFields(wo.AcCompDateTime);
            if (wo.AcSerDateTime == Common.DTForm(string.Empty))
                this.textBox16.Text = Common.DTForm(Common.Now());
            else
                this.textBox16.Text = Common.DTForm(wo.AcSerDateTime);
            this.textBox17.Text = Common.DTForm(this.acCompDateTime);
            this.textBox18.Text = wo.ContractorName;

            // Page 2
            this.checkBoxDefect.Checked = wo.DefectFound;
            this.ShowFailureItem(wo.ReFailureClass.ToUpper());
            this.textBoxRemarks.Text = wo.DefectRemarks;

            this.savedWO = this.SaveWO();
            this.autoSave = true;
        }

        public delegate void DelegateRFIDScanned(byte[] bytes);

        public event EventHandler OnCloseRequest;

        public event EventHandler OnRefreshInboxRequest;

        #region Events
        private void ActivateFields(object sender, EventArgs e)
        {
            Common.ResetTimeoutStamp();
        }

        private void SubscribeEvents()
        {
            this.PMWORFIDScanned = new DelegateRFIDScanned(this.OnRFIDScanned);
        }

        private void OnRFIDScanned(byte[] bytes)
        {
            if (!Shared.TEST())
            {
                if (!this.equipRFID.Equals(this.GetString(bytes)))
                {
                    Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.WOMsg02);
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskPM:OnRFIDScanned:RFID doesn't match. WO RFID:" + this.equipRFID + " Scanned RFID:" + this.GetString(bytes));
                    return;
                }
            }

            if (this.textBox17.Focused)
            {
                this.acCompDateTime = Common.Now();
                this.textBox17.Text = Common.DTForm(this.acCompDateTime);
            }
            else
            {
                Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.PMMsg03);
            }

            this.buttonSave.Focus();
            this.RefreshDTFields(this.acCompDateTime);
        }

        private string GetString(byte[] input)
        {
            string output = string.Empty;
            for (int i = 0; i < input.Length; i++)
            {
                if (input[i] < 0x10)
                {
                    output += string.Format("0{0:x}", input[i]);
                }
                else
                {
                    output += string.Format("{0:x}", input[i]);
                }
            }
            return output.ToUpper();
        }
        #endregion Events

        #region Buttons
        private PMWO SaveWO()
        {
            try
            {
                PMWO wo = new PMWO();

                // Page 1
                wo.WONumber = this.textBox11.Text;
                wo.TaskNubmer = this.textBox12.Text;
                wo.EquipID = this.textBox13.Text;
                wo.EquipRFID = this.equipRFID;
                wo.Location = this.textBox14.Text;
                wo.SiteID = this.siteID;
                wo.EquipType = this.textBox15.Text;
                wo.AcSerDateTime = Common.DTForm(this.textBox16.Text);
                wo.AcCompDateTime = Common.DTForm(this.textBox17.Text);
                wo.ContractorName = this.textBox18.Text;

                // Page 2
                wo.DefectFound = this.checkBoxDefect.Checked;
                if (this.comboBox21.SelectedIndex == -1)
                    wo.ReFailureClass = string.Empty;
                else
                    wo.ReFailureClass = this.comboBox21.SelectedItem.ToString().ToUpper();
                wo.DefectRemarks = this.textBoxRemarks.Text;

                return wo;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskPM:SaveWO:" + ex.Message);
                return null;
            }
        }

        private string CheckWOFields()
        {
            if (this.textBox17.Text.Equals(string.Empty))
                return Shared.PMMsg01;

            if (this.textBox18.Text.Equals(string.Empty))
                return Shared.PMMsg02;

            if (this.checkBoxDefect.Checked == true && this.comboBox21.SelectedIndex == -1)
                return Shared.PMMsg11;

            return string.Empty;
        }

        private void ButtonSend_Click(object sender, EventArgs e)
        {
            Common.ResetTimeoutStamp();
            string validationResult = this.CheckWOFields();
            if (validationResult.Equals(string.Empty))
            {
                this.savedWO = this.SaveWO();
                this.autoSave = true;
                if (this.savedWO == null) return;

                FileInfo file = new FileInfo(Shared.InboxPath);
                if (Common.ExistenceCheck(file, this.savedWO.WONumber))
                {
                    Common.RemoveWO(file, this.savedWO.WONumber);
                    this.OnRefreshInboxRequest.Invoke(this, EventArgs.Empty);
                }

                PMWOSubmit pmwoSubmit = new PMWOSubmit(Common.SessionID, this.savedWO);
                byte[] bytes = SendDataPackets.SetDataPackets(Message.HEADER.PMWOSUBMIT, pmwoSubmit.ToString());

                if (Shared.TEST())
                {
                    SocketController.ActiveScrnQueue.Enqueue(Common.Screen.PMWODETAILS);
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskPM:ButtonSend_Click:" + pmwoSubmit.ToString());
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:PDATaskPM:ButtonSend_Click:Send WO {0}.", pmwoSubmit.WONumber));
                }
                else
                {
                    if (bytes != null)
                    {
                        Common.LastUISentWOID = this.savedWO.WONumber;
                        Common.LastUISentPMWO = this.savedWO;
                        Common.SocketController.SendData(bytes, Common.Screen.PMWODETAILS);
                        Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:PDATaskPM:ButtonSend_Click:Send WO {0}.", pmwoSubmit.WONumber));
                        DialogResult result = Common.DisplayMsgScrn(Common.MsgScrnStyle.TEMP, Shared.WOMsg19, Shared.WOMsg21, Common.MsgScrnTimeout);

                        switch (result)
                        {
                            case DialogResult.Ignore:
                                // Message received but the Active Screen doesn't match
                                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskPM:ButtonSend_Click:DialogResult:Ignore.");
                                if (Common.LastUISentPMWO != null)
                                {
                                    Common.PMWOQueue.Enqueue(Common.LastUISentPMWO);
                                    Common.LastUISentPMWO = null;
                                }
                                break;

                            case DialogResult.OK:
                                // Non-null Common.LastSentCMWO: Socket exception or network connection times out.
                                // Null Common.LastSentCMWO: ACK or NACK message received, and the active screen matches.
                                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskPM:ButtonSend_Click:DialogResult:OK.");
                                if (Common.LastUISentPMWO != null)
                                {
                                    Common.PMWOQueue.Enqueue(Common.LastUISentPMWO);
                                    Common.LastUISentPMWO = null;
                                }
                                break;

                            case DialogResult.Abort:
                                // Function exception
                                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskPM:ButtonSend_Click:DialogResult:Abort.");
                                if (Common.LastUISentPMWO != null)
                                {
                                    Common.PMWOQueue.Enqueue(Common.LastUISentPMWO);
                                    Common.LastUISentPMWO = null;
                                }
                                break;

                            case DialogResult.None:
                                // Updated from previous view (not possible)
                                break;
                        }
                    }
                }

                this.savedWO = null;
                this.Close();
                this.Dispose();
            }
            else Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, validationResult);
        }

        private void ButtonSave_Click(object sender, EventArgs e)
        {
            if (this.savedWO == null || !this.savedWO.ToString().Equals(this.SaveWO().ToString()) || this.autoSave)
            {
                Common.ResetTimeoutStamp();

                this.savedWO = this.SaveWO();
                this.autoSave = false;
                if (this.savedWO == null) return;

                FileInfo file = new FileInfo(Shared.InboxPath);
                Common.SavePMWO(file, this.savedWO);
                this.OnRefreshInboxRequest.Invoke(this, EventArgs.Empty);

                Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:PDATaskPM:ButtonSave_Click:Save WO {0}.", this.savedWO.WONumber));
                if (this.activeSave)
                {
                    Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, string.Format(Shared.WOMsg18, this.savedWO.WONumber));
                    this.activeSave = true;
                }
            }
            else
            {   // The dialogue requesting to save the WO will not be shown in this case,
                // thus do not consider the case where the WO is saved from the dialogue.
                Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:PDATaskPM:ButtonSave_Click:No change on WO {0}.", this.savedWO.WONumber));
                Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, string.Format(Shared.WOMsg18, this.savedWO.WONumber));
                this.activeSave = true;
            }
        }

        private void ButtonClose_Click(object sender, EventArgs e)
        {
            Common.ResetTimeoutStamp();
            if (this.savedWO == null || !this.savedWO.ToString().Equals(this.SaveWO().ToString()))
            {
                switch (Common.DisplayMsgScrn(Common.MsgScrnStyle.REQUEST, Shared.WOMsg17))
                {
                    case DialogResult.Yes:
                        this.activeSave = false;
                        this.ButtonSave_Click(this, EventArgs.Empty);
                        this.OnCloseRequest.Invoke(this, EventArgs.Empty);
                        this.savedWO = null;
                        this.Close();
                        this.Dispose();
                        break;
                    case DialogResult.No:
                        Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:PDATaskPM:ButtonClose_Click:Closes WO {0} without saving.", this.textBox11.Text));
                        this.OnCloseRequest.Invoke(this, EventArgs.Empty);
                        this.savedWO = null;
                        this.Close();
                        this.Dispose();
                        break;
                    case DialogResult.Cancel:
                    case DialogResult.Abort:
                        break;
                }
            }
            else
            {
                this.OnCloseRequest.Invoke(this, EventArgs.Empty);
                this.savedWO = null;
                this.Close();
                this.Dispose();
            }
        }

        private void ButtonBack_Click(object sender, EventArgs e)
        {
            Common.ResetTimeoutStamp();
            if (this.savedWO == null || !this.savedWO.ToString().Equals(this.SaveWO().ToString()))
            {
                switch (Common.DisplayMsgScrn(Common.MsgScrnStyle.REQUEST, Shared.WOMsg17))
                {
                    case DialogResult.Yes:
                        this.activeSave = false;
                        this.ButtonSave_Click(this, EventArgs.Empty);
                        this.savedWO = null;
                        this.Close();
                        this.Dispose();
                        break;
                    case DialogResult.No:
                        Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:PDATaskPM:ButtonBack_Click:Closes WO {0} without saving.", this.textBox11.Text));
                        this.savedWO = null;
                        this.Close();
                        this.Dispose();
                        break;
                    case DialogResult.Cancel:
                    case DialogResult.Abort:
                        break;
                }
            }
            else
            {
                this.savedWO = null;
                this.Close();
                this.Dispose();
            }
        }

        private void MenuItemScan_Click(object sender, EventArgs e)
        {
            Common.ResetTimeoutStamp();
            RFID rfid = new ISO14443();
            byte[] bytes;
            byte[] byte2 = rfid.CallFunction();
            if (byte2 == null)
            {
                rfid = new ISO15693();
                bytes = rfid.CallFunction();
            }
            else
            {
                bytes = byte2;
            }
            byte[] b = this.TrimBytes(bytes);
            if (b != null)
            {
                if (b.Length > 1)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskPM:MenuItemScan_Click:Tag detected.");
                    this.OnRFIDScanned(b);
                }
                else
                {
                    Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.WOMsg05);
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskPM:MenuItemScan_Click:Not tag detected.");
                }
            }
        }

        /// <summary>
        /// Ignore the first byte, which is indicating the length the message.
        /// </summary>
        /// <param name="input">raw bytes scanned</param>
        /// <returns>trimmed bytes</returns>
        private byte[] TrimBytes(byte[] input)
        {
            try
            {                
                byte[] output = new byte[input.Length - 1];
                for (int i = 1; i < input.Length; i++)
                {
                    output[i - 1] = input[i];
                }

                return output;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDAWO:TrimBytes: " + ex.Message);
                return null;
            }
        }
        #endregion Buttons

        #region List Message Screen
        private void SubscribleMsgScrnEvents()
        {
            this.listMsg.OnItemSelected += new PDAMessage.OnItemSelectedDelegate(this.ListMsg_OnItemSelected);
            this.listMsg.OnMsgClosed += new EventHandler(this.ListMsg_Closed);
        }

        private void DisplayList(Common.DefectCodes code, string[] items)
        {
            if (this.listMsg == null)
            {
                this.listMsg = new PDAMessage(Common.MsgScrnStyle.LIST, code, items);
                Common.SetCurrentScrn(Common.Screen.LISTMSG);
                this.SubscribleMsgScrnEvents();
                this.listMsg.Show();
            }
            else
            {
                this.listMsg.UpdateView(Common.MsgScrnStyle.LIST, code, items);
            }
        }

        private void ListMsg_Closed(object sender, EventArgs e)
        {
            try
            {
                Common.RemoveCurrentScrn();
                this.listMsg.Close();
                this.listMsg = null;

                if ((Common.DefectCodes)sender == Common.DefectCodes.FAILURECLASS)
                {
                    if (this.comboBox21.Items.Count <= 0)
                    {
                        this.comboBox21.SelectedIndex = -1;
                    }
                    else if (this.comboBox21.Items.Count == 1)
                    {
                        this.comboBox21.SelectedIndex = 0;
                    }
                    else
                    {
                        Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskPM:ListMsg_Closed:Multiple items are selected.");
                    }
                }
                else
                {
                    throw new Exception("Invalid code type:" + ((Common.DefectCodes)sender).ToString());
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskPM:ListMsg_Closed:" + ex.Message);
            }
        }

        private void ListMsg_OnItemSelected(Common.DefectCodes code, string item)
        {
            this.comboBox21.Items.Clear();
            this.comboBox21.Items.Add(item);
        }
        #endregion List Message Screen

        #region Page1
        private void RefreshDTFields(DateTime dt)
        {
            // Actual Service Completion DateTime
            this.label17.Enabled = this.textBox17.Enabled = dt == Common.DTForm(string.Empty);
            this.acCompDateTime = dt;
        }

        private void TextBox17_LostFocus(object sender, EventArgs e)
        {
            if (this.textBox17.Text != Common.DTForm(this.acCompDateTime))
            {
                this.textBox17.Text = Common.DTForm(this.acCompDateTime);
                Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.PMMsg01);
            }
        }

        #endregion Page1

        #region Page2
        public void ClearDefectLists(Common.DefectCodes code)
        {
            this.comboBox21.Items.Clear();
        }

        private int UpdateDefectListCheck()
        {
            try
            {
                int result = -1;

                if (!Shared.ListedInMsgScrn && ((TimeSpan)(DateTime.Now - Common.MsgScrnClosedDT)).TotalSeconds <= 0)
                    return 0;

                if (this.savedFailureList == null)
                    result = 1;

                return result;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskPM:UpdateDefectListCheck:" + ex.Message);
                return -1;
            }
        }

        public void UpdateDefectList(Common.DefectCodes code, string[] items)
        {
            try
            {
                if (Shared.ListedInMsgScrn)
                {
                    if (items.Length == 1 && items[0].Equals(string.Empty))
                    {
                        this.savedFailureList = new string[1];
                        this.savedFailureList[0] = this.nullValue;
                        if (Shared.ShowNullValue)
                        {
                            this.comboBox21.Items.Clear();
                            this.comboBox21.Items.Add(this.nullValue);
                            this.comboBox21.SelectedIndex = 0;
                        }
                        else
                        {
                            this.DisplayList(code, null);
                        }
                    }
                    else
                    {
                        this.savedFailureList = new string[items.Length];
                        items.CopyTo(this.savedFailureList, 0);
                        this.DisplayList(code, items);
                    }
                }
                else
                {
                    this.comboBox21.Items.Clear();
                    if (items.Length == 1 && items[0].Equals(string.Empty))
                    {
                        this.savedFailureList = new string[1];
                        this.savedFailureList[0] = this.nullValue;
                        if (Shared.ShowNullValue)
                        {
                            this.comboBox21.Items.Add(this.nullValue);
                            this.comboBox21.SelectedIndex = 0;
                        }
                    }
                    else
                    {
                        this.savedFailureList = new string[items.Length];
                        items.CopyTo(this.savedFailureList, 0);
                        for (int i = 0; i < items.Length; i++)
                        {
                            this.comboBox21.Items.Add(items[i]);
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskPM:UpdateDefectList:" + ex.Message);
            }
        }

        private void ComboBox21_GotFocus(object sender, EventArgs e)
        {
            Common.ResetTimeoutStamp();

            if (Shared.ListedInMsgScrn)
                this.buttonSave.Focus();

            int updateResult = this.UpdateDefectListCheck();
            if (updateResult == 0)
            {
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskPM:ComboBox21_GotFocus:Return from message box.");
            }
            else if (updateResult < 0)
            {
                if (Shared.ListedInMsgScrn)
                {
                    if (!Shared.ShowNullValue && this.savedFailureList.Length == 1 && this.savedFailureList[0].Equals(this.nullValue))
                    {
                        this.DisplayList(Common.DefectCodes.FAILURECLASS, null);
                    }
                    else
                    {
                        this.DisplayList(Common.DefectCodes.FAILURECLASS, this.savedFailureList);
                    }
                }
                else
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskPM:ComboBox21_GotFocus:Load local list.");
                }
            }
            else
            {
                FilterRequest filterrequest = new FilterRequest();
                filterrequest.SessionID = Common.SessionID;
                filterrequest.Class = Common.DefectCodes.FAILURECLASS;
                filterrequest.SiteID = this.siteID;

                byte[] bytes = SendDataPackets.SetDataPackets(Message.HEADER.FILTERREQUEST, filterrequest.ToString());

                if (Shared.TEST())
                {
                    string[] strs = { "FailureClass1", "FailureClass2", "FailureClass3" };

                    SocketController.ActiveScrnQueue.Enqueue(Common.Screen.PMWODETAILS);
                    FilterResult filterResult = new FilterResult(Common.DefectCodes.FAILURECLASS, strs);
                    Message testMessage = new Message(Message.HEADER.FILTERRESULT, filterResult.ToString());
                    ReceivedDataPackets.ParseMessage(testMessage.ToString());
                }
                else
                {
                    if (bytes != null)
                    {
                        Common.SocketController.SendData(bytes, Common.Screen.PMWODETAILS);
                        switch (this.Msg_DefectList("Failure Class"))
                        {
                            case DialogResult.Ignore:
                                // Message Screen is closed internally
                                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskPM:ComboBox21_GotFocus:Reply received.");
                                break;
                            case DialogResult.OK:
                                // Message Screen has been changed to ACK style and OK is clicked
                                this.ClearDefectLists(Common.DefectCodes.FAILURECLASS);
                                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskPM:ComboBox21_GotFocus:No reply received.");
                                break;
                            case DialogResult.None:
                                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskPM:ComboBox21_GotFocus:Returned from message screen.");
                                break;
                        }
                    }
                }
            }
        }

        private void CheckBoxDefect_CheckStateChanged(object sender, EventArgs e)
        {
            #region (Optional)
            ////if (this.checkBoxDefect.Checked)
            ////    this.label21.Text = "* Failure Class:";
            ////else
            ////    this.label21.Text = "Failure Class:";

            ////if (this.checkBoxDefect.Checked)
            ////    this.comboBox21.BackColor = Color.LightYellow;
            ////else
            ////    this.comboBox21.BackColor = Color.White;
            #endregion (Optional)
        }

        private void ShowFailureItem(string item)
        {
            if (!item.Equals(string.Empty))
            {
                this.comboBox21.Items.Add(item);
                this.comboBox21.SelectedIndex = 0;
            }
        }

        private DialogResult Msg_DefectList(string listName)
        {
            if (((TimeSpan)(DateTime.Now - Common.MsgScrnClosedDT)).TotalSeconds > 0)
            {
                string scrnMsg = string.Format(Shared.CMMsg11, listName);
                string timeoutMsg = Shared.CMMsg12;
                return Common.DisplayMsgScrn(Common.MsgScrnStyle.TEMP, scrnMsg, timeoutMsg, Common.MsgScrnTimeout);
            }
            else
                return DialogResult.None;
        }
        #endregion Page2
    }
}