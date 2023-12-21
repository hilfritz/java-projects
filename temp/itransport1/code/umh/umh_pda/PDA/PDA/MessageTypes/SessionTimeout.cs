// <copyright file="SessionTimeout.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Text;

    /// <summary>
    /// Message Type: 207
    /// </summary>
    public class SessionTimeout
    {
        private string V1;

        public SessionTimeout()
        {
            V1 = string.Empty;
        }

        public SessionTimeout(string newMessage)
        {
            V1 = newMessage;
        }

        public string Message { get { return V1; } set { V1 = value; } }

        public static SessionTimeout GetObj(string JsonString)
        {
            return (SessionTimeout)Common.DeserializeObject<SessionTimeout>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }
    }
}
