// <copyright file="CMWO.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Data;
    using System.Text;
    using System.Xml;

    /// <summary>
    /// Message Type: 220
    /// </summary>
    public class CMWO
    {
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

        public CMWO()
        {
            V1 = string.Empty;
            V2 = string.Empty;
            V3 = string.Empty;
            V4 = string.Empty;
            V5 = string.Empty;
            V6 = string.Empty;
            V7 = string.Empty;
            V8 = string.Empty;
            V9 = string.Empty;
            V10 = -1;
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

        public CMWO(DataRow row)
        {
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

        public static CMWO GetObj(string JsonString)
        {
            return (CMWO)Common.DeserializeObject<CMWO>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }

        public void InsertCMWONode(ref XmlNode WONode, ref XmlDocument doc)
        {
            // V1 is added as ID Inside Node Attribute
            XmlNode V2Node = doc.CreateElement("V2");
            V2Node.AppendChild(doc.CreateTextNode(V2));
            WONode.AppendChild(V2Node);

            XmlNode V3Node = doc.CreateElement("V3");
            V3Node.AppendChild(doc.CreateTextNode(V3));
            WONode.AppendChild(V3Node);

            XmlNode V4Node = doc.CreateElement("V4");
            V4Node.AppendChild(doc.CreateTextNode(V4));
            WONode.AppendChild(V4Node);

            XmlNode V5Node = doc.CreateElement("V5");
            V5Node.AppendChild(doc.CreateTextNode(V5));
            WONode.AppendChild(V5Node);

            XmlNode V6Node = doc.CreateElement("V6");
            V6Node.AppendChild(doc.CreateTextNode(V6));
            WONode.AppendChild(V6Node);

            XmlNode V7Node = doc.CreateElement("V7");
            V7Node.AppendChild(doc.CreateTextNode(V7));
            WONode.AppendChild(V7Node);

            XmlNode V8Node = doc.CreateElement("V8");
            V8Node.AppendChild(doc.CreateTextNode(V8));
            WONode.AppendChild(V8Node);

            XmlNode V9Node = doc.CreateElement("V9");
            V9Node.AppendChild(doc.CreateTextNode(V9));
            WONode.AppendChild(V9Node);

            XmlNode V10Node = doc.CreateElement("V10");
            V10Node.AppendChild(doc.CreateTextNode(V10.ToString()));
            WONode.AppendChild(V10Node);

            XmlNode V11Node = doc.CreateElement("V11");
            V11Node.AppendChild(doc.CreateTextNode(V11));
            WONode.AppendChild(V11Node);

            XmlNode V12Node = doc.CreateElement("V12");
            V12Node.AppendChild(doc.CreateTextNode(V12));
            WONode.AppendChild(V12Node);

            XmlNode V13Node = doc.CreateElement("V13");
            V13Node.AppendChild(doc.CreateTextNode(V13));
            WONode.AppendChild(V13Node);

            XmlNode V14Node = doc.CreateElement("V14");
            V14Node.AppendChild(doc.CreateTextNode(V14));
            WONode.AppendChild(V14Node);

            XmlNode V15Node = doc.CreateElement("V15");
            V15Node.AppendChild(doc.CreateTextNode(V15));
            WONode.AppendChild(V15Node);

            XmlNode V16Node = doc.CreateElement("V16");
            V16Node.AppendChild(doc.CreateTextNode(V16));
            WONode.AppendChild(V16Node);

            XmlNode V17Node = doc.CreateElement("V17");
            V17Node.AppendChild(doc.CreateTextNode(V17));
            WONode.AppendChild(V17Node);

            XmlNode V18Node = doc.CreateElement("V18");
            V18Node.AppendChild(doc.CreateTextNode(V18));
            WONode.AppendChild(V18Node);

            XmlNode V19Node = doc.CreateElement("V19");
            V19Node.AppendChild(doc.CreateTextNode(V19));
            WONode.AppendChild(V19Node);

            XmlNode V20Node = doc.CreateElement("V20");
            V20Node.AppendChild(doc.CreateTextNode(V20));
            WONode.AppendChild(V20Node);

            XmlNode V21Node = doc.CreateElement("V21");
            V21Node.AppendChild(doc.CreateTextNode(V21));
            WONode.AppendChild(V21Node);

            XmlNode V22Node = doc.CreateElement("V22");
            V22Node.AppendChild(doc.CreateTextNode(V22));
            WONode.AppendChild(V22Node);

            XmlNode V23Node = doc.CreateElement("V23");
            V23Node.AppendChild(doc.CreateTextNode(V23));
            WONode.AppendChild(V23Node);

            XmlNode V24Node = doc.CreateElement("V24");
            V24Node.AppendChild(doc.CreateTextNode(V24));
            WONode.AppendChild(V24Node);

            XmlNode V25Node = doc.CreateElement("V25");
            V25Node.AppendChild(doc.CreateTextNode(V25));
            WONode.AppendChild(V25Node);

            XmlNode V26Node = doc.CreateElement("V26");
            V26Node.AppendChild(doc.CreateTextNode(V26));
            WONode.AppendChild(V26Node);

            XmlNode V27Node = doc.CreateElement("V27");
            V27Node.AppendChild(doc.CreateTextNode(V27));
            WONode.AppendChild(V27Node);
        }
    }
}
