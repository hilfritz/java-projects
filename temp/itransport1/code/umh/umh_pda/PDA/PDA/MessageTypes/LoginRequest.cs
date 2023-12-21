// <copyright file="LoginRequest.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Text;
    
    /// <summary>
    /// Message Type: 103
    /// </summary>
    public class LoginRequest
    {
        private string V1;  // User ID
        private string V2;  // Password

        public LoginRequest()
        {
            V1 = string.Empty;
            V2 = string.Empty;
        }

        public LoginRequest(string newUserID, string newPassword)
        {
            V1 = newUserID;
            V2 = newPassword;
        }

        public string UserID { get { return V1; } set { V1 = value; } }
        public string Password { get { return V2; } set { V2 = value; } }

        public static LoginRequest GetObj(string JsonString)
        {
            return (LoginRequest)Common.DeserializeObject<LoginRequest>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }
    }
}