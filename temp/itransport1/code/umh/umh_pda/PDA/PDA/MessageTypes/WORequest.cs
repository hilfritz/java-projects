// <copyright file="WORequest.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Text;

    /// <summary>
    /// Message Type: 120
    /// </summary>
    public class WORequest
    {
        private string V0;  // Session ID
        private string V1;  // WO Type ("CM", "PM")
        private string V2;  // WOID/TaskID

        public WORequest()
        {
            V0 = string.Empty;
            V1 = string.Empty;
            V2 = string.Empty;
        }

        public WORequest(string newSessionID, string newWOType, string newWOID)
        {
            V0 = newSessionID;
            V1 = newWOType;
            V2 = newWOID;
        }

        public string SessionID { get { return V0; } set { V0 = value; } }
        public string WOType { get { return V1; } set { V1 = value; } }
        public string WOID { get { return V2; } set { V2 = value; } }

        public static WORequest GetObj(string JsonString)
        {
            return (WORequest)Common.DeserializeObject<WORequest>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }
    }
}
