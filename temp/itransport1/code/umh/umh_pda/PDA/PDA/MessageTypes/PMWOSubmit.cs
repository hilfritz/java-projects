// <copyright file="PMWOSubmit.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Data;
    using System.Text;
    using System.Xml;
    using Share;

    /// <summary>
    /// Message Type: 131
    /// </summary>
    public class PMWOSubmit
    {
        private string V0;  // Session ID
        private string V1;  // WO Number
        private string V2;  // Task Number
        private string V3;  // Equipment ID
        private string V4;  // Equipment RFID
        private string V5;  // Equipment Type
        private string V6;  // Location
        private string V7;  // Site ID
        private string V8;  // Actual Service Date/Time
        private string V9;  // Acutal Completion Date/Time
        private string V10; // Defect Found Check
        private string V11; // Defect Found remarks
        private string V12; // Reported failure class
        private string V13; // Contractor Name

        public PMWOSubmit()
        {
            V0 = string.Empty;
            V1 = string.Empty;
            V2 = string.Empty;
            V3 = string.Empty;
            V4 = string.Empty;
            V5 = string.Empty;
            V6 = string.Empty;
            V7 = string.Empty;
            V8 = string.Empty;
            V9 = string.Empty;
            V10 = "false";
            V11 = string.Empty;
            V12 = string.Empty;
            V13 = string.Empty;
        }

        public PMWOSubmit(DataRow row)
        {
            V0 = Common.SessionID;
            V1 = row[Common.IDColName].ToString();
            V2 = row["V2"].ToString();
            V3 = row["V3"].ToString();
            V4 = row["V4"].ToString();
            V5 = row["V5"].ToString();
            V6 = row["V6"].ToString();
            V7 = row["V7"].ToString();
            V8 = row["V8"].ToString();
            V9 = row["V9"].ToString();
            V10 = row["V10"].ToString();
            V11 = row["V11"].ToString();
            V12 = row["V12"].ToString();
            V13 = row["V13"].ToString();
        }

        public PMWOSubmit(string newSessionID, PMWO wo)
        {
            V0 = newSessionID;

            this.WONumber = wo.WONumber;
            this.TaskNubmer = wo.TaskNubmer;
            this.EquipID = wo.EquipID;
            this.EquipRFID = wo.EquipRFID;
            this.EquipType = wo.EquipType;
            this.Location = wo.Location;
            this.SiteID = wo.SiteID;
            this.AcSerDateTime = wo.AcSerDateTime;
            this.AcCompDateTime = wo.AcCompDateTime;
            this.DefectFound = wo.DefectFound;
            this.DefectRemarks = wo.DefectRemarks;
            this.ReFailureClass = wo.ReFailureClass;
            this.ContractorName = wo.ContractorName;
        }

        public string SessionID { get { return V0; } set { V0 = value; } }
        public string WONumber { get { return V1; } set { V1 = value; } }
        public string TaskNubmer { get { return V2; } set { V2 = value; } }
        public string EquipID { get { return V3; } set { V3 = value; } }
        public string EquipRFID { get { return V4; } set { V4 = value; } }
        public string EquipType { get { return V5; } set { V5 = value; } }
        public string Location { get { return V6; } set { V6 = value; } }
        public string SiteID { get { return V7; } set { V7 = value; } }
        public DateTime AcSerDateTime { get { return Common.DTForm(V8); } set { V8 = Common.DTForm(value); } }
        public DateTime AcCompDateTime { get { return Common.DTForm(V9); } set { V9 = Common.DTForm(value); } }
        public bool DefectFound { get { return Convert.ToBoolean(V10); } set { V10 = value.ToString().ToLower(); } }
        public string DefectRemarks { get { return V11; } set { V11 = value; } }
        public string ReFailureClass { get { return V12; } set { V12 = value; } }
        public string ContractorName { get { return V13; } set { V13 = value; } }

        public static PMWOSubmit GetObj(string JsonString)
        {
            return (PMWOSubmit)Common.DeserializeObject<PMWOSubmit>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }

        public PMWO GetPMWO()
        {
            PMWO wo = new PMWO();

            wo.WONumber = this.WONumber;
            wo.TaskNubmer = this.TaskNubmer;
            wo.EquipID = this.EquipID;
            wo.EquipRFID = this.EquipRFID;
            wo.EquipType = this.EquipType;
            wo.Location = this.Location;
            wo.SiteID = this.SiteID;
            wo.AcSerDateTime = this.AcSerDateTime;
            wo.AcCompDateTime = this.AcCompDateTime;
            wo.DefectFound = this.DefectFound;
            wo.DefectRemarks = this.DefectRemarks;
            wo.ReFailureClass = this.ReFailureClass;
            wo.ContractorName = this.ContractorName;

            return wo;
        }

        public void CreatePMWO(ref XmlDocument doc)
        {
            try
            {
                PMWO wo = this.GetPMWO();
                XmlNode wosNode;

                try
                {
                    wosNode = doc.SelectSingleNode("WOs");
                }
                catch (XmlException)
                {
                    wosNode = doc.CreateElement("WOs");
                    doc.AppendChild(wosNode);
                }
                XmlNode woNode = doc.CreateElement("WO");
                XmlAttribute woID = doc.CreateAttribute("ID");
                woID.Value = this.WONumber;
                woNode.Attributes.Append(woID);
                XmlAttribute woType = doc.CreateAttribute("Type");
                woType.Value = "PM";
                woNode.Attributes.Append(woType);
                wosNode.AppendChild(woNode);

                wo.InsertPMWONodes(ref woNode, ref doc);

                XmlNode CSNode = doc.CreateElement("CS");
                CSNode.AppendChild(doc.CreateTextNode(this.CheckSum()));
                woNode.AppendChild(CSNode);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PMWOSaved:createWO:" + ex.Message);
            }
        }

        public string CheckSum()
        {
            Message message = new Message(Message.HEADER.PMWOSUBMIT, this.GetPMWO().ToString());
            return message.CalculateCRC();
        }
    }
}
