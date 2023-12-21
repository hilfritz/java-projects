// <copyright file="WOListItem.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Text;

    /// <summary>
    /// object representing an item of work order search result list
    /// </summary>
    public class WOListItem
    {
        private string V1;  // WOID/TaskID
        private string V2;  // Fault detected DateTime/Created DateTime
        private string V3;  // PMWO Type

        public WOListItem()
        {
            V1 = string.Empty;
            V2 = string.Empty;
            V3 = string.Empty;
        }

        public WOListItem(string newWOID, DateTime newDateTime, string newPMType)
        {
            V1 = newWOID;
            V2 = Common.DTForm(newDateTime);
            V3 = newPMType;
        }

        public string WOID { get { return V1; } set { V1 = value; } }
        public DateTime WODateTime { get { return Common.DTForm(V2); } set { V2 = Common.DTForm(value); } }
        public string PMWOType { get { return V3; } set { V3 = value; } }

        public static WOListItem GetObj(string JsonString)
        {
            return (WOListItem)Common.DeserializeObject<WOListItem>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }
    }
}
