// <copyright file="InternalMsg.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Text;

    /// <summary>
    /// Message Type: 10
    /// </summary>
    public class InternalMsg
    {
        private string V1;  // Message

        public InternalMsg()
        {
            V1 = string.Empty;
        }

        public InternalMsg(string newMessage)
        {
            V1 = newMessage;
        }

        public string Message { get { return V1; } set { V1 = value; } }

        public static InternalMsg GetObj(string JsonString)
        {
            return (InternalMsg)Common.DeserializeObject<InternalMsg>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }
    }
}
