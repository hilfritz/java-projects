// <copyright file="ServerACK.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Text;
    
    /// <summary>
    /// Message Type: 290
    /// </summary>
    public class ServerACK
    {
        private int V1;     // Message type
        private string V2;  // Remarks

        public ServerACK()
        {
            V1 = 0;
            V2 = string.Empty;
        }

        public ServerACK(Message.HEADER newMessageType, string newRemarks)
        {
            V1 = Convert.ToInt32(newMessageType);
            V2 = newRemarks;
        }

        public Message.HEADER MessageType { get { return (Message.HEADER)V1; } set { V1 = Convert.ToInt32(value); } }
        public string Remarks { get { return V2; } set { V2 = value; } }

        public static ServerACK GetObj(string JsonString)
        {
            return (ServerACK)Common.DeserializeObject<ServerACK>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }
    }
}
