// <copyright file="PMWOSaved.cs" company="Steria Asia">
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
    /// Message Type: 31
    /// </summary>
    public class PMWOSaved : PMWO
    {
        private string Type;    // WO Type
        private string DT;      // Saved DateTime

        public PMWOSaved()
            : base()
        {
            Type = "PM";
            DT = string.Empty;
        }

        public PMWOSaved(DataRow row)
            : base(row)
        {
            Type = row[Common.TypeColName].ToString();
            DT = row[Common.DateTimeColName].ToString();
        }

        public PMWOSaved(PMWO wo)
        {
            Type = "PM";
            DT = Common.DTForm(Common.Now());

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

        public string WOType { get { return Type; } set { DT = value; } }
        public DateTime SavedDateTime { get { return Common.DTForm(DT); } set { DT = Common.DTForm(value); } }

        new public static PMWOSaved GetObj(string JsonString)
        {
            return (PMWOSaved)Common.DeserializeObject<PMWOSaved>(JsonString);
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
                XmlNode WONode = doc.CreateElement("WO");
                XmlAttribute woAttribute = doc.CreateAttribute("ID");
                woAttribute.Value = this.WONumber;
                WONode.Attributes.Append(woAttribute);
                wosNode.AppendChild(WONode);

                XmlNode V0Node = doc.CreateElement("Type");
                V0Node.AppendChild(doc.CreateTextNode(Type));
                WONode.AppendChild(V0Node);

                this.InsertPMWONodes(ref WONode, ref doc);

                XmlNode V20Node = doc.CreateElement("DT");
                V20Node.AppendChild(doc.CreateTextNode(DT));
                WONode.AppendChild(V20Node);

                XmlNode CSNode = doc.CreateElement("CS");
                CSNode.AppendChild(doc.CreateTextNode(this.CheckSum()));
                WONode.AppendChild(CSNode);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:PMWOSaved:createWO:" + ex.Message);
            }
        }

        public string CheckSum()
        {
            Message message = new Message(Message.HEADER.PMWOSAVED, this.GetPMWO().ToString());
            return message.CalculateCRC();
        }
    }
}
