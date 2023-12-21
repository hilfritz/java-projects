// <copyright file="PDATaskCM.cs" company="Steria Asia">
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
    using System.Xml;
    using PDA.MessageTypes;
    using RFIDLib;
    using Share;

    /// <summary>
    /// Screen displaying CM WO details
    /// </summary>
    public partial class PDATaskCM : Form
    {
        public DelegateRFIDScanned CMWORFIDScanned;

        private CMWO savedWO = null;
        private bool autoSave = false;

        private PDAMessage listMsg = null;

        // True: the save action is performed by user clicking Save button.
        // False: the save action is performed after application informs the user to save.
        private bool activeSave = true;

        // Page 1
        private bool statusComboManualChange = true;
        private string siteID = string.Empty;
        private string equipRFID = string.Empty;
        private Common.CMWOStatus OrigStatus = Common.CMWOStatus.UNKNOWN;

        // Page 2
        private DateTime arrivalDT = Common.DTForm(string.Empty);
        private string simCard3 = string.Empty;
        private DateTime secArrivalDT = Common.DTForm(string.Empty);
        private string simCard4 = string.Empty;
        private DateTime actualJobCompDT = Common.DTForm(string.Empty);
        private string simCard1 = string.Empty;
        private DateTime finalJobCompDT = Common.DTForm(string.Empty);
        private string simCard2 = string.Empty;

        private bool failureComboManualChange = true;
        private bool problemComboManualChange = true;
        private bool causeComboManualChange = true;
        private string savedFailureClass = string.Empty;
        private string savedProblemCode = string.Empty;
        private string savedCauseCode = string.Empty;
        private string[] savedFailureList = null;
        private string[] savedProblemList = null;
        private string[] savedCauseList = null;
        private string[] savedRemedyList = null;
        private string nullValue = "N/A";
        private Common.DefectCodes nullField = Common.DefectCodes.NULL;

        // Page 3
        private XmlNodeList weatherList;
        private DateTime veriDT = Common.DTForm(string.Empty);
        private DateTime calendarLostFocusTime = Common.DTForm(string.Empty);

        public PDATaskCM()
        {
            this.InitializeComponent();
            this.SubscribeEvents();
        }

        public PDATaskCM(CMWORecord worecord)
        {
            this.InitializeComponent();
            this.SubscribeEvents();

            // Page 1
            this.siteID = worecord.SiteID;
            this.equipRFID = worecord.EquipRFID;

            this.textBox11.Text = worecord.WONumber;
            this.textBox12.Text = worecord.EquipID;
            this.textBox13.Text = worecord.Location;
            this.textBox14.Text = worecord.EquipType;
            this.textBox15.Text = worecord.ReFailureClass;
            this.textBox16.Text = worecord.ReProblemCode;
            this.textBox17.Text = worecord.WOPriority;
            this.OrigStatus = worecord.OriginalStatus;
            this.RefreshStatusList(worecord.OriginalStatus.ToString(), worecord.Status.ToString());

            // Page 2
            this.simCard3 = worecord.SIMCardNo3;
            this.simCard4 = worecord.SIMCardNo4;
            this.simCard1 = worecord.SIMCardNo1;
            this.simCard2 = worecord.SIMCardNo2;

            this.RefreshDTFields(worecord.ArrDateTime, worecord.SeArrDateTime, worecord.JobCompDateTime, worecord.FinalJobCompDateTime, this.OrigStatus);
            this.textBox21.Text = Common.DTForm(this.arrivalDT);
            this.textBox22.Text = Common.DTForm(this.secArrivalDT);
            this.textBox23.Text = Common.DTForm(this.actualJobCompDT);
            this.textBox24.Text = Common.DTForm(this.finalJobCompDT);

            this.ShowDefectListItem(Common.DefectCodes.FAILURECLASS, worecord.AcFailureClass.ToUpper());
            this.ShowDefectListItem(Common.DefectCodes.PROBLEMCODE, worecord.AcProblemCode.ToUpper());
            this.ShowDefectListItem(Common.DefectCodes.CAUSECODE, worecord.AcCauseCode.ToUpper());
            this.ShowDefectListItem(Common.DefectCodes.REMEDYCODE, worecord.AcRemedyCode.ToUpper());

            // Page 3
            this.textBoxRemarks.Text = worecord.Remarks;
            this.RefreshWeatherList(worecord.SiteID, worecord.WeatherCondition);
            this.textBox31.Text = worecord.ContractorName;
            this.textBox32.Text = worecord.ITSCVeriStaffName;
            this.textBox33.Text = Common.DTForm(worecord.ITSCVeriDateTime);

            this.savedWO = this.SaveWO();
            this.autoSave = true;
        }

        public delegate void DelegateRFIDScanned(byte[] bytes);

        public event EventHandler OnCloseRequest;

        public event EventHandler OnRefreshInboxListRequest;

        public event EventHandler OnRefreshResultListRequest;

        #region Events
        /// <summary>
        /// Reset the InactiveTimePassed to zero when any of the fields has been clicked.
        /// </summary>
        /// <param name="sender">event sender</param>
        /// <param name="e">event argument</param>
        private void ActivateFields(object sender, EventArgs e)
        {
            Common.ResetTimeoutStamp();
        }

        private void SubscribeEvents()
        {
            this.CMWORFIDScanned = new DelegateRFIDScanned(this.OnRFIDScanned);
        }

        private void OnRFIDScanned(byte[] bytes)
        {
            if (!Shared.TEST())
            {
                if (!this.equipRFID.Equals(this.GetString(bytes)))
                {
                    Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.WOMsg02);
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:OnRFIDScanned:RFID doesn't match. WO RFID:" + this.equipRFID + " Scanned RFID:" + this.GetString(bytes));
                    return;
                }
            }

            if (this.textBox21.Focused)
            {
                if (Common.BelongTo(this.siteID, Common.SiteIDSIMCard))
                    this.simCard1 = Shared.SIMCard();

                this.arrivalDT = Common.Now();
                this.textBox21.Text = Common.DTForm(this.arrivalDT);
            }
            else if (this.textBox22.Focused)
            {
                if (Common.BelongTo(this.siteID, Common.SiteIDSIMCard))
                    this.simCard2 = Shared.SIMCard();
                this.secArrivalDT = Common.Now();
                this.textBox22.Text = Common.DTForm(this.secArrivalDT);
            }
            else if (this.textBox23.Focused)
            {
                if (Common.BelongTo(this.siteID, Common.SiteIDSIMCard))
                    this.simCard3 = Shared.SIMCard();
                this.actualJobCompDT = Common.Now();
                this.textBox23.Text = Common.DTForm(this.actualJobCompDT);
            }
            else if (this.textBox24.Focused)
            {
                if (Common.BelongTo(this.siteID, Common.SiteIDSIMCard))
                    this.simCard4 = Shared.SIMCard();
                this.finalJobCompDT = Common.Now();
                this.textBox24.Text = Common.DTForm(this.finalJobCompDT);
            }
            else
            {
                Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.CMMsg05);
            }

            this.buttonSave.Focus();
            this.RefreshDTFields(this.arrivalDT, this.secArrivalDT, this.actualJobCompDT, this.finalJobCompDT, this.OrigStatus);
        }

        /// <summary>
        /// Get the RFID in Hex string format
        /// </summary>
        /// <param name="input">RFID bytes</param>
        /// <returns>hex string</returns>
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
        /// <summary>
        /// Mapping from string to CMWOStatus.
        /// </summary>
        /// <param name="status">string for CM WO status</param>
        /// <returns>CM WO status enumeration</returns>
        private Common.CMWOStatus ConvertToCMWOStatus(string status)
        {
            switch (status.ToUpper())
            {
                case "APPR": return Common.CMWOStatus.APPR;
                case "ACK": return Common.CMWOStatus.ACK;
                case "INPRG": return Common.CMWOStatus.INPRG;
                case "EOT": return Common.CMWOStatus.EOT;
                case "RJEOT": return Common.CMWOStatus.RJEOT;
                case "REJECT": return Common.CMWOStatus.REJECT;
                case "FLTFOUND": return Common.CMWOStatus.FLTFOUND;
                case "JOBDONE": return Common.CMWOStatus.JOBDONE;
                default: return Common.CMWOStatus.UNKNOWN;
            }
        }

        /// <summary>
        /// Save the values on UI to a CMWO object
        /// </summary>
        /// <returns>CMWO object</returns>
        private CMWO SaveWO()
        {
            try
            {
                CMWO wo = new CMWO();

                // Page 1
                wo.SiteID = this.siteID;
                wo.EquipRFID = this.equipRFID;

                wo.WONumber = this.textBox11.Text;
                wo.EquipID = this.textBox12.Text;
                wo.Location = this.textBox13.Text;
                wo.EquipType = this.textBox14.Text;
                wo.ReFailureClass = this.textBox15.Text;
                wo.ReProblemCode = this.textBox16.Text;
                wo.WOPriority = this.textBox17.Text;
                if (this.comboBoxStatus.SelectedIndex != -1)
                    wo.Status = this.ConvertToCMWOStatus(this.comboBoxStatus.SelectedItem.ToString());
                else
                    wo.Status = Common.CMWOStatus.UNKNOWN;

                // Page 2
                wo.SIMCardNo3 = this.simCard3;
                wo.SIMCardNo4 = this.simCard4;
                wo.SIMCardNo1 = this.simCard1;
                wo.SIMCardNo2 = this.simCard2;

                wo.ArrDateTime = Common.DTForm(this.textBox21.Text);
                wo.SeArrDateTime = Common.DTForm(this.textBox22.Text);
                wo.JobCompDateTime = Common.DTForm(this.textBox23.Text);
                wo.FinalJobCompDateTime = Common.DTForm(this.textBox24.Text);

                if (Common.DefectCodes.FAILURECLASS >= this.nullField || this.comboBox21.SelectedIndex == -1)
                    wo.AcFailureClass = string.Empty;
                else
                    wo.AcFailureClass = this.comboBox21.SelectedItem.ToString().ToUpper();

                if (Common.DefectCodes.PROBLEMCODE >= this.nullField || this.comboBox22.SelectedIndex == -1)
                    wo.AcProblemCode = string.Empty;
                else
                    wo.AcProblemCode = this.comboBox22.SelectedItem.ToString().ToUpper();

                if (Common.DefectCodes.CAUSECODE >= this.nullField || this.comboBox23.SelectedIndex == -1)
                    wo.AcCauseCode = string.Empty;
                else
                    wo.AcCauseCode = this.comboBox23.SelectedItem.ToString().ToUpper();

                if (Common.DefectCodes.REMEDYCODE >= this.nullField || this.comboBox24.SelectedIndex == -1)
                    wo.AcRemedyCode = string.Empty;
                else
                    wo.AcRemedyCode = this.comboBox24.SelectedItem.ToString().ToUpper();

                // Page 3
                wo.Remarks = this.textBoxRemarks.Text;

                wo.WeatherCondition = string.Empty;
                if (this.checkBoxSunny.Checked) wo.WeatherCondition += "1"; else wo.WeatherCondition += "0";
                if (this.checkBoxRaining.Checked) wo.WeatherCondition += "1"; else wo.WeatherCondition += "0";
                if (this.checkBoxDrizzling.Checked) wo.WeatherCondition += "1"; else wo.WeatherCondition += "0";
                if (this.checkBoxCloudy.Checked) wo.WeatherCondition += "1"; else wo.WeatherCondition += "0";
                if (this.checkBoxHRain.Checked) wo.WeatherCondition += "1"; else wo.WeatherCondition += "0";
                if (this.checkBoxTLighting.Checked) wo.WeatherCondition += "1"; else wo.WeatherCondition += "0";

                wo.ContractorName = this.textBox31.Text;
                wo.ITSCVeriStaffName = this.textBox32.Text;
                wo.ITSCVeriDateTime = Common.DTForm(this.textBox33.Text);

                return wo;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:SaveWO:" + ex.Message);
                return null;
            }
        }

        /// <summary>
        /// check whether the selection on weather list has been made when there are enabled checkboxes.
        /// </summary>
        /// <returns>boolean result</returns>
        private bool CheckWeatherFields()
        {
            if (!this.checkBoxSunny.Enabled && !this.checkBoxRaining.Enabled && !this.checkBoxHRain.Enabled &&
                !this.checkBoxTLighting.Enabled && !this.checkBoxCloudy.Enabled && !this.checkBoxDrizzling.Enabled)
                return true;
            else if (this.checkBoxSunny.Checked || this.checkBoxRaining.Checked || this.checkBoxHRain.Checked ||
                this.checkBoxTLighting.Checked || this.checkBoxCloudy.Checked || this.checkBoxDrizzling.Checked)
                return true;
            else return false;
        }

        /// <summary>
        /// Check the mandatory fileds when of the WO when the user clicks send
        /// </summary>
        /// <returns>the message displayed in the Message screen or empty string to indicate to indicate Allowed-to-send</returns>
        private string CheckWOFields()
        {
            if (this.comboBoxStatus.SelectedIndex == -1)
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:CheckWOFields:Try to send a WO without a status.");

            switch (this.comboBoxStatus.SelectedItem.ToString().ToUpper())
            {
                case "INPRG":
                    if (this.textBox21.Text.Equals(string.Empty))
                        return Shared.CMMsg01;
                    break;
                case "JOBDONE":
                case "FLTFOUND":
                    if (this.textBox21.Text.Equals(string.Empty))
                        return Shared.CMMsg01;
                    if (this.textBox23.Text.Equals(string.Empty))
                        return Shared.CMMsg03;
                    if (Shared.ShowNullValue)
                    {
                        if (Common.DefectCodes.FAILURECLASS < this.nullField && this.comboBox21.SelectedIndex == -1)
                            return Shared.CMMsg21;
                        if (Common.DefectCodes.PROBLEMCODE < this.nullField && this.comboBox22.SelectedIndex == -1)
                            return Shared.CMMsg22;
                        if (!Common.BelongTo(this.siteID, Common.SiteIDNoCauseCode) &&
                            Common.DefectCodes.CAUSECODE < this.nullField &&
                            this.comboBox23.SelectedIndex == -1)
                            return Shared.CMMsg23;
                        if (!Common.BelongTo(this.siteID, Common.SiteIDNoCauseCode) &&
                            Common.DefectCodes.REMEDYCODE < this.nullField &&
                            this.comboBox24.SelectedIndex == -1)
                            return Shared.CMMsg24;
                    }
                    else
                    {
                        if (this.comboBox21.SelectedIndex == -1)
                            return Shared.CMMsg21;
                        if (this.comboBox22.SelectedIndex == -1)
                            return Shared.CMMsg22;
                        if (!Common.BelongTo(this.siteID, Common.SiteIDNoCauseCode) && this.comboBox23.SelectedIndex == -1)
                            return Shared.CMMsg23;
                        if (!Common.BelongTo(this.siteID, Common.SiteIDNoCauseCode) && this.comboBox24.SelectedIndex == -1)
                            return Shared.CMMsg24;
                    }

                    if (!this.CheckWeatherFields())
                        return Shared.CMMsg25;
                    if (this.textBox31.Text.Equals(string.Empty))
                        return Shared.CMMsg31;
                    if (this.textBox32.Text.Equals(string.Empty))
                        return Shared.CMMsg32;
                    if (this.textBox33.Text.Equals(string.Empty))
                        return Shared.CMMsg33;
                    break;

                case "APPR":
                case "ACK":
                case "EOT":
                case "RJEOT":
                case "REJECT":
                    break;
            }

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
                    this.OnRefreshInboxListRequest.Invoke(this, EventArgs.Empty);
                }

                if (this.savedWO.Status == Common.CMWOStatus.JOBDONE || this.savedWO.Status == Common.CMWOStatus.FLTFOUND)
                {
                    this.OnRefreshResultListRequest.Invoke(this.savedWO.WONumber, EventArgs.Empty);
                }

                CMWOSubmit cmwoSubmit = new CMWOSubmit(Common.SessionID, this.savedWO);
                byte[] bytes = SendDataPackets.SetDataPackets(Message.HEADER.CMWOSUBMIT, cmwoSubmit.ToString());

                if (Shared.TEST())
                {
                    SocketController.ActiveScrnQueue.Enqueue(Common.Screen.CMWODETAILS);

                    FileInfo file_outbox = new FileInfo(Shared.OutboxPath);
                    Common.LastUISentWOID = this.savedWO.WONumber;
                    Common.LastUISentCMWO = this.savedWO;
                    Common.QueueCMWO(file_outbox, Common.LastUISentCMWO);

                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:buttonSend_Click:" + cmwoSubmit.ToString());
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:PDATaskCM:ButtonSend_Click:Send WO {0} as {1}.", cmwoSubmit.WONumber, cmwoSubmit.Status.ToString()));
                }
                else
                {
                    if (bytes != null)
                    {
                        Common.LastUISentWOID = this.savedWO.WONumber;
                        Common.LastUISentCMWO = this.savedWO;
                        Common.SocketController.SendData(bytes, Common.Screen.CMWODETAILS);
                        Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:PDATaskCM:ButtonSend_Click:Send WO {0} as {1}.", cmwoSubmit.WONumber, cmwoSubmit.Status.ToString()));
                        DialogResult result = Common.DisplayMsgScrn(Common.MsgScrnStyle.TEMP, Shared.WOMsg19, Shared.WOMsg21, Common.MsgScrnTimeout);

                        switch (result)
                        {
                            case DialogResult.Ignore:
                                // Message received but the ActiveScreen doesn't match.
                                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ButtonSend_Click:DialogResult:Ignore.");
                                if (Common.LastUISentCMWO != null)
                                {
                                    Common.CMWOQueue.Enqueue(Common.LastUISentCMWO);
                                    Common.LastUISentCMWO = null;
                                }
                                break;

                            case DialogResult.OK:
                                // Non-null Common.LastSentCMWO: Socket exception or network connection times out.
                                // Null Common.LastSentCMWO: ACK or NACK message received, and the active screen matches.
                                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ButtonSend_Click:DialogResult:OK.");
                                if (Common.LastUISentCMWO != null)
                                {
                                    Common.CMWOQueue.Enqueue(Common.LastUISentCMWO);
                                    Common.LastUISentCMWO = null;
                                }
                                break;

                            case DialogResult.Abort:
                                // Function exception
                                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ButtonSend_Click:DialogResult:Abort.");
                                if (Common.LastUISentCMWO != null)
                                {
                                    Common.CMWOQueue.Enqueue(Common.LastUISentCMWO);
                                    Common.LastUISentCMWO = null;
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

        /// <summary>
        /// Triggered when user mannually clicked Save, or
        /// the user clicked Yes when the dialog is requesting the user to save.
        /// </summary>
        /// <param name="sender">event sender</param>
        /// <param name="e">event argument</param>
        private void ButtonSave_Click(object sender, EventArgs e)
        {
            if (this.savedWO == null || !this.savedWO.ToString().Equals(this.SaveWO().ToString()) || this.autoSave)
            {
                Common.ResetTimeoutStamp();

                this.savedWO = this.SaveWO();
                CMWORecord savedWORecord = new CMWORecord(this.savedWO, this.OrigStatus);
                this.autoSave = false;
                if (this.savedWO == null) return;

                FileInfo file = new FileInfo(Shared.InboxPath);
                Common.SaveCMWO(file, savedWORecord);
                this.OnRefreshInboxListRequest.Invoke(this, EventArgs.Empty);

                Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:PDATaskCM:ButtonSave_Click:Saves WO {0}.", this.savedWO.WONumber));
                if (this.activeSave)
                {
                    Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, string.Format(Shared.WOMsg18, this.savedWO.WONumber));
                    this.activeSave = true;
                }
            }
            else
            {   // The dialog requesting to save the WO will not be shown in this case,
                // thus do not consider the case whether the WO is saved from the dialog.
                Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:PDATaskCM:ButtonSave_Click:No change on WO {0}.", this.savedWO.WONumber));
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
                        Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:PDATaskCM:ButtonClose_Click:Closes WO {0} without saving.", this.textBox11.Text));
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
                        Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:PDATaskCM:ButtonBack_Click:Closes WO {0} without saving.", this.textBox11.Text));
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

            if (bytes != null)
            {
                if (bytes.Length > 1)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:MenuItemScan_Click:Tag detected.");
                    this.OnRFIDScanned(bytes);
                }
                else
                {
                    Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.WOMsg05);
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:MenuItemScan_Click:Not tag detected.");
                }
            }
        }

        /// <summary>
        /// Ignore the first byte, which is indicating the length the message
        /// </summary>
        /// <param name="input">raw bytes scanned from RFID</param>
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
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDAWO:TrimBytes:" + ex.Message);
                return null;
            }
        }
        #endregion Buttons

        #region List Message Screen
        private string GetListString(ComboBox.ObjectCollection items)
        {
            string str = string.Empty;
            for (int i = 0; i < items.Count; i++)
            {
                str += items[i].ToString() + ",";
            }
            return str;
        }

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

                this.StartRefresh();
                Common.DefectCodes code = (Common.DefectCodes)sender;
                switch (code)
                {
                    case Common.DefectCodes.FAILURECLASS:
                        if (this.comboBox21.Items.Count <= 0)
                            this.comboBox21.SelectedIndex = -1;
                        else if (this.comboBox21.Items.Count == 1)
                            this.comboBox21.SelectedIndex = 0;
                        else
                        {
                            this.comboBox21.Items.Clear();
                            Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:ListMsg_Closed:Multiple FailureClass item:" + this.GetListString(this.comboBox21.Items));
                        }
                        break;

                    case Common.DefectCodes.PROBLEMCODE:
                        if (this.comboBox22.Items.Count <= 0)
                            this.comboBox22.SelectedIndex = -1;
                        else if (this.comboBox22.Items.Count == 1)
                            this.comboBox22.SelectedIndex = 0;
                        else
                        {
                            this.comboBox22.Items.Clear();
                            Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:ListMsg_Closed:Multiple ProblemCode item:" + this.GetListString(this.comboBox22.Items));
                        }
                        break;

                    case Common.DefectCodes.CAUSECODE:
                        if (this.comboBox23.Items.Count <= 0)
                            this.comboBox23.SelectedIndex = -1;
                        else if (this.comboBox23.Items.Count == 1)
                            this.comboBox23.SelectedIndex = 0;
                        else
                        {
                            this.comboBox23.Items.Clear();
                            Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:ListMsg_Closed:Multiple CauseCode item:" + this.GetListString(this.comboBox22.Items));
                        }
                        break;

                    case Common.DefectCodes.REMEDYCODE:
                        if (this.comboBox24.Items.Count <= 0)
                            this.comboBox24.SelectedIndex = -1;
                        else if (this.comboBox24.Items.Count == 1)
                            this.comboBox24.SelectedIndex = 0;
                        else
                        {
                            this.comboBox24.Items.Clear();
                            Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:ListMsg_Closed:Multiple RemedyCode item:" + this.GetListString(this.comboBox23.Items));
                        }
                        break;
                }

                this.RefreshDefectList(code);
                this.EndRefresh();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:ListMsg_Closed:" + ex.Message);
            }
        }

        private void ListMsg_OnItemSelected(Common.DefectCodes code, string item)
        {
            this.StartRefresh();
            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ListMsg_OnItemSelected:code " + code.ToString() + ", item " + item);
            switch (code)
            {
                case Common.DefectCodes.FAILURECLASS:
                    if (this.savedFailureList.Length == 1 && this.savedFailureList[0].Equals(this.nullValue))
                    {
                        this.UpdateNullList(Common.DefectCodes.FAILURECLASS);
                    }
                    else
                    {
                        this.comboBox21.Items.Clear();
                        this.comboBox21.Items.Add(item);
                    }
                    break;

                case Common.DefectCodes.PROBLEMCODE:
                    if (this.savedProblemList.Length == 1 && this.savedProblemList[0].Equals(this.nullValue))
                    {
                        this.UpdateNullList(Common.DefectCodes.PROBLEMCODE);
                    }
                    else
                    {
                        this.comboBox22.Items.Clear();
                        this.comboBox22.Items.Add(item);
                    }
                    break;

                case Common.DefectCodes.CAUSECODE:
                    if (this.savedCauseList.Length == 1 && this.savedCauseList[0].Equals(this.nullValue))
                    {
                        this.UpdateNullList(Common.DefectCodes.CAUSECODE);
                    }
                    else
                    {
                        this.comboBox23.Items.Clear();
                        this.comboBox23.Items.Add(item);
                    }
                    break;

                case Common.DefectCodes.REMEDYCODE:
                    if (this.savedRemedyList.Length == 1 && this.savedRemedyList[0].Equals(this.nullValue))
                    {
                        this.UpdateNullList(Common.DefectCodes.REMEDYCODE);
                    }
                    else
                    {
                        this.comboBox24.Items.Clear();
                        this.comboBox24.Items.Add(item);
                    }
                    break;
            }
            this.EndRefresh();
        }
        #endregion List Message Screen

        #region Page1
        private string Mark(string text)
        {
            if (!text.StartsWith("*"))
                text = "* " + text;
            return text;
        }

        private string Unmark(string text)
        {
            if (text.StartsWith("*"))
                text = text.Substring(2);
            return text;
        }

        /// <summary>
        /// Mark/Unmark the fields when the WO status is changed for indication purpose
        /// </summary>
        /// <param name="sender">event sender</param>
        /// <param name="e">event argument</param>
        private void ComboBoxStatus_SelectedIndexChanged(object sender, EventArgs e)
        {
            if (this.statusComboManualChange)
            {
                #region (Optional)
                //////Add star in the label text
                ////switch (this.comboBoxStatus.SelectedItem.ToString().ToUpper())
                ////{
                ////    case "APPR":
                ////    case "ACK":
                ////    case "EOT":
                ////    case "RJEOT":
                ////    case "REJECT":
                ////        this.label21.Text = unmark(this.label21.Text);
                ////        this.label23.Text = unmark(this.label23.Text);
                ////        this.label25.Text = unmark(this.label25.Text);
                ////        this.label26.Text = unmark(this.label26.Text);
                ////        this.label27.Text = unmark(this.label27.Text);
                ////        this.label28.Text = unmark(this.label28.Text);
                ////        this.label31.Text = unmark(this.label31.Text);
                ////        this.label32.Text = unmark(this.label32.Text);
                ////        this.label33.Text = unmark(this.label33.Text);
                ////        break;

                ////    case "INPRG":
                ////        this.label21.Text = mark(this.label21.Text);
                ////        break;

                ////    case "JOBDONE":
                ////    case "FLTFOUND":
                ////        this.label21.Text = mark(this.label21.Text);
                ////        this.label23.Text = mark(this.label23.Text);
                ////        this.label25.Text = mark(this.label25.Text);
                ////        this.label26.Text = mark(this.label26.Text);
                ////        this.label27.Text = mark(this.label27.Text);
                ////        this.label28.Text = mark(this.label28.Text);
                ////        this.label31.Text = mark(this.label31.Text);
                ////        this.label32.Text = mark(this.label32.Text);
                ////        this.label33.Text = mark(this.label33.Text);
                ////        break;
                ////}

                //////Change field background
                ////switch (this.comboBoxStatus.SelectedItem.ToString().ToUpper())
                ////{
                ////    case "APPR":
                ////    case "ACK":
                ////    case "EOT":
                ////    case "RJEOT":
                ////    case "REJECT":
                ////        this.textBox21.BackColor = Color.White;
                ////        this.textBox23.BackColor = Color.White;
                ////        this.comboBox21.BackColor = Color.White;
                ////        this.comboBox22.BackColor = Color.White;
                ////        this.comboBox23.BackColor = Color.White;
                ////        this.comboBox24.BackColor = Color.White;
                ////        this.textBox31.BackColor = Color.White;
                ////        this.textBox32.BackColor = Color.White;
                ////        this.textBox33.BackColor = Color.White;
                ////        break;

                ////    case "INPRG":
                ////        this.textBox21.BackColor = Color.LightYellow;
                ////        break;

                ////    case "JOBDONE":
                ////    case "FLTFOUND":
                ////        this.textBox21.BackColor = Color.LightYellow;
                ////        this.textBox23.BackColor = Color.LightYellow;
                ////        this.comboBox21.BackColor = Color.LightYellow;
                ////        this.comboBox22.BackColor = Color.LightYellow;
                ////        this.comboBox23.BackColor = Color.LightYellow;
                ////        this.comboBox24.BackColor = Color.LightYellow;
                ////        this.textBox31.BackColor = Color.LightYellow;
                ////        this.textBox32.BackColor = Color.LightYellow;
                ////        this.textBox33.BackColor = Color.LightYellow;
                ////        break;
                ////}
                #endregion (Optional)
            }
        }

        /// <summary>
        /// Refreshed the items shown in the status list when WO details are loaded.
        /// </summary>
        /// <param name="currentStatus">current selected status of the CMWO</param>
        /// <param name="origstatus">original status of the CMWO</param>
        private void RefreshStatusList(string origstatus, string currentstatus)
        {
            try
            {
                string CS = currentstatus.ToUpper();
                string OS = origstatus.ToUpper();

                if (OS.Equals(Common.CMWOStatus.UNKNOWN.ToString())
                    || CS.Equals(Common.CMWOStatus.UNKNOWN.ToString()))
                {
                    return;
                }

                this.statusComboManualChange = false;
                this.comboBoxStatus.Items.Clear();
                this.comboBoxStatus.Items.Add(OS);

                string list = Shared.CMStatusConfig.GetValue(OS, this.siteID);
                if (list != null)
                {
                    string[] listItems = list.Split('|');
                    for (int i = 0; i < listItems.Length; i++)
                    {
                        this.comboBoxStatus.Items.Add(listItems[i].ToUpper());
                    }
                }

                this.comboBoxStatus.SelectedItem = CS;
                this.statusComboManualChange = true;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:RefreshStatusList:" + ex.Message);
            }
        }
        #endregion Page1

        #region Page2

        #region DateTime
        /// <summary>
        /// insert the DateTime values when WO is loaded and refresh the enable and disable status of the fields.
        /// </summary>
        /// <param name="dt1">First arrival DateTime</param>
        /// <param name="dt2">Second arrival DateTime</param>
        /// <param name="dt3">Acutal job completion DateTime</param>
        /// <param name="dt4">Final job completion DateTime</param>
        /// <param name="origstatus">original CM WO status</param>
        private void RefreshDTFields(DateTime dt1, DateTime dt2, DateTime dt3, DateTime dt4, Common.CMWOStatus origstatus)
        {
            // Arrival Date/Time
            if (origstatus == Common.CMWOStatus.APPR)
            {
                this.label21.Enabled = this.textBox21.Enabled = false;
                this.arrivalDT = Common.DTForm(string.Empty);
            }
            else
            {
                this.label21.Enabled = this.textBox21.Enabled = dt1 == Common.DTForm(string.Empty);
                this.arrivalDT = dt1;
            }

            // 2nd Arrival Date/Time
            if (this.arrivalDT != Common.DTForm(string.Empty))
            {
                this.label22.Enabled = this.textBox22.Enabled = dt2 == Common.DTForm(string.Empty);
                this.secArrivalDT = dt2;
            }
            else
            {
                this.label22.Enabled = this.textBox22.Enabled = false;
                this.secArrivalDT = Common.DTForm(string.Empty);
            }

            // Acutal Job Completion Date/Time
            if (this.arrivalDT != Common.DTForm(string.Empty))
            {
                if (origstatus == Common.CMWOStatus.REJECT)
                {
                    this.label23.Enabled = this.textBox23.Enabled = true;
                }
                else
                {
                    this.label23.Enabled = this.textBox23.Enabled = dt3 == Common.DTForm(string.Empty);
                }

                this.actualJobCompDT = dt3;
            }
            else
            {
                this.label23.Enabled = this.textBox23.Enabled = false;
                this.actualJobCompDT = Common.DTForm(string.Empty);
            }

            // Final Job Completion Date/Time
            if (this.arrivalDT != Common.DTForm(string.Empty) 
                && this.secArrivalDT != Common.DTForm(string.Empty) 
                && this.actualJobCompDT != Common.DTForm(string.Empty))
            {
                if (origstatus == Common.CMWOStatus.REJECT)
                {
                    this.label24.Enabled = this.textBox24.Enabled = true;
                }
                else
                {
                    this.label24.Enabled = this.textBox24.Enabled = dt4 == Common.DTForm(string.Empty);
                }

                this.finalJobCompDT = dt4;
            }
            else
            {
                this.label24.Enabled = this.textBox24.Enabled = false;
                this.finalJobCompDT = Common.DTForm(string.Empty);
            }
        }

        private void TextBox21_LostFocus(object sender, EventArgs e)
        {
            if (!textBox21.Text.Equals(Common.DTForm(this.arrivalDT)))
            {
                this.textBox21.Text = Common.DTForm(this.arrivalDT);
                Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.CMMsg01);
            }
        }

        private void TextBox22_LostFocus(object sender, EventArgs e)
        {
            if (!textBox22.Text.Equals(Common.DTForm(this.secArrivalDT)))
            {
                this.textBox22.Text = Common.DTForm(this.secArrivalDT);
                Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.CMMsg02);
            }
        }

        private void TextBox23_LostFocus(object sender, EventArgs e)
        {
            if (!textBox23.Text.Equals(Common.DTForm(this.actualJobCompDT)))
            {
                this.textBox23.Text = Common.DTForm(this.actualJobCompDT);
                Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.CMMsg03);
            }
        }

        private void TextBox24_LostFocus(object sender, EventArgs e)
        {
            if (!textBox24.Text.Equals(Common.DTForm(this.finalJobCompDT)))
            {
                this.textBox24.Text = Common.DTForm(this.finalJobCompDT);
                Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.CMMsg04);
            }
        }
        #endregion DateTime

        #region Defect Codes (Common)
        /// <summary>
        /// Add the item into the combo list when the WO details are loaded
        /// </summary>
        /// <param name="code">the defect list</param>
        /// <param name="item">the defect code</param>
        private void ShowDefectListItem(Common.DefectCodes code, string item)
        {
            try
            {
                this.StartRefresh();
                switch (code)
                {
                    case Common.DefectCodes.FAILURECLASS:
                        this.comboBox21.Items.Clear();
                        if (!item.Equals(string.Empty))
                        {
                            this.comboBox21.Items.Add(item);
                            this.comboBox21.SelectedIndex = 0;
                        }

                        break;
                    case Common.DefectCodes.PROBLEMCODE:
                        comboBox22.Items.Clear();
                        if (!item.Equals(string.Empty) && comboBox21.SelectedIndex != -1)
                        {
                            this.comboBox22.Items.Add(item);
                            this.comboBox22.SelectedIndex = 0;
                        }

                        break;
                    case Common.DefectCodes.CAUSECODE:
                        comboBox23.Items.Clear();
                        if (!item.Equals(string.Empty) && comboBox21.SelectedIndex != -1 && comboBox22.SelectedIndex != -1)
                        {
                            this.comboBox23.Items.Add(item);
                            this.comboBox23.SelectedIndex = 0;
                        }

                        break;
                    case Common.DefectCodes.REMEDYCODE:
                        comboBox24.Items.Clear();
                        if (!item.Equals(string.Empty) && comboBox21.SelectedIndex != -1 && comboBox22.SelectedIndex != -1 && comboBox23.SelectedIndex != -1)
                        {
                            this.comboBox24.Items.Add(item);
                            this.comboBox24.SelectedIndex = 0;
                        }

                        break;
                }

                this.EndRefresh();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:ShowDefectListItem:" + ex.Message);
            }
        }

        /// <summary>
        /// general method to create the Message screen when application is waiting for the filter result.
        /// </summary>
        /// <param name="listName">name of the defect code list to be appeared in the Message screen</param>
        /// <returns>dialog result</returns>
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

        /// <summary>
        /// Taking the site ID and selected item to form the FilterRequest object
        /// </summary>
        /// <param name="code">defect code requested to update</param>
        /// <returns>FilterRequest object</returns>
        private FilterRequest FormRequest(Common.DefectCodes code)
        {
            try
            {
                FilterRequest request = new FilterRequest();
                request.SessionID = Common.SessionID;
                request.Class = code;
                request.SiteID = this.siteID;

                if (code > Common.DefectCodes.FAILURECLASS)
                    request.FailureClass = this.comboBox21.SelectedItem.ToString();
                if (code > Common.DefectCodes.PROBLEMCODE)
                    request.ProblemCode = this.comboBox22.SelectedItem.ToString();
                if (code > Common.DefectCodes.CAUSECODE)
                    request.CauseCode = this.comboBox23.SelectedItem.ToString();
                return request;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:FormRequest:" + ex.Message);
                return null;
            }
        }

        /// <summary>
        /// set the ManualChange flag as true to prevent unnecessary actions from SelectedIndexChanged()
        /// </summary>
        private void StartRefresh()
        {
            this.failureComboManualChange = false;
            this.problemComboManualChange = false;
            this.causeComboManualChange = false;
        }

        /// <summary>
        /// reset the ManualChange flag to allow user to select
        /// </summary>
        private void EndRefresh()
        {
            this.failureComboManualChange = true;
            this.problemComboManualChange = true;
            this.causeComboManualChange = true;
        }
        #endregion Defect Codes (Common)

        #region Defect Codes (Update)
        /// <summary>
        /// Check whether the list should be updated.<para/>
        ///  1: Update the list from back-end<para/>
        ///  0: Return from Message box, do not update<para/>
        /// -1: Local list should be used to update<para/>
        /// -2: Exception occurred or failed the validation test.
        /// </summary>
        /// <param name="code">defect code got focused</param>
        /// <returns>integer indicating the three cases</returns>
        private int UpdateDefectListCheck(Common.DefectCodes code)
        {
            try
            {
                int result = -1;

                if (!Shared.ListedInMsgScrn && ((TimeSpan)(DateTime.Now - Common.MsgScrnClosedDT)).TotalSeconds <= 0)
                    return 0;

                this.StartRefresh();
                switch (code)
                {
                    case Common.DefectCodes.FAILURECLASS:
                        if (this.savedFailureList == null)
                            result = 1;
                        break;
                    case Common.DefectCodes.PROBLEMCODE:
                        if (comboBox21.SelectedIndex == -1)
                        {
                            Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.CMMsg21);
                            comboBox22.Items.Clear();
                            result = -2;
                        }
                        else if (savedProblemList == null || !comboBox21.SelectedItem.ToString().Equals(savedFailureClass))
                        {
                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:UpdateListCheck:selectedFailureClass:" + comboBox21.SelectedItem.ToString());
                            result = 1;
                        }

                        break;
                    case Common.DefectCodes.CAUSECODE:
                        if (comboBox21.SelectedIndex == -1)
                        {
                            Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.CMMsg21);
                            comboBox23.Items.Clear();
                            result = -2;
                        }
                        else if (comboBox22.SelectedIndex == -1)
                        {
                            Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.CMMsg22);
                            comboBox23.Items.Clear();
                            result = -2;
                        }
                        else if (savedCauseList == null || !comboBox21.SelectedItem.ToString().Equals(savedFailureClass)
                            || !comboBox22.SelectedItem.ToString().Equals(savedProblemCode))
                        {
                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:UpdateListCheck:selectedFailureClass:" + comboBox21.SelectedItem.ToString());
                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:UpdateListCheck:selectedProblemCode:" + comboBox22.SelectedItem.ToString());
                            result = 1;
                        }

                        break;
                    case Common.DefectCodes.REMEDYCODE:
                        if (comboBox21.SelectedIndex == -1)
                        {
                            Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.CMMsg21);
                            comboBox24.Items.Clear();
                            result = -2;
                        }
                        else if (comboBox22.SelectedIndex == -1)
                        {
                            Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.CMMsg22);
                            comboBox24.Items.Clear();
                            result = -2;
                        }
                        else if (comboBox23.SelectedIndex == -1)
                        {
                            Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.CMMsg23);
                            comboBox24.Items.Clear();
                            result = -2;
                        }
                        else if (savedRemedyList == null || !comboBox21.SelectedItem.ToString().Equals(savedFailureClass)
                            || !comboBox22.SelectedItem.ToString().Equals(savedProblemCode)
                            || !comboBox23.SelectedItem.ToString().Equals(savedCauseCode))
                        {
                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:UpdateListCheck:selectedFailureClass:" + comboBox21.SelectedItem.ToString());
                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:UpdateListCheck:selectedProblemCode:" + comboBox22.SelectedItem.ToString());
                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:UpdateListCheck:selectedCauseCode:" + comboBox23.SelectedItem.ToString());
                            result = 1;
                        }

                        break;
                }

                this.EndRefresh();
                return result;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:UpdateListCheck:" + ex.Message);
                return -1;
            }
        }

        /// <summary>
        /// Update the defect list when the filter result is received from back-end.
        /// </summary>
        /// <param name="code">the defect code to be updated</param>
        /// <param name="items">filter result in string array</param>
        public void UpdateDefectList(Common.DefectCodes code, string[] items)
        {
            try
            {
                if (items.Length == 1 && items[0].Equals(string.Empty))
                {
                    this.UpdateNullList(code);
                    if (Shared.ListedInMsgScrn && !Shared.ShowNullValue)
                        this.DisplayList(code, null);
                    return;
                }

                this.nullField = Common.DefectCodes.NULL;

                this.StartRefresh();
                // Clear the saved item and list of the child class and the class itself 
                // Save the item of the parent class
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:UpdateDefectList:Save the list.");
                if (Common.DefectCodes.FAILURECLASS >= code)
                {   // FailureClass is the Child or the code itself
                    this.savedFailureClass = string.Empty;
                    this.savedFailureList = null;
                    this.comboBox21.Items.Clear();
                }
                else
                {   // Failure Class is the Parent
                    this.savedFailureClass = this.comboBox21.SelectedItem.ToString();
                }

                if (Common.DefectCodes.PROBLEMCODE >= code)
                {
                    this.savedProblemCode = string.Empty;
                    this.savedProblemList = null;
                    this.comboBox22.Items.Clear();
                }
                else
                {
                    this.savedProblemCode = this.comboBox22.SelectedItem.ToString();
                }

                if (Common.DefectCodes.CAUSECODE >= code)
                {
                    this.savedCauseCode = string.Empty;
                    this.savedCauseList = null;
                    this.comboBox23.Items.Clear();
                }
                else
                {
                    this.savedCauseCode = this.comboBox23.SelectedItem.ToString();
                }

                if (Common.DefectCodes.REMEDYCODE >= code)
                {
                    this.savedRemedyList = null;
                    this.comboBox24.Items.Clear();
                }

                // Save the list of the class itself
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:UpdateDefectList:Update combo list.");
                if (Shared.ListedInMsgScrn)
                {
                    switch (code)
                    {
                        case Common.DefectCodes.FAILURECLASS:
                            this.savedFailureList = new string[items.Length];
                            items.CopyTo(this.savedFailureList, 0);
                            break;

                        case Common.DefectCodes.PROBLEMCODE:
                            this.savedProblemList = new string[items.Length];
                            items.CopyTo(this.savedProblemList, 0);
                            break;

                        case Common.DefectCodes.CAUSECODE:
                            this.savedCauseList = new string[items.Length];
                            items.CopyTo(this.savedCauseList, 0);
                            break;

                        case Common.DefectCodes.REMEDYCODE:
                            this.savedRemedyList = new string[items.Length];
                            items.CopyTo(this.savedRemedyList, 0);
                            break;
                    }

                    this.DisplayList(code, items);
                }
                else
                {
                    switch (code)
                    {
                        case Common.DefectCodes.FAILURECLASS:
                            this.savedFailureList = new string[items.Length];
                            items.CopyTo(this.savedFailureList, 0);
                            for (int i = 0; i < items.Length; i++)
                            {
                                this.comboBox21.Items.Add(items[i]);
                            }

                            this.comboBox21.Refresh();
                            break;
                        case Common.DefectCodes.PROBLEMCODE:
                            this.savedProblemList = new string[items.Length];
                            items.CopyTo(this.savedProblemList, 0);
                            for (int i = 0; i < items.Length; i++)
                            {
                                this.comboBox22.Items.Add(items[i]);
                            }

                            this.comboBox22.Refresh();
                            break;
                        case Common.DefectCodes.CAUSECODE:
                            this.savedCauseList = new string[items.Length];
                            items.CopyTo(this.savedCauseList, 0);
                            for (int i = 0; i < items.Length; i++)
                            {
                                this.comboBox23.Items.Add(items[i]);
                            }

                            this.comboBox23.Refresh();
                            break;
                        case Common.DefectCodes.REMEDYCODE:
                            this.savedRemedyList = new string[items.Length];
                            items.CopyTo(this.savedRemedyList, 0);
                            for (int i = 0; i < items.Length; i++)
                            {
                                this.comboBox24.Items.Add(items[i]);
                            }

                            this.comboBox24.Refresh();
                            break;
                    }
                }

                this.EndRefresh();
                this.Refresh();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:UpdateDefectList:" + ex.Message);
            }
        }

        /// <summary>
        /// Update the defect list and its child lists as the default value when the filter result is empty.<para/>
        /// For display purpose only.
        /// </summary>
        /// <param name="code">the defect code to be updated</param>
        private void UpdateNullList(Common.DefectCodes code)
        {
            try
            {
                // Clear the saved item and list of the child class and the class itself 
                // Save the item of the parent class
                this.StartRefresh();
                this.nullField = code;
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:PDATaskCM:UpdateNullList:update the {0} as NULL list.", code));
                if (Shared.ShowNullValue)
                {
                    if (Common.DefectCodes.FAILURECLASS >= code)
                    {   // FailureClass is the Child or the code itself
                        this.savedFailureClass = this.nullValue;
                        this.savedFailureList = new string[1];
                        this.savedFailureList[0] = this.nullValue;
                        this.comboBox21.Items.Clear();
                        this.comboBox21.Items.Add(this.nullValue);
                        this.comboBox21.SelectedIndex = 0;
                        this.comboBox21.Refresh();
                    }
                    else
                    {   // FailureClass is the Parent
                        this.savedFailureClass = this.comboBox21.SelectedItem.ToString();
                    }

                    if (Common.DefectCodes.PROBLEMCODE >= code)
                    {
                        this.savedProblemCode = this.nullValue;
                        this.savedProblemList = new string[1];
                        this.savedProblemList[0] = this.nullValue;
                        this.comboBox22.Items.Clear();
                        this.comboBox22.Items.Add(this.nullValue);
                        this.comboBox22.SelectedIndex = 0;
                        this.comboBox22.Refresh();
                    }
                    else
                    {
                        this.savedProblemCode = this.comboBox22.SelectedItem.ToString();
                    }

                    if (Common.DefectCodes.CAUSECODE >= code)
                    {
                        this.savedCauseCode = this.nullValue;
                        this.savedCauseList = new string[1];
                        this.savedCauseList[0] = this.nullValue;
                        this.comboBox23.Items.Clear();
                        this.comboBox23.Items.Add(this.nullValue);
                        this.comboBox23.SelectedIndex = 0;
                        this.comboBox23.Refresh();
                    }
                    else
                    {
                        this.savedCauseCode = this.comboBox23.SelectedItem.ToString();
                    }

                    if (Common.DefectCodes.REMEDYCODE >= code)
                    {
                        this.savedRemedyList = new string[1];
                        this.savedRemedyList[0] = this.nullValue;
                        this.comboBox24.Items.Clear();
                        this.comboBox24.Items.Add(this.nullValue);
                        this.comboBox24.SelectedIndex = 0;
                        this.comboBox24.Refresh();
                    }
                }
                else
                {
                    if (Common.DefectCodes.FAILURECLASS >= code)
                    {
                        this.savedFailureClass = this.nullValue;
                        this.savedFailureList = new string[1];
                        this.savedFailureList[0] = this.nullValue;
                        this.comboBox21.Items.Clear();
                        this.comboBox21.Refresh();
                    }
                    else
                    {
                        this.savedFailureClass = this.comboBox21.SelectedItem.ToString();
                    }

                    if (Common.DefectCodes.PROBLEMCODE >= code)
                    {
                        this.savedProblemCode = this.nullValue;
                        this.savedProblemList = new string[1];
                        this.savedProblemList[0] = this.nullValue;
                        this.comboBox22.Items.Clear();
                        this.comboBox22.Refresh();
                    }
                    else
                    {
                        this.savedProblemCode = this.comboBox22.SelectedItem.ToString();
                    }

                    if (Common.DefectCodes.CAUSECODE >= code)
                    {
                        this.savedCauseCode = this.nullValue;
                        this.savedCauseList = new string[1];
                        this.savedCauseList[0] = this.nullValue;
                        this.comboBox23.Items.Clear();
                        this.comboBox23.Refresh();
                    }
                    else
                    {
                        this.savedCauseCode = this.comboBox23.SelectedItem.ToString();
                    }

                    if (Common.DefectCodes.REMEDYCODE >= code)
                    {
                        this.savedRemedyList = new string[1];
                        this.savedRemedyList[0] = this.nullValue;
                        this.comboBox24.Items.Clear();
                        this.comboBox24.Refresh();
                    }
                }

                this.EndRefresh();
                this.Refresh();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:UpdateNullList:" + ex.Message);
            }
        }

        /// <summary>
        /// used when there is no response from the backend;<para/>
        /// only the combo list is cleared, the saved list will be kept.
        /// </summary>
        /// <param name="code">the defect code requested</param>
        private void ClearDefectLists(Common.DefectCodes code)
        {
            this.StartRefresh();
            if (Common.DefectCodes.FAILURECLASS >= code)
                this.comboBox21.Items.Clear();
            if (Common.DefectCodes.PROBLEMCODE >= code)
                this.comboBox22.Items.Clear();
            if (Common.DefectCodes.CAUSECODE >= code)
                this.comboBox23.Items.Clear();
            if (Common.DefectCodes.REMEDYCODE >= code)
                this.comboBox24.Items.Clear();
            this.EndRefresh();
        }

        private void ComboBox21_GotFocus(object sender, EventArgs e)
        {
            try
            {
                Common.ResetTimeoutStamp();

                if (Shared.ListedInMsgScrn)
                    this.buttonSave.Focus();

                int updateResult = this.UpdateDefectListCheck(Common.DefectCodes.FAILURECLASS);

                if (updateResult == 0)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox21_GotFocus:Retrun from Message box.");
                }
                else if (updateResult == -1)
                {
                    if (Shared.ListedInMsgScrn)
                    {   // Similar to restoring the list if the drop-down list is used.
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
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox21_GotFocus:Load local list.");
                    }
                }
                else if (updateResult == -2)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox21_GotFocus:Failed validation.");
                }
                else if (updateResult > 0)
                {
                    FilterRequest filterrequest = this.FormRequest(Common.DefectCodes.FAILURECLASS);
                    if (filterrequest == null) return;

                    byte[] bytes = SendDataPackets.SetDataPackets(Message.HEADER.FILTERREQUEST, filterrequest.ToString());

                    if (Shared.TEST())
                    {
                        string[] strs = { "FailureClass1", "FailureClass2", "FailureClass3" };

                        SocketController.ActiveScrnQueue.Enqueue(Common.Screen.CMWODETAILS);
                        FilterResult filterResult = new FilterResult(Common.DefectCodes.FAILURECLASS, strs);
                        Message testMessage = new Message(Message.HEADER.FILTERRESULT, filterResult.ToString());
                        ReceivedDataPackets.ParseMessage(testMessage.ToString());
                    }
                    else
                    {
                        if (bytes != null)
                        {
                            Common.SocketController.SendData(bytes, Common.Screen.CMWODETAILS);
                            switch (this.Msg_DefectList("Failure Class"))
                            {
                                case DialogResult.Ignore:
                                    // Message Screen is closed internally
                                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox21_GotFocus:Reply received.");
                                    break;
                                case DialogResult.OK:
                                    // Message Screen has been changed to ACK style and OK is clicked
                                    this.ClearDefectLists(Common.DefectCodes.FAILURECLASS);
                                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox21_GotFocus:No reply received.");
                                    break;
                                case DialogResult.None:
                                    // Just returned from previous message box
                                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox21_GotFocus:Returned from message screen.");
                                    break;
                            }
                        }
                    }
                }
                else
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox21_GotFocus:Invalid result " + updateResult);
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:ComboBox21_GotFocus:" + ex.Message);
            }
        }

        private void ComboBox22_GotFocus(object sender, EventArgs e)
        {
            try
            {
                Common.ResetTimeoutStamp();

                if (Shared.ListedInMsgScrn)
                    this.buttonSave.Focus();

                int updateResult = this.UpdateDefectListCheck(Common.DefectCodes.PROBLEMCODE);

                if (updateResult == 0)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox22_GotFocus:Retrun from Message box.");
                }
                else if (updateResult == -1)
                {
                    if (Shared.ListedInMsgScrn)
                    {
                        if (!Shared.ShowNullValue && this.savedProblemList.Length == 1 && this.savedProblemList[0].Equals(this.nullValue))
                        {
                            this.DisplayList(Common.DefectCodes.PROBLEMCODE, null);
                        }
                        else
                        {
                            this.DisplayList(Common.DefectCodes.PROBLEMCODE, this.savedProblemList);
                        }
                    }
                    else
                    {
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox22_GotFocus:Load local list.");
                    }
                }
                else if (updateResult == -2)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox22_GotFocus:Failed validation.");
                }
                else if (updateResult > 0)
                {
                    FilterRequest filterrequest = this.FormRequest(Common.DefectCodes.PROBLEMCODE);
                    if (filterrequest == null) return;

                    byte[] bytes = SendDataPackets.SetDataPackets(Message.HEADER.FILTERREQUEST, filterrequest.ToString());

                    if (Shared.TEST())
                    {
                        if (this.comboBox21.SelectedItem.ToString().Equals("FailureClass1"))
                        {
                            string[] strs = { "ProblemCode1", "ProblemCode2", "ProblemCode3" };

                            SocketController.ActiveScrnQueue.Enqueue(Common.Screen.CMWODETAILS);
                            FilterResult filterResult = new FilterResult(Common.DefectCodes.PROBLEMCODE, strs);
                            Message testMessage = new Message(Message.HEADER.FILTERRESULT, filterResult.ToString());
                            ReceivedDataPackets.ParseMessage(testMessage.ToString());
                        }
                        else
                        {
                            this.ClearDefectLists(Common.DefectCodes.PROBLEMCODE);
                        }
                    }
                    else
                    {
                        if (bytes != null)
                        {
                            Common.SocketController.SendData(bytes, Common.Screen.CMWODETAILS);
                            switch (this.Msg_DefectList("Problem Code"))
                            {
                                case DialogResult.Ignore:
                                    // Message Screen is closed internally
                                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox22_GotFocus:Reply received.");
                                    break;
                                case DialogResult.OK:
                                    // Message Screen has been changed to ACK style and OK is clicked
                                    this.ClearDefectLists(Common.DefectCodes.PROBLEMCODE);
                                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox22_GotFocus:No reply received.");
                                    break;
                                case DialogResult.None:
                                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox22_GotFocus:Returned from message screen.");
                                    break;
                            }
                        }
                    }
                }
                else
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox22_GotFocus:Invalid result " + updateResult);
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:ComboBox22_GotFocus:" + ex.Message);
            }
        }

        private void ComboBox23_GotFocus(object sender, EventArgs e)
        {
            try
            {
                Common.ResetTimeoutStamp();

                if (Shared.ListedInMsgScrn)
                    this.buttonSave.Focus();

                int updateResult = this.UpdateDefectListCheck(Common.DefectCodes.CAUSECODE);

                if (updateResult == 0)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox23_GotFocus:Retrun from Message box.");
                }
                else if (updateResult == -1)
                {
                    if (Shared.ListedInMsgScrn)
                    {
                        if (!Shared.ShowNullValue && this.savedCauseList.Length == 1 && this.savedCauseList[0].Equals(this.nullValue))
                        {
                            this.DisplayList(Common.DefectCodes.CAUSECODE, null);
                        }
                        else
                        {
                            this.DisplayList(Common.DefectCodes.CAUSECODE, this.savedCauseList);
                        }
                    }
                    else
                    {
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox23_GotFocus:Load local list.");
                    }
                }
                else if (updateResult == -2)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox23_GotFocus:Failed validation.");
                }
                else if (updateResult > 0)
                {
                    FilterRequest filterrequest = this.FormRequest(Common.DefectCodes.CAUSECODE);
                    if (filterrequest == null) return;

                    byte[] bytes = SendDataPackets.SetDataPackets(Message.HEADER.FILTERREQUEST, filterrequest.ToString());

                    if (Shared.TEST())
                    {
                        if (this.comboBox22.SelectedItem.ToString().Equals("ProblemCode1"))
                        {
                            string[] strs = { "CauseCode1", "CauseCode2", "CauseCode3" };

                            SocketController.ActiveScrnQueue.Enqueue(Common.Screen.CMWODETAILS);
                            FilterResult filterResult = new FilterResult(Common.DefectCodes.CAUSECODE, strs);
                            Message testMessage = new Message(Message.HEADER.FILTERRESULT, filterResult.ToString());
                            ReceivedDataPackets.ParseMessage(testMessage.ToString());
                        }
                        else
                        {
                            this.ClearDefectLists(Common.DefectCodes.CAUSECODE);
                        }
                    }
                    else
                    {
                        if (bytes != null)
                        {
                            Common.SocketController.SendData(bytes, Common.Screen.CMWODETAILS);
                            switch (this.Msg_DefectList("Cause Code"))
                            {
                                case DialogResult.Ignore:
                                    // Message Screen is closed internally
                                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox23_GotFocus:Reply received.");
                                    break;
                                case DialogResult.OK:
                                    // Message Screen has been changed to ACK style and OK is clicked
                                    this.ClearDefectLists(Common.DefectCodes.CAUSECODE);
                                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox23_GotFocus:No reply received.");
                                    break;
                                case DialogResult.None:
                                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox23_GotFocus:Returned from message screen.");
                                    break;
                            }
                        }
                    }
                }
                else
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox23_GotFocus:Invalid result " + updateResult);
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:ComboBox23_GotFocus:" + ex.Message);
            }
        }

        private void ComboBox24_GotFocus(object sender, EventArgs e)
        {
            try
            {
                Common.ResetTimeoutStamp();

                if (Shared.ListedInMsgScrn)
                    this.buttonSave.Focus();

                int updateResult = this.UpdateDefectListCheck(Common.DefectCodes.REMEDYCODE);

                if (updateResult == 0)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox24_GotFocus:Retrun from Message box.");
                }
                else if (updateResult == -1)
                {
                    if (Shared.ListedInMsgScrn)
                    {
                        if (!Shared.ShowNullValue && this.savedRemedyList.Length == 1 && this.savedRemedyList[0].Equals(this.nullValue))
                        {
                            this.DisplayList(Common.DefectCodes.REMEDYCODE, null);
                        }
                        else
                        {
                            this.DisplayList(Common.DefectCodes.REMEDYCODE, this.savedRemedyList);
                        }
                    }
                    else
                    {
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox24_GotFocus:Load local list.");
                    }
                }
                else if (updateResult == -2)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox24_GotFocus:Failed validation.");
                }
                else if (updateResult > 0)
                {
                    FilterRequest filterrequest = this.FormRequest(Common.DefectCodes.REMEDYCODE);
                    if (filterrequest == null) return;

                    byte[] bytes = SendDataPackets.SetDataPackets(Message.HEADER.FILTERREQUEST, filterrequest.ToString());

                    if (Shared.TEST())
                    {
                        if (this.comboBox23.SelectedItem.ToString().Equals("CauseCode1"))
                        {
                            string[] strs = { "RemedyCode1", "RemedyCode2", "RemedyCode3" };

                            SocketController.ActiveScrnQueue.Enqueue(Common.Screen.CMWODETAILS);
                            FilterResult filterResult = new FilterResult(Common.DefectCodes.REMEDYCODE, strs);
                            Message testMessage = new Message(Message.HEADER.FILTERRESULT, filterResult.ToString());
                            ReceivedDataPackets.ParseMessage(testMessage.ToString());
                        }
                        else
                        {
                            this.ClearDefectLists(Common.DefectCodes.REMEDYCODE);
                        }
                    }
                    else
                    {
                        if (bytes != null)
                        {
                            Common.SocketController.SendData(bytes, Common.Screen.CMWODETAILS);
                            switch (this.Msg_DefectList("Remedy Code"))
                            {
                                case DialogResult.Ignore:
                                    // Message Screen is closed internally
                                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox24_GotFocus:Reply received.");
                                    break;
                                case DialogResult.OK:
                                    // Message Screen has been changed to ACK style and OK is clicked
                                    this.ClearDefectLists(Common.DefectCodes.REMEDYCODE);
                                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox24_GotFocus:No reply received.");
                                    break;
                                case DialogResult.None:
                                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox24_GotFocus:Returned from message screen.");
                                    break;
                            }
                        }
                    }
                }
                else
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:ComboBox24_GotFocus:Invalid result " + updateResult);
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:ComboBox24_GotFocus:" + ex.Message);
            }
        }
        #endregion Defect Codes (Update)

        #region Defect Codes (Refresh)
        /// <summary>
        /// used when the selected codes become different from the saved ones.<para/>
        /// all the child combo lists will be cleared.
        /// </summary>
        /// <param name="code">the defect code been changed</param>
        private void ClearChildDefectLists(Common.DefectCodes code)
        {
            this.StartRefresh();
            if (Common.DefectCodes.FAILURECLASS > code)
                this.comboBox21.Items.Clear();
            if (Common.DefectCodes.PROBLEMCODE > code)
                this.comboBox22.Items.Clear();
            if (Common.DefectCodes.CAUSECODE > code)
                this.comboBox23.Items.Clear();
            if (Common.DefectCodes.REMEDYCODE > code)
                this.comboBox24.Items.Clear();
            this.EndRefresh();
        }

        /// <summary>
        /// Used when the selected parent codes become the same as the saved ones.<para/>
        /// only the one combo list will be restored from the saved list.<para/>
        /// Items will be inserted only <para/>
        /// (1) when the parent list has been manually changed, and<para/>
        /// (2) when the selected parents are different from the saved value<para/>
        /// <para/>
        /// When the selected parents are different from the saved vlaue, the list should be cleared in advance.<para/>
        /// Thus this list doesn't have to be cleared again before adding items.
        /// </summary>
        /// <param name="code">defect code needs to be restored</param>
        private void RestoreDefectList(Common.DefectCodes code)
        {
            try
            {
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:RestoreDefectList " + code.ToString());
                this.StartRefresh();
                switch (code)
                {
                    case Common.DefectCodes.FAILURECLASS:
                        // The top level will not be restroed in all cases.
                        break;
                    case Common.DefectCodes.PROBLEMCODE:
                        if (Shared.ShowNullValue || this.savedProblemList.Length != 1 || !this.savedProblemList[0].Equals(this.nullValue))
                        {
                            for (int i = 0; i < this.savedProblemList.Length; i++)
                            {
                                this.comboBox22.Items.Add(this.savedProblemList[i]);
                            }
                        }

                        break;
                    case Common.DefectCodes.CAUSECODE:
                        if (Shared.ShowNullValue || this.savedCauseList.Length != 1 || !this.savedCauseList[0].Equals(this.nullValue))
                        {
                            for (int i = 0; i < this.savedCauseList.Length; i++)
                            {
                                this.comboBox23.Items.Add(this.savedCauseList[i]);
                            }
                        }

                        break;
                    case Common.DefectCodes.REMEDYCODE:
                        if (Shared.ShowNullValue || this.savedRemedyList.Length != 1 || !this.savedRemedyList[0].Equals(this.nullValue))
                        {
                            for (int i = 0; i < this.savedRemedyList.Length; i++)
                            {
                                this.comboBox24.Items.Add(this.savedRemedyList[i]);
                            }
                        }

                        break;
                }

                this.EndRefresh();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:RestoreDefectList:" + ex.Message);
            }
        }

        /// <summary>
        /// Used only when the one of the list has been manually changed and its child list will be refreshed.<para/>
        /// The selected index of empty combo list cannot be changed, thus this can only be triggered in two cases:<para/>
        /// (1) PDA has updated with new list or<para/>
        /// (2) PDA shows saved list<para/>
        /// <para/>
        /// In both cases, the parent and the list has been synchronized.<para/>
        /// Thus it is unnecessary to check the setting of parent class again, and only check the current list.
        /// </summary>
        /// <param name="code">the defect code which is changed</param>
        private void RefreshDefectList(Common.DefectCodes code)
        {
            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDATaskCM:RefreshDefectList " + code.ToString());
            try
            {
                switch (code)
                {
                    case Common.DefectCodes.FAILURECLASS:
                        if (this.comboBox21.Items.Count > 0
                            && this.comboBox21.SelectedIndex >= 0
                            && this.comboBox21.SelectedItem.ToString().Equals(this.savedFailureClass))
                        {
                            if (this.savedFailureClass.Equals(this.nullValue))
                            {
                                this.UpdateNullList(Common.DefectCodes.FAILURECLASS);
                            }
                            else if (!Shared.ListedInMsgScrn)
                            {   // The list is restored when the combo-box is clicked if the List Message Screen is used.
                                this.RestoreDefectList(Common.DefectCodes.PROBLEMCODE);
                            }
                        }
                        else
                        {
                            this.ClearChildDefectLists(Common.DefectCodes.FAILURECLASS);
                        }

                        break;
                    case Common.DefectCodes.PROBLEMCODE:
                        if (this.comboBox22.Items.Count > 0
                            && this.comboBox22.SelectedIndex >= 0
                            && this.comboBox22.SelectedItem.ToString().Equals(this.savedProblemCode))
                        {
                            if (this.savedProblemCode.Equals(this.nullValue))
                            {
                                this.UpdateNullList(Common.DefectCodes.PROBLEMCODE);
                            }
                            else if (!Shared.ListedInMsgScrn)
                            {
                                this.RestoreDefectList(Common.DefectCodes.CAUSECODE);
                            }
                        }
                        else
                        {
                            this.ClearChildDefectLists(Common.DefectCodes.PROBLEMCODE);
                        }

                        break;
                    case Common.DefectCodes.CAUSECODE:
                        if (this.comboBox23.Items.Count > 0
                            && this.comboBox23.SelectedIndex >= 0
                            && this.comboBox23.SelectedItem.ToString().Equals(this.savedCauseCode))
                        {
                            if (this.savedCauseCode.Equals(this.nullValue))
                            {
                                this.UpdateNullList(Common.DefectCodes.CAUSECODE);
                            }
                            else if (!Shared.ListedInMsgScrn)
                            {
                                this.RestoreDefectList(Common.DefectCodes.REMEDYCODE);
                            }
                        }
                        else
                        {
                            this.ClearChildDefectLists(Common.DefectCodes.CAUSECODE);
                        }

                        break;
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:RefreshDefectList:" + code.ToString() + ":" + ex.Message);
            }
        }

        private void ComboBox21_SelectedIndexChanged(object sender, EventArgs e)
        {
            if (this.failureComboManualChange)
            {
                this.RefreshDefectList(Common.DefectCodes.FAILURECLASS);
            }
        }

        private void ComboBox22_SelectedIndexChanged(object sender, EventArgs e)
        {
            if (this.problemComboManualChange)
            {
                this.RefreshDefectList(Common.DefectCodes.PROBLEMCODE);
            }
        }

        private void ComboBox23_SelectedIndexChanged(object sender, EventArgs e)
        {
            if (this.causeComboManualChange)
            {
                this.RefreshDefectList(Common.DefectCodes.CAUSECODE);
            }
        }
        #endregion Defect Codes (Refresh)

        #endregion Page2

        #region Page3
        /// <summary>
        /// Refresh the weather condition checkboxes to enable and disable the checkboxes according to the matrix
        /// </summary>
        /// <param name="site">work order site ID</param>
        /// <param name="status">list of integer indicators the selection status of the checkboxes</param>
        private void RefreshWeatherList(string site, string status)
        {
            try
            {
                this.weatherList = Shared.WeatherConfig.GetRow(site);
                if (this.weatherList == null)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:RefreshWeatherList:Site " + site + " doesn't exist.");
                }
                else
                {
                    checkBoxSunny.Enabled = Convert.ToBoolean(Shared.WeatherConfig.GetColValue(this.weatherList, "Sunny"));
                    checkBoxRaining.Enabled = Convert.ToBoolean(Shared.WeatherConfig.GetColValue(this.weatherList, "Raining"));
                    checkBoxDrizzling.Enabled = Convert.ToBoolean(Shared.WeatherConfig.GetColValue(this.weatherList, "Drizzling"));
                    checkBoxCloudy.Enabled = Convert.ToBoolean(Shared.WeatherConfig.GetColValue(this.weatherList, "Cloudy"));
                    checkBoxHRain.Enabled = Convert.ToBoolean(Shared.WeatherConfig.GetColValue(this.weatherList, "HeavyRain"));
                    labelHRain.Enabled = Convert.ToBoolean(Shared.WeatherConfig.GetColValue(this.weatherList, "HeavyRain"));
                    checkBoxTLighting.Enabled = Convert.ToBoolean(Shared.WeatherConfig.GetColValue(this.weatherList, "ThunderLighting"));
                    labelTLighting.Enabled = Convert.ToBoolean(Shared.WeatherConfig.GetColValue(this.weatherList, "ThunderLighting"));
                    this.Refresh();
                }

                if (status.Length == 6 && status.IndexOf('1') == status.LastIndexOf('1'))
                {
                    this.checkBoxSunny.Checked = status[0].Equals('1') && this.checkBoxSunny.Enabled;
                    this.checkBoxRaining.Checked = status[1].Equals('1') && this.checkBoxRaining.Enabled;
                    this.checkBoxDrizzling.Checked = status[2].Equals('1') && this.checkBoxDrizzling.Enabled;
                    this.checkBoxCloudy.Checked = status[3].Equals('1') && this.checkBoxCloudy.Enabled;
                    this.checkBoxHRain.Checked = status[4].Equals('1') && this.checkBoxHRain.Enabled;
                    this.checkBoxTLighting.Checked = status[5].Equals('1') && this.checkBoxTLighting.Enabled;
                }
                else
                {
                    this.checkBoxSunny.Checked = false;
                    this.checkBoxRaining.Checked = false;
                    this.checkBoxDrizzling.Checked = false;
                    this.checkBoxCloudy.Checked = false;
                    this.checkBoxHRain.Checked = false;
                    this.checkBoxTLighting.Checked = false;
                    Shared.PDALogger(Shared.LOGLEVEL.ERROR, string.Format("PDA:PDATaskCM:RefreshWeatherList:Status:{0}, count:{1}.", status, status.Length.ToString()));
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:RefreshWeatherList:" + ex.Message);
            }
        }

        private void TextBox33_GotFocus(object sender, EventArgs e)
        {
            Common.ResetTimeoutStamp();
            if (((TimeSpan)(DateTime.Now - this.calendarLostFocusTime)).TotalSeconds > 0)
            {
                this.monthCalendar1.Focus();
                this.ShowCalendar(Common.ReScaler(this.textBox33.Top));

                try
                {
                    if (this.textBox33.Text.Equals(string.Empty))
                        this.monthCalendar1.SelectionStart = Common.Now();
                    else
                        this.monthCalendar1.SelectionStart = Common.DTForm(this.textBox33.Text);
                }
                catch (FormatException)
                {
                    this.textBox33.Text = string.Format("{0:dd/MM/yyyy} {1:HH:mm:ss}", this.monthCalendar1.SelectionStart, DateTime.Now);
                }
                catch (Exception ex)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:TextBox33_GotFocus:" + ex.Message);
                }
            }
        }

        private void TextBox33_LostFocus(object sender, EventArgs e)
        {
            if (!this.monthCalendar1.Focused)
            {
                try
                {
                    this.veriDT = Common.DTForm(this.textBox33.Text);
                }
                catch (FormatException)
                {
                    this.textBox33.Text = string.Empty;
                    MessageBox.Show("Please use DD/MM/YYYY HH:MM:SS format");
                }
                catch (Exception ex)
                {
                    this.textBox33.Text = string.Empty;
                    Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDATaskCM:TextBox33_LostFocus:" + ex.Message);
                }
            }
        }

        /// <summary>
        /// Show calendar at specified location
        /// </summary>
        /// <param name="top">the top location of the attached field</param>
        private void ShowCalendar(int top)
        {
            int calendarHeight = Common.ReScaler(this.monthCalendar1.Height);
            this.monthCalendar1.Location = Common.Scaler(new Point(40, top - 10 - calendarHeight));
            this.monthCalendar1.Visible = true;
        }

        private void MonthCalendar1_DateChanged(object sender, DateRangeEventArgs e)
        {
            this.textBox33.Text = Common.DForm(this.monthCalendar1.SelectionStart) + " " + Common.TForm(DateTime.Now);
        }

        private void MonthCalendar1_LostFocus(object sender, EventArgs e)
        {
            this.monthCalendar1.Hide();
            this.calendarLostFocusTime = DateTime.Now;
        }

        /// <summary>
        /// Disable the checkboxes which are not selected, (called when any of the checkbox is checked)
        /// </summary>
        /// <param name="i">indicator for the checkbox</param>
        private void UpdateWeatherList(int i)
        {
            if (i != 1) { this.checkBoxSunny.Checked = false; this.checkBoxSunny.Enabled = false; }
            if (i != 2) { this.checkBoxRaining.Checked = false; this.checkBoxRaining.Enabled = false; }
            if (i != 3) { this.checkBoxDrizzling.Checked = false; this.checkBoxDrizzling.Enabled = false; }
            if (i != 4) { this.checkBoxCloudy.Checked = false; this.checkBoxCloudy.Enabled = false; }
            if (i != 5) { this.checkBoxHRain.Checked = false; this.checkBoxHRain.Enabled = false; this.labelHRain.Enabled = false; }
            if (i != 6) { this.checkBoxTLighting.Checked = false; this.checkBoxTLighting.Enabled = false; this.labelTLighting.Enabled = false; }
        }

        private void CheckBoxSunny_CheckStateChanged(object sender, EventArgs e)
        {
            Common.ResetTimeoutStamp();
            if (this.checkBoxSunny.Checked)
                this.UpdateWeatherList(1);
            else this.RefreshWeatherList(this.siteID, "000000");
        }

        private void CheckBoxRaining_CheckStateChanged(object sender, EventArgs e)
        {
            Common.ResetTimeoutStamp();
            if (this.checkBoxRaining.Checked)
                this.UpdateWeatherList(2);
            else this.RefreshWeatherList(this.siteID, "000000");
        }

        private void CheckBoxDrizzling_CheckStateChanged(object sender, EventArgs e)
        {
            Common.ResetTimeoutStamp();
            if (this.checkBoxDrizzling.Checked)
                this.UpdateWeatherList(3);
            else this.RefreshWeatherList(this.siteID, "000000");
        }

        private void CheckBoxCloudy_CheckStateChanged(object sender, EventArgs e)
        {
            Common.ResetTimeoutStamp();
            if (this.checkBoxCloudy.Checked)
                this.UpdateWeatherList(4);
            else this.RefreshWeatherList(this.siteID, "000000");
        }

        private void CheckBoxHRain_CheckStateChanged(object sender, EventArgs e)
        {
            Common.ResetTimeoutStamp();
            if (this.checkBoxHRain.Checked)
                this.UpdateWeatherList(5);
            else this.RefreshWeatherList(this.siteID, "000000");
        }

        private void CheckBoxTLighting_CheckStateChanged(object sender, EventArgs e)
        {
            Common.ResetTimeoutStamp();
            if (this.checkBoxTLighting.Checked)
                this.UpdateWeatherList(6);
            else this.RefreshWeatherList(this.siteID, "000000");
        }
        #endregion Page3
    }
}