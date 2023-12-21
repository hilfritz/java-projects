// <copyright file="PMWO.cs" company="Steria Asia">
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
    /// Message Type: 221
    /// </summary>
    public class PMWO
    {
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

        public PMWO()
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
            V10 = "false";
            V11 = string.Empty;
            V12 = string.Empty;
            V13 = string.Empty;
        }

        public PMWO(DataRow row)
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
            V10 = row["V10"].ToString();
            V11 = row["V11"].ToString();
            V12 = row["V12"].ToString();
            V13 = row["V13"].ToString();
        }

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

        public static PMWO GetObj(string JsonString)
        {
            return (PMWO)Common.DeserializeObject<PMWO>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }

        public void InsertPMWONodes(ref XmlNode WONode, ref XmlDocument doc)
        {
            // V1 is added as the ID in the Node Attribute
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
            V10Node.AppendChild(doc.CreateTextNode(V10));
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
        }
    }
}
