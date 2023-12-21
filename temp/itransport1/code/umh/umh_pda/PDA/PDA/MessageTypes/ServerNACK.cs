// <copyright file="ServerNACK.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Text;

    /// <summary>
    /// Message Type: 291
    /// </summary>
    public class ServerNACK
    {
        private int V1;     // Message type
        private string V2;  // Remarks

        public ServerNACK()
        {
            V1 = 0;
            V2 = string.Empty;
        }

        public ServerNACK(Message.HEADER newMessageType, string newRemaks)
        {
            V1 = Convert.ToInt32(newMessageType);
            V2 = newRemaks;
        }

        public Message.HEADER MessageType { get { return (Message.HEADER)V1; } set { V1 = Convert.ToInt32(value); } }
        public string Remarks { get { return V2; } set { V2 = value; } }

        public static ServerNACK GetObj(string JsonString)
        {
            return (ServerNACK)Common.DeserializeObject<ServerNACK>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }
    }
}
