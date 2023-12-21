// <copyright file="Message.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA
{
    using System;
    using System.Collections.Generic;
    using System.Text;
    using Share;

    /// <summary>
    /// Define the message structure and generate the message for transmission.
    /// </summary>
    public class Message
    {
        private HEADER header;
        private string content;
        private string checksum;
        private char delimiter = (char)0x1f;

        public Message()
        {
            this.header = HEADER.UNKNOWN;
            this.content = string.Empty;
            this.checksum = string.Empty;
        }

        public Message(HEADER header, string content)
        {
            this.header = header;
            this.content = content;
            this.checksum = string.Empty;
        }

        public Message(string message)
        {
            this.checksum = message.Split(this.delimiter)[0];
            this.header = (HEADER)Convert.ToInt32(message.Split(this.delimiter)[1]);
            this.content = message.Split(this.delimiter)[2];
        }

        /// <summary>
        /// Define the message HEADER for different message type
        /// </summary>
        public enum HEADER : int
        {
            /// <summary>
            /// Unknown message, used as the default value
            /// </summary>
            UNKNOWN = 0,

            /// <summary>
            /// Internal message tramsission
            /// </summary>
            INTERNALMSG = 10,

            /// <summary>
            /// Read/Write CM WO into UserInbox.xml
            /// </summary>
            CMWOSAVED = 30,

            /// <summary>
            /// Read/Write PM WO into UserInbox.xml
            /// </summary>
            PMWOSAVED = 31,

            /// <summary>
            /// Acknowledgement from PDA
            /// </summary>
            PDAACK = 190,

            /// <summary>
            /// Acknowledgement from back-end
            /// </summary>
            SERVERACK = 290,

            /// <summary>
            /// NACK from PDA
            /// </summary>
            PDANACK = 191,

            /// <summary>
            /// NACK from back-end
            /// </summary>
            SERVERNACK = 291,

            /// <summary>
            /// Log out request
            /// </summary>
            LOGOUTREQUEST = 100,

            /// <summary>
            /// Successful log out
            /// </summary>
            LOGOUTSUCCESS = 200,

            /// <summary>
            /// Log in request
            /// </summary>
            LOGINREQUEST = 103,

            /// <summary>
            /// Successful log in
            /// </summary>
            LOGINSUCCESS = 203,

            /// <summary>
            /// Failed log in
            /// </summary>
            LOGINFAIL = 204,

            /// <summary>
            /// Failed log in 1
            /// </summary>
            LOGINFAIL1 = 205,

            /// <summary>
            /// Failed log in 2
            /// </summary>
            LOGINFIAL2 = 206,

            /// <summary>
            /// Session time out message from back-end
            /// </summary>
            SESSIONTIMEOUT = 207,

            /// <summary>
            /// Requst to search for work orders
            /// </summary>
            SEARCHREQUEST = 110,

            /// <summary>
            /// Result list of work orders returned from back-end
            /// </summary>
            SEARCHRESULT = 210,

            /// <summary>
            /// Request to get the work order details
            /// </summary>
            WOREQUEST = 120,

            /// <summary>
            /// CM work order details returned from back-end
            /// </summary>
            CMWODETAILS = 220,

            /// <summary>
            /// PM work order details returned from back-end
            /// </summary>
            PMWODETAILS = 221,

            /// <summary>
            /// Request the defect codes (failure class, problem code, cause code and remedy code)
            /// according to the parents (site, failure class, problem code and cause code)
            /// </summary>
            FILTERREQUEST = 125,

            /// <summary>
            /// List of defect codes returned from backend
            /// </summary>
            FILTERRESULT = 225,

            /// <summary>
            /// Submission of CM work order
            /// </summary>
            CMWOSUBMIT = 130,

            /// <summary>
            /// Submission of PM work order
            /// </summary>
            PMWOSUBMIT = 131
        }

        public HEADER Header { get { return this.header; } }
        public string Content { get { return this.content; } }
        public string CheckSum { get { return this.checksum; } }

        public string Join(string value1, string value2)
        {
            return value1 + this.delimiter + value2;
        }

        public string CalculateCRC()
        {
            try
            {
                string cs = string.Empty;
                string message = this.Join(Convert.ToInt32(this.header).ToString(), content);
                byte[] msgBytes = Encoding.ASCII.GetBytes(message);

                // CRC algorithm
                Crc32 crc32 = new Crc32();
                foreach (byte b in crc32.ComputeHash(msgBytes))
                {
                    cs += b.ToString("X2").ToUpper();
                }

                return cs;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Message:CalculateCRC:" + ex.Message);
                return string.Empty;
            }
        }

        public override string ToString()
        {
            this.checksum = this.CalculateCRC();
            return this.Join(this.checksum, Join(Convert.ToInt32(header).ToString(), content));
        }

        public byte[] GetBytes()
        {
            try
            {
                if (Shared.FullEncryption)
                    return Encoding.ASCII.GetBytes(DES.Encrypt(this.ToString()));
                else
                    return Encoding.ASCII.GetBytes(this.ToString());
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Message:GetBytes:" + ex.Message);
                return null;
            }
        }
    }
}