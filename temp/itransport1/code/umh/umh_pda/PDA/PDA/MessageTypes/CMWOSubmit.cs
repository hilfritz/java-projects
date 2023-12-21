// <copyright file="CMWOSubmit.cs" company="Steria Asia">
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
    /// Message Type: 130
    /// If the Derive the class from Class CMWO, the Json string will not be able to display the variables in CMWO.
    /// </summary>
    public class CMWOSubmit
    {
        private string V0;  // Session ID
        private string V1;  // WO Number
        private string V2;  // Equipment ID
        private string V3;  // Equipment RFID
        private string V4;  // Equipment Type
        private string V5;  // Location
        private string V6;  // Site ID
        private string V7;  // Reported Failure Class
        private string V8;  // Reported Problem Code
        private string V9;  // WO Priority (Description)
        private int V10;    // Status
        private string V11; // Arrival Date/Time
        private string V12; // 2nd Arrival Date/Time
        private string V13; // Actual Failure Class
        private string V14; // Actual Problem Code
        private string V15; // Actual Cause Code
        private string V16; // Actual Remedy Code
        private string V17; // Weather Conditions: Sunny,Raining,Drizzling,Cloudy,HeavyRain,ThunderLighting
        private string V18; // Remarks
        private string V19; // Job Completion Date/Time
        private string V20; // SIM card number 1
        private string V21; // Final Job Completion Date/Time for 2nd Contractor
        private string V22; // SIM card number 2
        private string V23; // Contractor Name
        private string V24; // ITSC verification staff name
        private string V25; // ITSC verification Date/Time
        private string V26; // SIM card number 3
        private string V27; // SIM card number 4

        public CMWOSubmit()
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
            V10 = 0;
            V11 = string.Empty;
            V12 = string.Empty;
            V13 = string.Empty;
            V14 = string.Empty;
            V15 = string.Empty;
            V16 = string.Empty;
            V17 = string.Empty;
            V18 = string.Empty;
            V19 = string.Empty;
            V20 = string.Empty;
            V21 = string.Empty;
            V22 = string.Empty;
            V23 = string.Empty;
            V24 = string.Empty;
            V25 = string.Empty;
            V26 = string.Empty;
            V27 = string.Empty;
        }

        public CMWOSubmit(DataRow row)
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
            V10 = Convert.ToInt32(row["V10"].ToString());
            V11 = row["V11"].ToString();
            V12 = row["V12"].ToString();
            V13 = row["V13"].ToString();
            V14 = row["V14"].ToString();
            V15 = row["V15"].ToString();
            V16 = row["V16"].ToString();
            V17 = row["V17"].ToString();
            V18 = row["V18"].ToString();
            V19 = row["V19"].ToString();
            V20 = row["V20"].ToString();
            V21 = row["V21"].ToString();
            V22 = row["V22"].ToString();
            V23 = row["V23"].ToString();
            V24 = row["V24"].ToString();
            V25 = row["V25"].ToString();
            V26 = row["V26"].ToString();
            V27 = row["V27"].ToString();
        }

        public CMWOSubmit(string newSessionID, CMWO wo)
        {
            V0 = newSessionID;

            this.WONumber = wo.WONumber;
            this.EquipID = wo.EquipID;
            this.EquipRFID = wo.EquipRFID;
            this.EquipType = wo.EquipType;
            this.Location = wo.Location;
            this.SiteID = wo.SiteID;
            this.ReFailureClass = wo.ReFailureClass;
            this.ReProblemCode = wo.ReProblemCode;
            this.WOPriority = wo.WOPriority;
            this.Status = wo.Status;
            this.ArrDateTime = wo.ArrDateTime;
            this.SeArrDateTime = wo.SeArrDateTime;
            this.AcFailureClass = wo.AcFailureClass;
            this.AcProblemCode = wo.AcProblemCode;
            this.AcCauseCode = wo.AcCauseCode;
            this.AcRemedyCode = wo.AcRemedyCode;
            this.WeatherCondition = wo.WeatherCondition;
            this.Remarks = wo.Remarks;
            this.JobCompDateTime = wo.JobCompDateTime;
            this.SIMCardNo1 = wo.SIMCardNo1;
            this.FinalJobCompDateTime = wo.FinalJobCompDateTime;
            this.SIMCardNo2 = wo.SIMCardNo2;
            this.ContractorName = wo.ContractorName;
            this.ITSCVeriStaffName = wo.ITSCVeriStaffName;
            this.ITSCVeriDateTime = wo.ITSCVeriDateTime;
            this.SIMCardNo3 = wo.SIMCardNo3;
            this.SIMCardNo4 = wo.SIMCardNo4;
        }

        public string SessionID { get { return V0; } set { V0 = value; } }
        public string WONumber { get { return V1; } set { V1 = value; } }
        public string EquipID { get { return V2; } set { V2 = value; } }
        public string EquipRFID { get { return V3; } set { V3 = value; } }
        public string EquipType { get { return V4; } set { V4 = value; } }
        public string Location { get { return V5; } set { V5 = value; } }
        public string SiteID { get { return V6; } set { V6 = value; } }
        public string ReFailureClass { get { return V7; } set { V7 = value; } }
        public string ReProblemCode { get { return V8; } set { V8 = value; } }
        public string WOPriority { get { return V9; } set { V9 = value; } }
        public Common.CMWOStatus Status { get { return (Common.CMWOStatus)V10; } set { V10 = Convert.ToInt32(value); } }
        public DateTime ArrDateTime { get { return Common.DTForm(V11); } set { V11 = Common.DTForm(value); } }
        public DateTime SeArrDateTime { get { return Common.DTForm(V12); } set { V12 = Common.DTForm(value); } }
        public string AcFailureClass { get { return V13; } set { V13 = value; } }
        public string AcProblemCode { get { return V14; } set { V14 = value; } }
        public string AcCauseCode { get { return V15; } set { V15 = value; } }
        public string AcRemedyCode { get { return V16; } set { V16 = value; } }
        public string WeatherCondition { get { return V17; } set { V17 = value; } }
        public string Remarks { get { return V18; } set { V18 = value; } }
        public DateTime JobCompDateTime { get { return Common.DTForm(V19); } set { V19 = Common.DTForm(value); } }
        public string SIMCardNo1 { get { return V20; } set { V20 = value; } }
        public DateTime FinalJobCompDateTime { get { return Common.DTForm(V21); } set { V21 = Common.DTForm(value); } }
        public string SIMCardNo2 { get { return V22; } set { V22 = value; } }
        public string ContractorName { get { return V23; } set { V23 = value; } }
        public string ITSCVeriStaffName { get { return V24; } set { V24 = value; } }
        public DateTime ITSCVeriDateTime { get { return Common.DTForm(V25); } set { V25 = Common.DTForm(value); } }
        public string SIMCardNo3 { get { return V26; } set { V26 = value; } }
        public string SIMCardNo4 { get { return V27; } set { V27 = value; } }

        public static CMWOSubmit GetObj(string JsonString)
        {
            return (CMWOSubmit)Common.DeserializeObject<CMWOSubmit>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }

        public CMWO GetCMWO()
        {
            CMWO wo = new CMWO();

            wo.WONumber = this.WONumber;
            wo.EquipID = this.EquipID;
            wo.EquipRFID = this.EquipRFID;
            wo.EquipType = this.EquipType;
            wo.Location = this.Location;
            wo.SiteID = this.SiteID;
            wo.ReFailureClass = this.ReFailureClass;
            wo.ReProblemCode = this.ReProblemCode;
            wo.WOPriority = this.WOPriority;
            wo.Status = this.Status;
            wo.ArrDateTime = this.ArrDateTime;
            wo.SeArrDateTime = this.SeArrDateTime;
            wo.AcFailureClass = this.AcFailureClass;
            wo.AcProblemCode = this.AcProblemCode;
            wo.AcCauseCode = this.AcCauseCode;
            wo.AcRemedyCode = this.AcRemedyCode;
            wo.WeatherCondition = this.WeatherCondition;
            wo.Remarks = this.Remarks;
            wo.JobCompDateTime = this.JobCompDateTime;
            wo.SIMCardNo1 = this.SIMCardNo1;
            wo.FinalJobCompDateTime = this.FinalJobCompDateTime;
            wo.SIMCardNo2 = this.SIMCardNo2;
            wo.ContractorName = this.ContractorName;
            wo.ITSCVeriStaffName = this.ITSCVeriStaffName;
            wo.ITSCVeriDateTime = this.ITSCVeriDateTime;
            wo.SIMCardNo3 = this.SIMCardNo3;
            wo.SIMCardNo4 = this.SIMCardNo4;

            return wo;
        }

        public void CreateCMWO(ref XmlDocument doc)
        {
            try
            {
                CMWO wo = this.GetCMWO();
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
                woType.Value = "CM";
                woNode.Attributes.Append(woType);
                wosNode.AppendChild(woNode);

                wo.InsertCMWONode(ref woNode, ref doc);

                XmlNode CSNode = doc.CreateElement("CS");
                CSNode.AppendChild(doc.CreateTextNode(this.CheckSum()));
                woNode.AppendChild(CSNode);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:CMWOSubmit:createWO:" + ex.Message);
            }
        }

        public string CheckSum()
        {
            CMWO cmwo = this.GetCMWO();
            Message message = new Message(Message.HEADER.CMWOSUBMIT, cmwo.ToString());
            return message.CalculateCRC();
        }
    }
}
