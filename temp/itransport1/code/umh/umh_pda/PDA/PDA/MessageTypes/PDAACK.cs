// <copyright file="PDAACK.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Text;

    /// <summary>
    /// Message Type: 190
    /// </summary>
    public class PDAACK
    {
        private string V0;  // Session ID
        private int V1;     // Message type
        private string V2;  // Remarks

        public PDAACK()
        {
            V0 = string.Empty;
            V1 = 0;
            V2 = string.Empty;
        }

        public PDAACK(string newSessionID, Message.HEADER newMessageType, string newRemarks)
        {
            V0 = newSessionID;
            V1 = Convert.ToInt32(newMessageType);
            V2 = newRemarks;
        }

        public string SessionID { get { return V0; } set { V0 = value; } }
        public Message.HEADER MessageType { get { return (Message.HEADER)V1; } set { V1 = Convert.ToInt32(value); } }
        public string Remarks { get { return V2; } set { V2 = value; } }

        public static PDAACK GetObj(string JsonString)
        {
            return (PDAACK)Common.DeserializeObject<PDAACK>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }
    }
}
