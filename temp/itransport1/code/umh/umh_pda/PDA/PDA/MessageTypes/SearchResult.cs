// <copyright file="SearchResult.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA.MessageTypes
{
    using System;
    using System.Collections.Generic;
    using System.Text;

    /// <summary>
    /// Message Type: 210
    /// </summary>
    public class SearchResult
    {
        private string V1;          // Search Type
        private string V2;          // Equipment ID
        private string V3;          // Equipment Type
        private string V4;          // Location
        private string V5;          // Site ID
        private WOListItem[] LS;    // WO List

        public SearchResult()
        {
            V1 = string.Empty;
            V2 = string.Empty;
            V3 = string.Empty;
            V4 = string.Empty;
            V5 = string.Empty;
            LS = new WOListItem[100];
        }

        public SearchResult(string newSearchType, string newEquipID, string newEquipType, string newLocation, string newSiteID, WOListItem[] newList)
        {
            V1 = newSearchType;
            V2 = newEquipID;
            V3 = newEquipType;
            V4 = newLocation;
            V5 = newSiteID;

            if (newList == null)
            {
                LS = new WOListItem[1];
                LS[0] = new WOListItem(string.Empty, Common.DTForm(string.Empty), string.Empty);
            }
            else
            {
                LS = new WOListItem[newList.Length];
                newList.CopyTo(LS, 0);
            }
        }

        public string SearchType { get { return V1; } set { V1 = value; } }
        public string EquipID { get { return V2; } set { V2 = value; } }
        public string EquipType { get { return V3; } set { V3 = value; } }
        public string Location { get { return V4; } set { V4 = value; } }
        public string SiteID { get { return V5; } set { V5 = value; } }
        public WOListItem[] List { get { return LS; } }

        public static SearchResult GetObj(string JsonString)
        {
            return (SearchResult)Common.DeserializeObject<SearchResult>(JsonString);
        }

        public override string ToString()
        {
            return Common.SerializeObject(this);
        }
    }
}
