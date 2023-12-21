// <copyright file="SearchRequest.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Text;

    /// <summary>
    /// Message Type: 110
    /// </summary>
    public class SearchRequest
    {
        private string V0;  // Session ID
        private string V1;  // Search Type ("CM", "PM")
        private string V2;  // WO ID
        private string V3;  // Equipment ID
        private string V4;  // RFID

        public SearchRequest()
        {
            V0 = string.Empty;
            V1 = string.Empty;
            V2 = string.Empty;
            V3 = string.Empty;
            V4 = string.Empty;
        }

        public SearchRequest(string newSessionID, string newSearchType, string newWOID, string newEquipID, string newRFID)
        {
            V0 = newSessionID;
            V1 = newSearchType;
            V2 = newWOID;
            V3 = newEquipID;
            V4 = newRFID;
        }

        public string SessionID { get { return V0; } set { V0 = value; } }
        public string SearchType { get { return V1; } set { V1 = value; } }
        public string WOID { get { return V2; } set { V2 = value; } }
        public string EquipID { get { return V3; } set { V3 = value; } }
        public string RFID { get { return V4; } set { V4 = value; } }

        public static SearchRequest GetObj(string JsonString)
        {
            return (SearchRequest)Common.DeserializeObject<SearchRequest>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }
    }
}
