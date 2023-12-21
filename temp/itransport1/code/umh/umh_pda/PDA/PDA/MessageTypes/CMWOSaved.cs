// <copyright file="CMWOSaved.cs" company="Steria Asia">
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
    /// Message Type: 30
    /// </summary>
    public class CMWOSaved : CMWORecord
    {
        private string Type;    // WO Type
        private string DT;      // Saved DateTime

        public CMWOSaved()
            : base()
        {
            Type = "CM";
            DT = string.Empty;
        }

        public CMWOSaved(DataRow row)
            : base(row)
        {
            Type = row[Common.TypeColName].ToString();
            DT = row[Common.DateTimeColName].ToString();
        }

        public CMWOSaved(CMWORecord wo)
        {
            Type = "CM";
            DT = Common.DTForm(Common.Now());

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
            this.OriginalStatus = wo.OriginalStatus;
        }

        public string WOType { get { return Type; } set { Type = value; } }
        public DateTime SavedDateTime { get { return Common.DTForm(DT); } set { DT = Common.DTForm(value); } }

        public static new CMWOSaved GetObj(string JsonString)
        {
            return (CMWOSaved)Common.DeserializeObject<CMWOSaved>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }

        public CMWORecord GetCMWORecord()
        {
            CMWORecord wo = new CMWORecord();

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
            wo.OriginalStatus = this.OriginalStatus;

            return wo;
        }

        public void CreateCMWORecord(ref XmlDocument doc)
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

                XmlNode woNode = doc.CreateElement("WO");
                XmlAttribute woAttribute = doc.CreateAttribute("ID");
                woAttribute.Value = this.WONumber;
                woNode.Attributes.Append(woAttribute);
                wosNode.AppendChild(woNode);

                XmlNode TypeNode = doc.CreateElement("Type");
                TypeNode.AppendChild(doc.CreateTextNode(Type));
                woNode.AppendChild(TypeNode);

                this.InsertCMWORecordNode(ref woNode, ref doc);

                XmlNode DTNode = doc.CreateElement("DT");
                DTNode.AppendChild(doc.CreateTextNode(DT));
                woNode.AppendChild(DTNode);

                XmlNode CSNode = doc.CreateElement("CS");
                CSNode.AppendChild(doc.CreateTextNode(this.CheckSum()));
                woNode.AppendChild(CSNode);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:CMWOSaved:createWO:" + ex.Message);
            }
        }

        public string CheckSum()
        {
            CMWORecord cmwo = this.GetCMWORecord();
            Message message = new Message(Message.HEADER.CMWOSAVED, cmwo.ToString());
            return message.CalculateCRC();
        }
    }
}
