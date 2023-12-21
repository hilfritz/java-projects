// <copyright file="FilterResult.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Text;

    /// <summary>
    /// Message Type: 225
    /// </summary>
    public class FilterResult
    {
        private int V1;         // Returned Class (1:Problem Code, 2:Cause Code, 3:Remedy Code)
        private string[] V2;    // Class/Code List

        public FilterResult()
        {
            V1 = -1;

            // The list length will not affect the finial result shown, as the Json Library will cater for this.
            V2 = new string[100];
        }

        public FilterResult(Common.DefectCodes newDefectCode, string[] newList)
        {
            V1 = Convert.ToInt32(newDefectCode);
            if (newList == null)
            {
                V2 = new string[1];
                V2[0] = string.Empty;
            }
            else
            {
                V2 = new string[newList.Length];
                newList.CopyTo(V2, 0);
            }
        }

        public Common.DefectCodes Class { get { return (Common.DefectCodes)V1; } set { V1 = Convert.ToInt32(value); } }
        public string[] ClasIDList { get { return V2; } }

        public static FilterResult GetObj(string JsonString)
        {
            return (FilterResult)Common.DeserializeObject<FilterResult>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }
    }
}
