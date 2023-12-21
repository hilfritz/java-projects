// <copyright file="SendDataPackets.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA
{
    using System;
    using System.Collections.Generic;
    using System.Text;
    using PDA.MessageTypes;
    using Share;

    /// <summary>
    /// Form the data in the form of byte array to send
    /// </summary>
    public class SendDataPackets
    {
        /// <summary>
        /// Form the byte array from message header and message content
        /// </summary>
        /// <param name="msgHeader">message header</param>
        /// <param name="msg">message content</param>
        /// <returns>byte array</returns>
        public static byte[] SetDataPackets(Message.HEADER msgHeader, string msg)
        {
            Message message = new Message(msgHeader, msg);
            return message.GetBytes();
        }

        /// <summary>
        /// Form the byte array directly from Json string
        /// </summary>
        /// <param name="msg">Json string</param>
        /// <returns>byte array</returns>
        public static byte[] SetDataPackets(string msg)
        {
            try
            {
                return Encoding.ASCII.GetBytes(msg);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:SendDataPackets:SetDataPackets(string):" + ex.Message);
                return null;
            }
        }
    }
}
