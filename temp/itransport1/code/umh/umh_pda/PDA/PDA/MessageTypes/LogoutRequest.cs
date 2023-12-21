// <copyright file="LogoutRequest.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Text;

    /// <summary>
    /// Message Type: 100
    /// </summary>
    public class LogoutRequest
    {
        private string V0;  // Session ID

        public LogoutRequest()
        {
            V0 = string.Empty;
        }

        public LogoutRequest(string newSeesionID)
        {
            V0 = newSeesionID;
        }

        public string SessionID { get { return V0; } set { V0 = value; } }

        public static LogoutRequest GetObj(string JsonString)
        {
            return (LogoutRequest)Common.DeserializeObject<LogoutRequest>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }
    }
}
