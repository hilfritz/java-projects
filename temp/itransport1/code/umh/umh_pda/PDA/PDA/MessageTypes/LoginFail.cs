// <copyright file="LoginFail.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Text;

    /// <summary>
    /// Message Type: 204
    /// </summary>
    public class LoginFail
    {
        private string V1;

        public LoginFail()
        {
            V1 = string.Empty;
        }

        public LoginFail(string newMessage)
        {
            V1 = newMessage;
        }

        public string Message { get { return V1; } set { V1 = value; } }

        public static LoginFail GetObj(string JsonString)
        {
            return (LoginFail)Common.DeserializeObject<LoginFail>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }
    }
}
