// <copyright file="LoginSuccess.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Text;
    using Share;

    /// <summary>
    /// Message Type: 203
    /// </summary>
    public class LoginSuccess
    {
        private string V1;  // Session ID
        private string V2;  // Current Date/Time
        private int V3;     // Logging level
        private int V4;     // Session Duration
        private int V5;     // Sending loop frequency

        public LoginSuccess()
        {
            V1 = string.Empty;
            V2 = string.Empty;
            V3 = 0;
            V4 = 0;
            V5 = 0;
        }

        public LoginSuccess(string newSessionID, DateTime newCurDT, Shared.LOGLEVEL newLogLevel, int newSessionDuration, int newSendFQ)
        {
            V1 = newSessionID;
            V2 = Common.DTForm(newCurDT);
            V3 = Convert.ToInt32(newLogLevel);
            V4 = newSessionDuration;
            V5 = newSendFQ;
        }

        public string SessionID { get { return V1; } set { V1 = value; } }
        public DateTime CurrentDT { get { return Common.DTForm(V2); } set { V2 = Common.DTForm(value); } }
        public Shared.LOGLEVEL LogLevel { get { return (Shared.LOGLEVEL)V3; } set { V3 = Convert.ToInt32(value); } }
        public int SessionDuration { get { return V4; } set { V4 = value; } }
        public int SendFQ { get { return V5; } set { V5 = value; } }

        public static LoginSuccess GetObj(string JsonString)
        {
            return (LoginSuccess)Common.DeserializeObject<LoginSuccess>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }
    }
}
