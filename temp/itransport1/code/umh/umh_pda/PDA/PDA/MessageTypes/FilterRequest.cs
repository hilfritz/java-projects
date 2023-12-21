// <copyright file="FilterRequest.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Text;

    /// <summary>
    /// Message Type: 125
    /// </summary>
    public class FilterRequest
    {
        private string V0;  // Session ID
        private int V1;     // Requested Class (1:Failure Class, 2:Problem Code, 3:Cause Code, 4:Remedy Code)
        private string V2;  // Site ID
        private string V3;  // Failure Class
        private string V4;  // Problem Code
        private string V5;  // Cause Code

        public FilterRequest()
        {
            V0 = string.Empty;
            V1 = 0;
            V2 = string.Empty;
            V3 = string.Empty;
            V4 = string.Empty;
            V5 = string.Empty;
        }

        public FilterRequest(string newSessionID, int newClass, string newSiteID, string newFailureClass, string newProblemCode, string newCauseCode)
        {
            V0 = newSessionID;
            V1 = newClass;
            V2 = newSiteID;
            V3 = newFailureClass;
            V4 = newProblemCode;
            V5 = newCauseCode;
        }

        public string SessionID { get { return V0; } set { V0 = value; } }
        public Common.DefectCodes Class { get { return (Common.DefectCodes)V1; } set { V1 = Convert.ToInt32(value); } }
        public string SiteID { get { return V2; } set { V2 = value; } }
        public string FailureClass { get { return V3; } set { V3 = value; } }
        public string ProblemCode { get { return V4; } set { V4 = value; } }
        public string CauseCode { get { return V5; } set { V5 = value; } }

        public static FilterRequest GetObj(string JsonString)
        {
            return (FilterRequest)Common.DeserializeObject<FilterRequest>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }
    }
}
