// <copyright file="PDAWO.cs" company="Steria Asia">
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
    using log4net;
    using log4net.Config;
    using PDA.MessageTypes;
    using RFIDLib;
    using Share;

    /// <summary>
    /// Screen displaying WO search function and result list
    /// </summary>
    public partial class PDAWO : Form
    {
        public DelegateDataReceived WODataReceived;
        public DelegateRFIDScanned WORFIDScanned;

        public PDATaskPM TaskScrnPM = null;
        public PDATaskCM TaskScrnCM = null;

        private const int INDEXCM = 0;
        private const int INDEXPM = 1;
        private const int INDEXINBOX = 2;

        private Common.PDAWOStyle screenStyle;

        private DataSet cmResultDataSet = null;
        private DataSet pmResultDataSet = null;
        private string cmTableName = "WOList";
        private string pmTableName = "TaskList";
        private DataGridTableStyle tableStyle = new DataGridTableStyle();

        public PDAWO()
        {
            this.InitializeComponent();
            this.DefaultStyle();
            this.SubscribeEvents();
        }

        public delegate void DelegateRFIDScanned(byte[] bytes);

        public delegate void DelegateDataReceived(string str);

        public event EventHandler LogoutRequest;

        #region Form style
        // Default style
        public void DefaultStyle()
        {
            this.comboBoxWOType.SelectedIndex = INDEXCM;
            this.CMSearchStyle();
        }

        public void DefaultStyle(object sender, EventArgs e)
        {
            this.comboBoxWOType.SelectedIndex = INDEXCM;
            this.CMSearchStyle();
        }

        private void ClearFields()
        {
            this.textBoxEquipID.Text = string.Empty;
            this.textBoxWOID.Text = string.Empty;
        }

        // Parent styles
        private void SearchStyle()
        {
            this.Text = "WO Search";
            this.labelEquipType.Visible = false;
            this.dataGridList.Visible = false;
            this.menuItemScan.Enabled = true;
            this.menuItemScan.Text = "Scan";

            this.panelSearch.Visible = true;
            this.buttonBack.Text = "Logout";
            this.buttonDelAll.Visible = false;
            this.buttonDelete.Visible = false;

            this.labelEquipID.Text = "Equipment ID:";
            this.textBoxEquipID.BorderStyle = BorderStyle.FixedSingle;
            this.labelEquipType.Visible = false;
            this.textBoxEquipType.Visible = false;
        }

        private void ListStyle()
        {
            this.panelSearch.Visible = false;
            this.menuItemScan.Enabled = false;
            this.menuItemScan.Text = string.Empty;

            this.buttonSearch.Visible = true;
            this.buttonSearch.Text = "Select";
            this.buttonBack.Text = "Back";
        }

        // Children styles
        private void CMSearchStyle()
        {
            this.SearchStyle();
            this.labelWOID.Visible = true;
            this.textBoxWOID.Visible = true;

            this.buttonSearch.Visible = true;
            this.buttonSearch.Text = "Search";

            this.labelEquipID.Width = Common.Scaler(80);
            this.labelEquipID.Location = Common.Scaler(new Point(5, 76));
            this.labelEquipID.Visible = true;
            this.textBoxEquipID.Width = Common.Scaler(140);
            this.textBoxEquipID.Location = Common.Scaler(new Point(90, 74));
            this.textBoxEquipID.Visible = true;
            this.textBoxEquipID.ReadOnly = false;

            this.labelSearchInfo.Text = Shared.WOMsg03;
            this.screenStyle = Common.PDAWOStyle.CMSEARCH;
        }

        private void PMSearchStyle()
        {
            this.SearchStyle();
            this.labelWOID.Visible = false;
            this.textBoxWOID.Visible = false;

            this.buttonSearch.Visible = false;

            this.labelEquipID.Visible = false;
            this.textBoxEquipID.Visible = false;

            this.labelSearchInfo.Text = Shared.WOMsg01;
            this.screenStyle = Common.PDAWOStyle.PMSEARCH;
        }

        private void WOListStyle()
        {
            this.ListStyle();
            this.Text = "WO List - CM";

            this.buttonDelAll.Visible = false;
            this.buttonDelete.Visible = false;

            this.labelEquipID.Width = Common.Scaler(90);
            this.labelEquipID.Location = Common.Scaler(new Point(10, 5));
            this.labelEquipID.Visible = true;
            this.textBoxEquipID.Width = Common.Scaler(130);
            this.textBoxEquipID.Location = Common.Scaler(new Point(105, 5));
            this.textBoxEquipID.Visible = true;
            this.textBoxEquipID.ReadOnly = true;
            this.textBoxEquipID.BorderStyle = BorderStyle.None;
            this.textBoxEquipID.BackColor = Color.White;
            this.labelEquipType.Visible = true;
            this.textBoxEquipType.Visible = true;

            this.dataGridList.Height = Common.Scaler(195);
            this.dataGridList.Location = Common.Scaler(new Point(5, 40));
            this.screenStyle = Common.PDAWOStyle.CMWOLIST;
            this.dataGridList.Visible = true;
        }

        private void TaskListStyle()
        {
            this.ListStyle();
            this.Text = "Task List - PM";

            this.buttonDelAll.Visible = false;
            this.buttonDelete.Visible = false;

            this.labelEquipID.Width = Common.Scaler(90);
            this.labelEquipID.Location = Common.Scaler(new Point(10, 5));
            this.labelEquipID.Visible = true;
            this.textBoxEquipID.Width = Common.Scaler(130);
            this.textBoxEquipID.Location = Common.Scaler(new Point(105, 5));
            this.textBoxEquipID.Visible = true;
            this.textBoxEquipID.ReadOnly = true;
            this.textBoxEquipID.BorderStyle = BorderStyle.None;
            this.textBoxEquipID.BackColor = Color.White;
            this.labelEquipType.Visible = true;
            this.textBoxEquipType.Visible = true;

            this.dataGridList.Height = Common.Scaler(195);
            this.dataGridList.Location = Common.Scaler(new Point(5, 40));
            this.screenStyle = Common.PDAWOStyle.PMWOLIST;
            this.dataGridList.Visible = true;
        }

        private void InBoxListStyle()
        {
            this.ListStyle();
            this.Text = "WO List - Inbox";

            this.buttonDelAll.Visible = true;
            this.buttonDelete.Visible = true;

            this.labelEquipID.Visible = false;
            this.textBoxEquipID.Visible = false;
            this.labelEquipType.Visible = false;

            this.dataGridList.Height = Common.Scaler(225);
            this.dataGridList.Location = Common.Scaler(new Point(5, 10));
            this.screenStyle = Common.PDAWOStyle.INBOXLIST;
            this.dataGridList.Visible = true;
        }
        #endregion Form style

        #region Event Actions
        private void SubscribeEvents()
        {
            this.WODataReceived = new DelegateDataReceived(this.OnDataReceived);
            this.WORFIDScanned = new DelegateRFIDScanned(this.OnRFIDScanned);
        }

        private void OnRFIDScanned(byte[] bytes)
        {
            WOListItem[] items;
            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDAWO:OnRFIDScanned:" + this.GetString(bytes));
            switch (this.screenStyle)
            {
                case Common.PDAWOStyle.CMSEARCH:
                    if (Shared.TEST())
                    {
                        items = new WOListItem[7];
                        for (int i = 0; i < items.Length; i++)
                            items[i] = new WOListItem("WO ID " + i.ToString(), DateTime.Now, "CMType " + i.ToString());

                        SocketController.ActiveScrnQueue.Enqueue(Common.Screen.WOSEARCH);
                        SearchResult cmSearchResult = new SearchResult("CM", this.GetString(bytes), "Equipment Type", "Location", "Site ID", items);
                        Message testMessage = new Message(Message.HEADER.SEARCHRESULT, cmSearchResult.ToString());
                        ReceivedDataPackets.ParseMessage(testMessage.ToString());
                    }
                    else
                    {
                        // Send search for CMWO request
                        SearchRequest cmSearchrequest = new SearchRequest(Common.SessionID, "CM", string.Empty, string.Empty, this.GetString(bytes));
                        byte[] bytes_CMSearchRequest = SendDataPackets.SetDataPackets(Message.HEADER.SEARCHREQUEST, cmSearchrequest.ToString());

                        if (bytes_CMSearchRequest != null)
                        {
                            Common.SocketController.SendData(bytes_CMSearchRequest, Common.Screen.WOSEARCH);
                            Common.DisplayMsgScrn();
                        }
                    }

                    break;

                case Common.PDAWOStyle.PMSEARCH:
                    if (Shared.TEST())
                    {
                        items = new WOListItem[7];
                        for (int i = 0; i < items.Length; i++)
                            items[i] = new WOListItem("Task ID " + i.ToString(), DateTime.Now, "PMType " + i.ToString());

                        SocketController.ActiveScrnQueue.Enqueue(Common.Screen.WOSEARCH);
                        SearchResult pmSearchResult = new SearchResult("PM", this.GetString(bytes), "Equipment Type", "Location", "TLS", items);
                        Message testMessage2 = new Message(Message.HEADER.SEARCHRESULT, pmSearchResult.ToString());
                        ReceivedDataPackets.ParseMessage(testMessage2.ToString());
                    }
                    else
                    {
                        // Send search for PMWO request
                        SearchRequest _PMsearchrequest = new SearchRequest(Common.SessionID, "PM", string.Empty, string.Empty, this.GetString(bytes));
                        byte[] bytes_PMSearchRequest = SendDataPackets.SetDataPackets(Message.HEADER.SEARCHREQUEST, _PMsearchrequest.ToString());

                        if (bytes_PMSearchRequest != null)
                        {
                            Common.SocketController.SendData(bytes_PMSearchRequest, Common.Screen.WOSEARCH);
                            Common.DisplayMsgScrn();
                        }
                    }

                    break;
            }
        }

        private string GetString(byte[] input)
        {
            string output = string.Empty;
            for (int i = 0; i < input.Length; i++)
            {
                if (input[i] < 0x10)
                {
                    output += string.Format("{0:x}", input[i]);
                }
                else
                {
                    output += string.Format("{0:x}", input[i]);
                }
            }

            return output.ToUpper();
        }

        private void OnDataReceived(string msg)
        {
            try
            {
                Message message = new Message(msg);
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDAWO:OnDataReceived:" + message.Header);
                switch (message.Header)
                {
                    case Message.HEADER.SERVERACK:
                        {
                            ServerACK serverACK = new ServerACK();
                            serverACK = ServerACK.GetObj(message.Content);
                            switch (serverACK.MessageType)
                            {
                                case Message.HEADER.LOGOUTSUCCESS:
                                    break;

                                case Message.HEADER.CMWOSUBMIT:
                                case Message.HEADER.PMWOSUBMIT:
                                    if (Common.ActiveScrn == Common.Screen.CMWODETAILS || Common.ActiveScrn == Common.Screen.PMWODETAILS)
                                    {
                                        Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.WOMsg20);
                                        Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:PDAWO:OnDataReceived:ACKed message:" + serverACK.MessageType.ToString());

                                        if (Common.LastUISentCMWO != null)
                                            Common.LastUISentCMWO = null;

                                        if (Common.LastUISentPMWO != null)
                                            Common.LastUISentPMWO = null;
                                    }

                                    break;
                            }
                        }

                        break;

                    case Message.HEADER.SERVERNACK:
                        {
                            ServerNACK serverNACK = new ServerNACK();
                            serverNACK = ServerNACK.GetObj(message.Content);
                            switch (serverNACK.MessageType)
                            {
                                case Message.HEADER.LOGOUTSUCCESS:
                                    break;

                                case Message.HEADER.CMWOSUBMIT:
                                case Message.HEADER.PMWOSUBMIT:
                                    if (Common.ActiveScrn == Common.Screen.CMWODETAILS || Common.ActiveScrn == Common.Screen.PMWODETAILS)
                                    {
                                        Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.WOMsg21);
                                        Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:PDAWO:OnDataReceived:NACKed message:" + serverNACK.MessageType.ToString());

                                        FileInfo file = new FileInfo(Shared.NACKPath);
                                        if (Common.LastUISentCMWO != null)
                                        {
                                            Common.QueueCMWO(file, Common.LastUISentCMWO);
                                            Common.LastUISentCMWO = null;
                                        }

                                        if (Common.LastUISentPMWO != null)
                                        {
                                            Common.QueuePMWO(file, Common.LastUISentPMWO);
                                            Common.LastUISentPMWO = null;
                                        }
                                    }

                                    break;
                            }
                        }

                        break;

                    case Message.HEADER.SEARCHRESULT:
                        SearchResult searchResult = new SearchResult();
                        searchResult = SearchResult.GetObj(message.Content);
                        {
                            switch (searchResult.SearchType)
                            {
                                case "CM":
                                    if (searchResult.List.Length <= 0 || searchResult.List[0].WOID == string.Empty)
                                        Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.WOMsg11);
                                    else
                                    {
                                        this.LoadCMList(searchResult.List);
                                        if (cmResultDataSet != null && cmResultDataSet.Tables.Count > 0)
                                            this.UpdateDataGrid(cmResultDataSet.Tables[0],
                                                "WO ID|" + Common.IDColName + "|" + Common.IDColWidth.ToString(),
                                                string.Empty,
                                                "Fault Detected Date/Time|" + Common.DateTimeColName + "|" + Common.DateTimeColWidth.ToString());
                                        else
                                            this.UpdateDataGrid(Common.GetEmptyDataTable(),
                                                "WO ID|" + Common.IDColName + "|" + Common.IDColWidth.ToString(),
                                                string.Empty,
                                                "Fault Detected Date/Time|" + Common.DateTimeColName + "|" + Common.DateTimeColWidth.ToString());

                                        if (Common.MsgScrn != null) Common.MsgScrn.DialogResult = DialogResult.Ignore;
                                        WOListStyle();
                                    }

                                    break;

                                case "PM":
                                    if (searchResult.List.Length <= 0 || searchResult.List[0].WOID == string.Empty)
                                        Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.WOMsg11);
                                    else
                                    {
                                        this.LoadPMList(searchResult.List);
                                        if (pmResultDataSet != null && pmResultDataSet.Tables.Count > 0)
                                            this.UpdateDataGrid(pmResultDataSet.Tables[0],
                                                "Task ID|" + Common.IDColName + "|" + Common.IDColWidth.ToString(),
                                                "PM Type|" + Common.PMTypeColName + "|" + Common.PMTypeColWidth.ToString(),
                                                "Task WO Created Date/Time|" + Common.DateTimeColName + "|" + Common.DateTimeColWidth.ToString());
                                        else
                                            this.UpdateDataGrid(Common.GetEmptyDataTable(),
                                                "Task ID|" + Common.IDColName + "|" + Common.IDColWidth.ToString(),
                                                "PM Type|" + Common.PMTypeColName + "|" + Common.PMTypeColWidth.ToString(),
                                                "Task WO Created Date/Time|" + Common.DateTimeColName + "|" + Common.DateTimeColWidth.ToString());

                                        if (Common.MsgScrn != null) Common.MsgScrn.DialogResult = DialogResult.Ignore;
                                        TaskListStyle();
                                    }

                                    break;
                            }

                            if (searchResult.SiteID.ToUpper().Equals("TLS"))
                            {
                                this.labelEquipID.Text = "Equipment ID:";
                                this.textBoxEquipID.Text = searchResult.Location;
                                this.textBoxEquipType.Text = "N/A";
                            }
                            else
                            {
                                this.labelEquipID.Text = "Equipment ID:";
                                this.textBoxEquipID.Text = searchResult.EquipID;
                                this.textBoxEquipType.Text = searchResult.EquipType;
                            }
                        }

                        break;

                    case Message.HEADER.CMWOSAVED:
                        {
                            CMWORecord cmworecord = CMWORecord.GetObj(message.Content);
                            this.TaskScrnCM = new PDATaskCM(cmworecord);
                            this.SubscribeCMEvents();

                            if (Common.MsgScrn != null) Common.MsgScrn.DialogResult = DialogResult.Ignore;
                            Common.SetCurrentScrn(Common.Screen.CMWODETAILS);
                            this.TaskScrnCM.Show();
                            this.Hide();
                        }

                        break;

                    case Message.HEADER.CMWODETAILS:
                        {
                            CMWO cmwo = CMWO.GetObj(message.Content);
                            CMWORecord cmwoRecord = new CMWORecord(cmwo, cmwo.Status);
                            this.TaskScrnCM = new PDATaskCM(cmwoRecord);
                            this.SubscribeCMEvents();

                            if (Common.MsgScrn != null) Common.MsgScrn.DialogResult = DialogResult.Ignore;
                            Common.SetCurrentScrn(Common.Screen.CMWODETAILS);
                            this.TaskScrnCM.Show();
                            this.Hide();
                        }

                        break;

                    case Message.HEADER.PMWOSAVED:
                    case Message.HEADER.PMWODETAILS:
                        {
                            PMWO pmwo = PMWO.GetObj(message.Content);
                            this.TaskScrnPM = new PDATaskPM(pmwo);
                            this.SubscribePMEvents();

                            if (Common.MsgScrn != null) Common.MsgScrn.DialogResult = DialogResult.Ignore;
                            Common.SetCurrentScrn(Common.Screen.PMWODETAILS);
                            this.TaskScrnPM.Show();
                            this.Hide();
                        }

                        break;

                    case Message.HEADER.FILTERRESULT:
                        {
                            if (Common.MsgScrn != null) Common.MsgScrn.DialogResult = DialogResult.Ignore;
                            FilterResult filterResult = new FilterResult();
                            filterResult = FilterResult.GetObj(message.Content);

                            if (this.TaskScrnCM != null)
                            {
                                this.TaskScrnCM.UpdateDefectList(filterResult.Class, filterResult.ClasIDList);
                            }
                            else if (this.TaskScrnPM != null)
                            {
                                this.TaskScrnPM.UpdateDefectList(filterResult.Class, filterResult.ClasIDList);
                            }
                        }

                        break;
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDAWO:OnDataReceived:" + ex.Message);
            }
        }

        private void SubscribeCMEvents()
        {
            this.TaskScrnCM.OnCloseRequest += new EventHandler(this.DefaultStyle);
            this.TaskScrnCM.OnRefreshInboxListRequest += new EventHandler(this.RefreshInboxList);
            this.TaskScrnCM.OnRefreshResultListRequest += new EventHandler(this.RefreshResultList);
            this.TaskScrnCM.Closed += new EventHandler(this.TaskScrnCM_Closed);
        }

        private void TaskScrnCM_Closed(object sender, EventArgs e)
        {
            this.Show();
            Common.RemoveCurrentScrn();
            this.TaskScrnCM = null;
        }

        private void SubscribePMEvents()
        {
            this.TaskScrnPM.OnCloseRequest += new EventHandler(this.DefaultStyle);
            this.TaskScrnPM.OnRefreshInboxRequest += new EventHandler(this.RefreshInboxList);
            this.TaskScrnPM.Closed += new EventHandler(this.TaskScrnPM_Closed);
        }

        private void TaskScrnPM_Closed(object sender, EventArgs e)
        {
            this.Show();
            Common.RemoveCurrentScrn();
            this.TaskScrnPM = null;
        }

        private void RefreshInboxList(object sender, EventArgs e)
        {
            if (this.screenStyle == Common.PDAWOStyle.INBOXLIST)
            {
                FileInfo file = new FileInfo(Shared.InboxPath);
                Common.LoadInboxList(file);
                if (Common.InboxListDataset != null && Common.InboxListDataset.Tables.Count > 0)
                    this.UpdateDataGrid(Common.InboxListDataset.Tables[0],
                        "WO/Task ID|" + Common.IDColName + "|" + Common.IDColWidth.ToString(),
                        "WO Type|" + Common.TypeColName + "|" + Common.TypeColWidth.ToString(),
                        "Last Saved Date/Time|" + Common.DateTimeColName + "|" + Common.DateTimeColWidth.ToString());
                else
                    this.UpdateDataGrid(Common.GetEmptyDataTable(),
                        "WO/Task ID|" + Common.IDColName + "|" + Common.IDColWidth.ToString(),
                        "WO Type|" + Common.TypeColName + "|" + Common.TypeColWidth.ToString(),
                        "Last Saved Date/Time|" + Common.DateTimeColName + "|" + Common.DateTimeColWidth.ToString());
            }
        }

        private void RefreshResultList(object sender, EventArgs e)
        {
            if (this.screenStyle == Common.PDAWOStyle.CMWOLIST)
            {
                string woID = (string)sender;

                DataTable tempTable = this.cmResultDataSet.Tables[0].Clone();
                tempTable.TableName = this.cmTableName;

                foreach (DataRow r in cmResultDataSet.Tables[0].Rows)
                {
                    if (!r[Common.IDColName].ToString().ToUpper().StartsWith(woID.ToUpper()) && !woID.ToUpper().StartsWith(r[Common.IDColName].ToString()))
                    {
                        tempTable.ImportRow(r);
                    }
                }
                this.cmResultDataSet.Tables.Clear();
                this.cmResultDataSet.Tables.Add(tempTable);
                this.cmResultDataSet.AcceptChanges();

                if (this.cmResultDataSet != null && this.cmResultDataSet.Tables.Count > 0)
                    this.UpdateDataGrid(this.cmResultDataSet.Tables[0],
                        "WO ID|" + Common.IDColName + "|" + Common.IDColWidth.ToString(),
                        string.Empty,
                        "Fault Detected Date/Time|" + Common.DateTimeColName + "|" + Common.DateTimeColWidth.ToString());
                else
                    this.UpdateDataGrid(Common.GetEmptyDataTable(),
                        "WO ID|" + Common.IDColName + "|" + Common.IDColWidth.ToString(),
                        string.Empty,
                        "Fault Detected Date/Time|" + Common.DateTimeColName + "|" + Common.DateTimeColWidth.ToString());
            }
        }
        #endregion Events Actions

        #region Datatable
        private void LoadCMList(WOListItem[] list)
        {
            try
            {
                this.cmResultDataSet = new DataSet();
                this.cmResultDataSet.Tables.Add(this.cmTableName);
                this.cmResultDataSet.Tables[0].Columns.Add(Common.IDColName, typeof(string));
                this.cmResultDataSet.Tables[0].Columns.Add(Common.DateTimeColName, typeof(string));
                this.cmResultDataSet.Tables[0].Columns.Add(Common.DTColName, typeof(DateTime));

                foreach (WOListItem item in list)
                {
                    DataRow row = this.cmResultDataSet.Tables[0].NewRow();
                    row.BeginEdit();
                    row[Common.IDColName] = item.WOID;
                    row[Common.DateTimeColName] = Common.DTForm(item.WODateTime);
                    row[Common.DTColName] = item.WODateTime;
                    row.EndEdit();
                    this.cmResultDataSet.Tables[0].Rows.Add(row);
                }

                this.cmResultDataSet.AcceptChanges();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDAWO:LoadCMList(WOListItem[]):" + ex.Message);
                this.cmResultDataSet = null;
            }
        }

        private void LoadPMList(WOListItem[] list)
        {
            try
            {
                this.pmResultDataSet = new DataSet();
                this.pmResultDataSet.Tables.Add(this.pmTableName);
                this.pmResultDataSet.Tables[0].Columns.Add(Common.IDColName, typeof(string));
                this.pmResultDataSet.Tables[0].Columns.Add(Common.PMTypeColName, typeof(string));
                this.pmResultDataSet.Tables[0].Columns.Add(Common.DateTimeColName, typeof(string));
                this.pmResultDataSet.Tables[0].Columns.Add(Common.DTColName, typeof(DateTime));

                foreach (WOListItem item in list)
                {
                    DataRow row = this.pmResultDataSet.Tables[0].NewRow();
                    row.BeginEdit();
                    row[Common.IDColName] = item.WOID;
                    row[Common.PMTypeColName] = item.PMWOType;
                    row[Common.DateTimeColName] = Common.DTForm(item.WODateTime);
                    row[Common.DTColName] = item.WODateTime;
                    row.EndEdit();
                    this.pmResultDataSet.Tables[0].Rows.Add(row);
                }

                this.pmResultDataSet.AcceptChanges();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDAWO:LoadPMList(WOListItem[]):" + ex.Message);
                this.pmResultDataSet = null;
            }
        }

        private void UpdateDataGrid(DataTable table, string firstColName, string secondColName, string thirdColName)
        {
            try
            {
                this.dataGridList.TableStyles.Clear();
                this.tableStyle.GridColumnStyles.Clear();
                this.tableStyle.MappingName = table.TableName;

                if (firstColName != string.Empty)
                {
                    DataGridTextBoxColumn columnStyle1 = new DataGridTextBoxColumn();
                    columnStyle1.HeaderText = firstColName.Split('|')[0];
                    columnStyle1.MappingName = firstColName.Split('|')[1];
                    columnStyle1.NullText = string.Empty;
                    columnStyle1.Width = Common.Scaler(Convert.ToInt32(firstColName.Split('|')[2]));
                    this.tableStyle.GridColumnStyles.Add(columnStyle1);
                }

                if (secondColName != string.Empty)
                {
                    DataGridTextBoxColumn columnStyle2 = new DataGridTextBoxColumn();
                    columnStyle2.HeaderText = secondColName.Split('|')[0];
                    columnStyle2.MappingName = secondColName.Split('|')[1];
                    columnStyle2.NullText = string.Empty;
                    columnStyle2.Width = Common.Scaler(Convert.ToInt32(secondColName.Split('|')[2]));
                    this.tableStyle.GridColumnStyles.Add(columnStyle2);
                }

                if (thirdColName != string.Empty)
                {
                    DataGridTextBoxColumn columnStyle3 = new DataGridTextBoxColumn();
                    columnStyle3.HeaderText = thirdColName.Split('|')[0];
                    columnStyle3.MappingName = thirdColName.Split('|')[1];
                    columnStyle3.NullText = string.Empty;
                    columnStyle3.Width = Common.Scaler(Convert.ToInt32(thirdColName.Split('|')[2]));
                    this.tableStyle.GridColumnStyles.Add(columnStyle3);
                }

                ////DataGridTextBoxColumn columnStyle3 = new DataGridTextBoxColumn();
                ////columnStyle4.HeaderText = "Drizzling";
                ////columnStyle4.MappingName = "Drizzling";
                ////columnStyle4.NullText = string.Empty;
                ////columnStyle4.Width = Common.Scaler(50);
                ////this.tableStyle.GridColumnStyles.Add(columnStyle4);

                this.dataGridList.TableStyles.Add(this.tableStyle);
                this.dataGridList.DataSource = table;
                this.dataGridList.Refresh();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDAWO:UpdateDataGrid: " + ex.Message);
            }
        }
        #endregion Datatable

        #region Control actions
        private void ComboBoxWOType_SelectedIndexChanged(object sender, EventArgs e)
        {
            try
            {
                Common.ResetTimeoutStamp();
                switch (this.comboBoxWOType.SelectedIndex)
                {
                    case INDEXCM:
                        this.CMSearchStyle();
                        this.textBoxEquipID.Focus();
                        break;
                    case INDEXPM:
                        this.PMSearchStyle();
                        this.textBoxEquipID.Focus();
                        break;
                    case INDEXINBOX:
                        FileInfo file = new FileInfo(Shared.InboxPath);
                        Common.LoadInboxList(file);
                        if (Common.InboxListDataset != null && Common.InboxListDataset.Tables.Count > 0)
                            this.UpdateDataGrid(Common.InboxListDataset.Tables[0],
                                "WO/Task ID|" + Common.IDColName + "|" + Common.IDColWidth.ToString(),
                                "WO Type|" + Common.TypeColName + "|" + Common.TypeColWidth.ToString(),
                                "Last Saved Date/Time|" + Common.DateTimeColName + "|" + Common.DateTimeColWidth.ToString());
                        else
                        {
                            Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.WOMsg12);
                            this.UpdateDataGrid(Common.GetEmptyDataTable(),
                                "WO/Task ID|" + Common.IDColName + "|" + Common.IDColWidth.ToString(),
                                "WO Type|" + Common.TypeColName + "|" + Common.TypeColWidth.ToString(),
                                "Last Saved Date/Time|" + Common.DateTimeColName + "|" + Common.DateTimeColWidth.ToString());
                        }

                        this.InBoxListStyle();
                        break;
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDAWO:ComboBoxWOType_SelectedIndexChanged:" + ex.Message);
            }
        }

        private void ButtonSearch_Click(object sender, EventArgs e)
        {
            try
            {
                WOListItem[] items;
                Common.ResetTimeoutStamp();
                string selectedID = string.Empty;
                switch (this.screenStyle)
                {
                    case Common.PDAWOStyle.CMSEARCH:
                        if (Shared.TEST())
                        {
                            items = new WOListItem[7];
                            for (int i = 0; i < items.Length; i++)
                            {
                                items[i] = new WOListItem("WO ID " + i.ToString(), DateTime.Now, "CMType " + i.ToString());
                            }

                            SocketController.ActiveScrnQueue.Enqueue(Common.Screen.WOSEARCH);
                            SearchResult cmSearchResult = new SearchResult("CM", "Equipment ID", "Equipment Type", "Location", "TLS", items);
                            Message testMessage1 = new Message(Message.HEADER.SEARCHRESULT, cmSearchResult.ToString());
                            ReceivedDataPackets.ParseMessage(testMessage1.ToString());
                        }
                        else
                        {
                            // Send search for CMWO request
                            if (this.textBoxWOID.Text.Equals(string.Empty) && this.textBoxEquipID.Text.Equals(string.Empty))
                            {
                                Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.WOMsg04);
                            }
                            else
                            {
                                SearchRequest cmSearchRequest = new SearchRequest(Common.SessionID, "CM", this.textBoxWOID.Text, this.textBoxEquipID.Text, string.Empty);
                                byte[] bytes_CMSearchRequest = SendDataPackets.SetDataPackets(Message.HEADER.SEARCHREQUEST, cmSearchRequest.ToString());

                                if (bytes_CMSearchRequest != null)
                                {
                                    Common.SocketController.SendData(bytes_CMSearchRequest, Common.Screen.WOSEARCH);
                                    Common.DisplayMsgScrn();
                                }
                            }
                        }

                        break;

                    case Common.PDAWOStyle.PMWOLIST:
                        if (Shared.TEST())
                        {
                            PMWO pmwo = new PMWO();
                            pmwo.WONumber = this.pmResultDataSet.Tables[0].Rows[this.dataGridList.CurrentRowIndex][Common.IDColName].ToString();
                            pmwo.SiteID = "TLS";

                            SocketController.ActiveScrnQueue.Enqueue(Common.Screen.WOSEARCH);
                            Message testMessage3 = new Message(Message.HEADER.PMWODETAILS, pmwo.ToString());
                            ReceivedDataPackets.ParseMessage(testMessage3.ToString());
                        }
                        else
                        {
                            // Send request for PMWO details
                            selectedID = this.pmResultDataSet.Tables[0].Rows[this.dataGridList.CurrentRowIndex][Common.IDColName].ToString();
                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:PDAWO:ButtonSearch_Click:Selected {0} in PMWO list.", selectedID));

                            WORequest pmwoRequest = new WORequest(Common.SessionID, "PM", selectedID);
                            byte[] bytes_PMWORequest = SendDataPackets.SetDataPackets(Message.HEADER.WOREQUEST, pmwoRequest.ToString());

                            if (bytes_PMWORequest != null)
                            {
                                Common.SocketController.SendData(bytes_PMWORequest, Common.Screen.WOSEARCH);
                                Common.DisplayMsgScrn();
                            }
                        }

                        break;

                    case Common.PDAWOStyle.CMWOLIST:
                        if (Shared.TEST())
                        {
                            CMWO cmwo = new CMWO();
                            cmwo.WONumber = this.cmResultDataSet.Tables[0].Rows[this.dataGridList.CurrentRowIndex][Common.IDColName].ToString();
                            cmwo.Status = Common.CMWOStatus.INPRG;
                            ////cmwo.ArrDateTime = DateTime.Now;
                            ////cmwo.SeArrDateTime = DateTime.Now.AddDays(1);
                            ////cmwo.JobCompDateTime = DateTime.Now.AddDays(2);
                            ////cmwo.FinalJobCompDateTime = DateTime.Now.AddDays(3);
                            cmwo.SiteID = "EMAS";

                            SocketController.ActiveScrnQueue.Enqueue(Common.Screen.WOSEARCH);
                            Message testMessage4 = new Message(Message.HEADER.CMWODETAILS, cmwo.ToString());
                            ReceivedDataPackets.ParseMessage(testMessage4.ToString());
                        }
                        else
                        {
                            // Send request for CMWO details
                            selectedID = cmResultDataSet.Tables[0].Rows[this.dataGridList.CurrentRowIndex][Common.IDColName].ToString();
                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:PDAWO:ButtonSearch_Click:Selected {0} in CMWO list.", selectedID));

                            WORequest cmwoRequest = new WORequest(Common.SessionID, "CM", selectedID);
                            byte[] bytes_CMWORequest = SendDataPackets.SetDataPackets(Message.HEADER.WOREQUEST, cmwoRequest.ToString());

                            if (bytes_CMWORequest != null)
                            {
                                Common.SocketController.SendData(bytes_CMWORequest, Common.Screen.WOSEARCH);
                                Common.DisplayMsgScrn();
                            }
                        }

                        break;

                    case Common.PDAWOStyle.INBOXLIST:
                        // show selected saved WOs.
                        selectedID = Common.InboxListDataset.Tables[0].DefaultView.ToTable().Rows[this.dataGridList.CurrentRowIndex][Common.IDColName].ToString();
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:PDAWO:ButtonSearch_Click:Selected {0} in Inbox list.", selectedID));

                        FileInfo file = new FileInfo(Shared.InboxPath);
                        string woJsonString = Common.LoadInboxWO(file, selectedID);
                        if (woJsonString != string.Empty)
                        {
                            SocketController.ActiveScrnQueue.Enqueue(Common.Screen.WOSEARCH);
                            ReceivedDataPackets.ParseMessage(woJsonString);
                        }

                        break;
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDAWO:ButtonSearch_Click:" + ex.Message);
            }
        }

        private void ButtonBack_Click(object sender, EventArgs e)
        {
            try
            {
                Common.ResetTimeoutStamp();
                switch (this.screenStyle)
                {
                    case Common.PDAWOStyle.CMSEARCH:
                    case Common.PDAWOStyle.PMSEARCH:
                        LogoutRequest logoutRequest = new LogoutRequest(Common.SessionID);
                        byte[] bytes = SendDataPackets.SetDataPackets(Message.HEADER.LOGOUTREQUEST, logoutRequest.ToString());
                        if (!Shared.TEST())
                        {
                            Common.SocketController.SendData(bytes, Common.Screen.WOSEARCH);
                        }
                        else
                        {
                            SocketController.ActiveScrnQueue.Enqueue(Common.Screen.WOSEARCH);
                        }

                        this.LogoutRequest.Invoke("LOGOUT", EventArgs.Empty);
                        this.Close();
                        break;

                    case Common.PDAWOStyle.PMWOLIST:
                        this.ClearFields();
                        this.PMSearchStyle();
                        break;

                    case Common.PDAWOStyle.CMWOLIST:
                        this.ClearFields();
                        this.CMSearchStyle();
                        break;

                    case Common.PDAWOStyle.INBOXLIST:
                        this.ClearFields();
                        this.DefaultStyle();
                        break;
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDAWO:ButtonBack_Click:" + ex.Message);
            }
        }

        private void ButtonDelAll_Click(object sender, EventArgs e)
        {
            try
            {
                Common.ResetTimeoutStamp();
                if (this.dataGridList.VisibleRowCount <= 0)
                {
                    Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.WOMsg14);
                    return;
                }

                switch (Common.DisplayMsgScrn(Common.MsgScrnStyle.CONFIRM, Shared.WOMsg15))
                {
                    case DialogResult.Yes:
                        // Delete all records
                        FileInfo file = new FileInfo(Shared.InboxPath);
                        Common.ClearWOs(file);
                        Common.LoadInboxList(file);
                        if (Common.InboxListDataset != null && Common.InboxListDataset.Tables.Count > 0)
                            this.UpdateDataGrid(Common.InboxListDataset.Tables[0],
                                "WO/Task ID|" + Common.IDColName + "|" + Common.IDColWidth.ToString(),
                                "WO Type|" + Common.TypeColName + "|" + Common.TypeColWidth.ToString(),
                                "Last Saved Date/Time|" + Common.DateTimeColName + "|" + Common.DateTimeColWidth.ToString());
                        else
                            this.UpdateDataGrid(Common.GetEmptyDataTable(),
                                "WO/Task ID|" + Common.IDColName + "|" + Common.IDColWidth.ToString(),
                                "WO Type|" + Common.TypeColName + "|" + Common.TypeColWidth.ToString(),
                                "Last Saved Date/Time|" + Common.DateTimeColName + "|" + Common.DateTimeColWidth.ToString());
                        break;
                    case DialogResult.No:
                        // No action
                        break;
                    case DialogResult.None:
                        Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDAWO:ButtonDelAll_Click:DialogResult:None(Updated previous view).");
                        break;
                    case DialogResult.Abort:
                        Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDAWO:ButtonDelAll_Click:DialogResult:Abort(Exception occurred).");
                        break;
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDAWO:ButtonDelAll_Click:" + ex.Message);
            }
        }

        private void ButtonDelete_Click(object sender, EventArgs e)
        {
            try
            {
                Common.ResetTimeoutStamp();
                if (this.dataGridList.VisibleRowCount <= 0)
                {
                    Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.WOMsg14);
                    return;
                }

                string selectedID = Common.InboxListDataset.Tables[0].DefaultView.ToTable().Rows[this.dataGridList.CurrentRowIndex][Common.IDColName].ToString();
                switch (Common.DisplayMsgScrn(Common.MsgScrnStyle.CONFIRM, string.Format(Shared.WOMsg16, selectedID)))
                {
                    case DialogResult.Yes:
                        // Delete selected records
                        FileInfo file = new FileInfo(Shared.InboxPath);
                        if (Common.ExistenceCheck(file, selectedID))
                        {
                            Common.RemoveWO(file, selectedID);
                            Common.LoadInboxList(file);
                            if (Common.InboxListDataset != null && Common.InboxListDataset.Tables.Count > 0)
                                this.UpdateDataGrid(Common.InboxListDataset.Tables[0],
                                    "WO/Task ID|" + Common.IDColName + "|" + Common.IDColWidth.ToString(),
                                    "WO Type|" + Common.TypeColName + "|" + Common.TypeColWidth.ToString(),
                                    "Last Saved Date/Time|" + Common.DateTimeColName + "|" + Common.DateTimeColWidth.ToString());
                            else
                                this.UpdateDataGrid(Common.GetEmptyDataTable(),
                                    "WO/Task ID|" + Common.IDColName + "|" + Common.IDColWidth.ToString(),
                                    "WO Type|" + Common.TypeColName + "|" + Common.TypeColWidth.ToString(),
                                    "Last Saved Date/Time|" + Common.DateTimeColName + "|" + Common.DateTimeColWidth.ToString());
                        }
                        else
                        {
                            Shared.PDALogger(Shared.LOGLEVEL.ERROR, string.Format("PDA:PDAWO:ButtonDelete_Click:WO {0} doesn't exist in {1}.", selectedID, file.Name));
                        }
                        break;
                    case DialogResult.No:
                        // No action
                        break;
                    case DialogResult.None:
                        Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDAWO:ButtonDelete_Click:DialogResult:None(Updated previous view).");
                        break;
                    case DialogResult.Abort:
                        Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDAWO:ButtonDelete_Click:DialogResult:Abort(Exception occurred).");
                        break;
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PDAWO:ButtonDelete_Click:" + ex.Message);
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
            //byte[] b = this.TrimBytes(bytes);
            byte[] b = bytes;
            if (b != null)
            {
                if (b.Length > 1)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDAWO:MenuItemScan_Click:Tag detected.");
                    this.OnRFIDScanned(b);
                }
                else
                {
                    Common.DisplayMsgScrn(Common.MsgScrnStyle.ACK, Shared.WOMsg05);
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:PDAWO:MenuItemScan_Click:Not tag detected.");
                }
            }
        }

        private byte[] TrimBytes(byte[] input)
        {
            try
            {
                // Ignore the first byte, which is indicating the length the message.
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
        #endregion Control actions
    }
}