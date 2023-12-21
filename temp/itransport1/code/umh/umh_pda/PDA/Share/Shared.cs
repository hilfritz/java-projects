// <copyright file="Shared.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace Share
{
    using System;
    using System.Collections.Generic;
    using System.IO;
    using System.Net;
    using System.Runtime.InteropServices;
    using System.Text;
    using Share;
    using WAN;

    public static class Shared
    {        
        #region P/Invoke
        [DllImport("\\windows\\iphlpapi.dll", SetLastError = true)]
        private static extern IntPtr IcmpCreateFile();
        [DllImport("\\windows\\iphlpapi.dll", SetLastError = true)]
        private static extern bool IcmpCloseHandle(IntPtr handle);
        [DllImport("\\windows\\iphlpapi.dll", SetLastError = true)]
        private static extern int IcmpSendEcho(IntPtr icmpHandle, int destinationAddress, string requestData, short requestSize, ref IP_OPTION_INFORMATION requestOptions, ref ICMP_ECHO_REPLY replyBuffer, int replySize, int timeout);
        [StructLayout(LayoutKind.Sequential)]
        public struct IP_OPTION_INFORMATION
        {
            public byte TTL;
            public byte TOS;
            public byte Flags;
            public byte OptionsSize;
            public IntPtr OptionsData;
        }

        [StructLayout(LayoutKind.Sequential, CharSet = CharSet.Auto)]
        private struct ICMP_ECHO_REPLY
        {
            public int Address;
            public int Status;
            public int RoundTripTime;
            public short DataSize;
            public short Reserved;
            public IntPtr DataPtr;
            [MarshalAs(UnmanagedType.ByValTStr, SizeConst = 250)]
            public string Data;
            public IP_OPTION_INFORMATION Options;
        }
        #endregion

        public static readonly log4net.ILog Log = log4net.LogManager.GetLogger(typeof(Shared));
        public static LOGLEVEL LEVEL = LOGLEVEL.DEBUG;

        public static int PortNumber = 8001; // 443
        public static string IPAddress = "116.12.251.142";      // Public IP Address
        ////public static string IPAddress = "169.254.2.2";         // Java Wire connection
        ////public static string IPAddress = "10.180.8.113";        // .Net Wire connection
        public static int PingTimeout = 1;

        /// <summary>
        /// True to use Full Encryption for the data transmission with back-end.<para/>
        /// False to encrypt only the UserID and Password when the user tries to log in.
        /// </summary>
        public static bool FullEncryption = false;

        /// <summary>
        /// True to display the filter result in ListView on a separate screen.<para/>
        /// False to display the result in the dropdown list.
        /// </summary>
        public static bool ListedInMsgScrn = true;

        /// <summary>
        /// True to display the Null Value if empty list is received for filter result.<para/>
        /// False to disable the feature and nothing is display in the list.
        /// </summary>
        public static bool ShowNullValue = false;

        private static Conn myConn;
        private static Tapi myTapi;
        private static Common myCommon;
        private static bool radioEnabled;

        public enum LOGLEVEL : int
        {
            DEBUG = 0,
            INFO = 1,
            ERROR = 2
        }

        #region Message
        // PDA Messages
        public static string ScrnMsg = "Checking with backend.\nPlease wait.\t";
        public static string TimeoutMsg = "No network coverage.\nPlease try again later.";
        public static string LoginMsg01 = "Please enter User ID.";
        public static string LoginMsg02 = "Please enter Password.";
        public static string LogoutMsg01 = "You have logged out successfully.";
        public static string LogoutMsg02 = "Session has timed out and system has logged out.";

        // Common Messages for WOs
        public static string WOMsg01 = "Please scan equipment RFID\nto search for work orders.";
        public static string WOMsg02 = "Equipment RFID doesn't match.\nPlease contact technical support.";
        public static string WOMsg03 = "Click Search button or scan equipment RFID to search for work orders.";
        public static string WOMsg04 = "Please fill in work order ID or Equipment ID or scan equipment RFID to search for work orders.";
        public static string WOMsg05 = "Scanning is unsuccessful, please try again.";

        public static string WOMsg11 = "No matching work orders.";
        public static string WOMsg12 = "No work order in the User Inbox.";
        public static string WOMsg13 = "Work order {0} has corrupted.\nPlease contact technical support.";
        public static string WOMsg14 = "The User Inbox is empty.";
        public static string WOMsg15 = "Are you sure want to delete all the saved work orders?\nThis action cannot be reverted.";
        public static string WOMsg16 = "Are you sure want to delete work order {0}?\nThis action cannot be reverted.";
        public static string WOMsg17 = "Save changes to the word order?";
        public static string WOMsg18 = "Word order {0} has been saved successfully.";
        public static string WOMsg19 = "Attempting to submit the work order.\nPlease wait.\t";
        public static string WOMsg20 = "Work order has been sent out successfully.";
        public static string WOMsg21 = "No network coverage.\nThe WO will be automatically sent as soon as network coverage is available.";

        // Messages for CM WOs
        public static string CMMsg01 = "Please scan RFID tag to fill in the Arrival Date/Time.";
        public static string CMMsg02 = "Please scan RFID tag to fill in the 2nd Arrival Date/Time.";
        public static string CMMsg03 = "Please scan RFID tag to fill in the Actual Job Completion Date/Time.";
        public static string CMMsg04 = "Please scan RFID tag to fill in the Final Job Completion Date/Time.";
        public static string CMMsg05 = "Please select a valid field before scanning.";

        public static string CMMsg11 = "Updating {0} list.\nPlease Wait.\t";
        public static string CMMsg12 = "Request has timed out.\nPlease try again.";
        public static string CMMsg21 = "Please select the Failure Class";
        public static string CMMsg22 = "Please select the Problem Code.";
        public static string CMMsg23 = "Please select the Cause Code.";
        public static string CMMsg24 = "Please select the Remedy Code.";
        public static string CMMsg25 = "Please tick one Weather Condition checkbox.";
        public static string CMMsg31 = "Please fill in Contractor Name.";
        public static string CMMsg32 = "Please fill in ITSC Staff Name.";
        public static string CMMsg33 = "Please fill in ITSC Verification Date/Time.";

        // Messages for PM WOs
        public static string PMMsg01 = "Please scan RFID tag to fill in the Actual Service Completion Date/Time.";
        public static string PMMsg02 = "Please fill in the Contractor Name.";
        public static string PMMsg03 = "Please select a valid field before scanning.";

        public static string PMMsg11 = "Please select the Failure Class.";

        #endregion Message

        #region File Config
        public static string FileConfigPath = @"\Program Files\PDA\Config\Files.xml";
        public static XMLProperty FileConfig;

        public static string UIlogConfigPath = @"\Program Files\PDA\Config\PDAUIlog4net.config";
        public static string RFIDlogConfigPath = @"\Program Files\PDA\Config\RFIDlog4net.config";

        public static string InboxPath = @"\Program Files\PDA\Storage\InboxList.xml";
        public static string OutboxPath = @"\Program Files\PDA\Storage\OutboxList.xml";
        public static string BackupPath = @"\Program Files\PDA\Storage\BackupList.xml";
        public static string NACKPath = @"\Program Files\PDA\Storage\NACKList.xml";

        public static string CMStatusConfigPath = @"\Program Files\PDA\Config\CMStatusConfig.xml";
        public static XMLProperty CMStatusConfig;

        private static string weatherConfigPath = @"\Program Files\PDA\Config\WeatherCheckList.xml";
        public static XMLProperty WeatherConfig;

        private static string messagesConfigPath = @"\Program Files\PDA\Config\Messages.xml";
        public static XMLProperty MessageConfig;

        private static string propertyConfigPath = @"\Program Files\PDA\Config\Properties.xml";
        public static XMLProperty propertyConfig;
        #endregion File Config

        #region TEST
        public static bool TEST()
        {
            if (File.Exists(@"\Program Files\PDA\local.txt")) return true;
            return false;
        }

        public static bool NetworkTest1()
        {
            ////if (File.Exists(@"\Program Files\PDA\test1.txt")) return true;
            return false;
        }

        public static bool NetworkTest2()
        {
            ////if (File.Exists(@"\Program Files\PDA\test2.txt")) return true;
            return false;
        }
        #endregion TEST

        #region Log
        public static void PDALogger(LOGLEVEL level, string msg)
        {
            if (level < LEVEL)
            {
                return;
            }

            switch (level)
            {
                case LOGLEVEL.DEBUG:
                    Log.Debug(msg);
                    break;
                case LOGLEVEL.INFO:
                    Log.Info(msg);
                    break;
                case LOGLEVEL.ERROR:
                    Log.Error(msg);
                    break;
            }
        }
        #endregion Log

        #region Load Config
        public static void LoadConfigFile()
        {
            FileConfig = new XMLProperty(FileConfigPath, "File");
            LoadPathes();

            WeatherConfig = new XMLProperty(weatherConfigPath, "Site");
            CMStatusConfig = new XMLProperty(CMStatusConfigPath, "Status");
            MessageConfig = new XMLProperty(messagesConfigPath, "Message");
            propertyConfig = new XMLProperty(propertyConfigPath, "Property");
            InitVariables();
        }

        private static void LoadPathes()
        {
            UIlogConfigPath = FileConfig.GetValue("UIlogConfigPath", "Value", UIlogConfigPath);
            RFIDlogConfigPath = FileConfig.GetValue("RFIDlogConfigPath", "Value", RFIDlogConfigPath);
            InboxPath = FileConfig.GetValue("InboxPath", "Value", InboxPath);
            OutboxPath = FileConfig.GetValue("OutboxPath", "Value", OutboxPath);
            BackupPath = FileConfig.GetValue("BackupList", "Value", BackupPath);
            NACKPath = FileConfig.GetValue("NACKWOPath", "Value", NACKPath);
            CMStatusConfigPath = FileConfig.GetValue("CMStatusConfigPath", "Value", CMStatusConfigPath);
            weatherConfigPath = FileConfig.GetValue("weatherConfigPath", "Value", weatherConfigPath);
            messagesConfigPath = FileConfig.GetValue("messageConfigPath", "Value", messagesConfigPath);
            propertyConfigPath = FileConfig.GetValue("propertyConfigPath", "Value", propertyConfigPath);
        }

        private static void InitVariables()
        {
            try
            {
                ScrnMsg = MessageConfig.GetValue("ScrnMsg", "Value", ScrnMsg);
                TimeoutMsg = MessageConfig.GetValue("TimeoutMsg", "Value", TimeoutMsg);
                LoginMsg01 = MessageConfig.GetValue("LoginMsg01", "Value", LoginMsg01);
                LoginMsg02 = MessageConfig.GetValue("LoginMsg02", "Value", LoginMsg02);
                LogoutMsg01 = MessageConfig.GetValue("LogoutMsg01", "Value", LogoutMsg01);
                LogoutMsg02 = MessageConfig.GetValue("LogoutMsg02", "Value", LogoutMsg02);

                WOMsg01 = MessageConfig.GetValue("WOMsg01", "Value", WOMsg01);
                WOMsg02 = MessageConfig.GetValue("WOMsg02", "Value", WOMsg02);
                WOMsg03 = MessageConfig.GetValue("WOMsg03", "Value", WOMsg03);
                WOMsg04 = MessageConfig.GetValue("WOMsg04", "Value", WOMsg04);
                WOMsg05 = MessageConfig.GetValue("WOMsg05", "Value", WOMsg05);

                WOMsg11 = MessageConfig.GetValue("WOMsg11", "Value", WOMsg11);
                WOMsg12 = MessageConfig.GetValue("WOMsg12", "Value", WOMsg12);
                WOMsg13 = MessageConfig.GetValue("WOMsg13", "Value", WOMsg13);
                WOMsg14 = MessageConfig.GetValue("WOMsg14", "Value", WOMsg14);
                WOMsg15 = MessageConfig.GetValue("WOMsg15", "Value", WOMsg15);
                WOMsg16 = MessageConfig.GetValue("WOMsg16", "Value", WOMsg16);
                WOMsg17 = MessageConfig.GetValue("WOMsg17", "Value", WOMsg17);
                WOMsg18 = MessageConfig.GetValue("WOMsg18", "Value", WOMsg18);
                WOMsg19 = MessageConfig.GetValue("WOMsg19", "Value", WOMsg19);
                WOMsg20 = MessageConfig.GetValue("WOMsg20", "Value", WOMsg20);
                WOMsg21 = MessageConfig.GetValue("WOMsg21", "Value", WOMsg21);

                CMMsg01 = MessageConfig.GetValue("CMMsg01", "Value", CMMsg01);
                CMMsg02 = MessageConfig.GetValue("CMMsg02", "Value", CMMsg02);
                CMMsg03 = MessageConfig.GetValue("CMMsg03", "Value", CMMsg03);
                CMMsg04 = MessageConfig.GetValue("CMMsg04", "Value", CMMsg04);
                CMMsg05 = MessageConfig.GetValue("CMMsg05", "Value", CMMsg05);

                CMMsg11 = MessageConfig.GetValue("CMMsg11", "Value", CMMsg11);
                CMMsg12 = MessageConfig.GetValue("CMMsg12", "Value", CMMsg12);
                CMMsg21 = MessageConfig.GetValue("CMMsg21", "Value", CMMsg21);
                CMMsg22 = MessageConfig.GetValue("CMMsg22", "Value", CMMsg22);
                CMMsg23 = MessageConfig.GetValue("CMMsg23", "Value", CMMsg23);
                CMMsg24 = MessageConfig.GetValue("CMMsg24", "Value", CMMsg24);
                CMMsg25 = MessageConfig.GetValue("CMMsg25", "Value", CMMsg25);
                CMMsg31 = MessageConfig.GetValue("CMMsg31", "Value", CMMsg31);
                CMMsg32 = MessageConfig.GetValue("CMMsg32", "Value", CMMsg32);
                CMMsg33 = MessageConfig.GetValue("CMMsg33", "Value", CMMsg33);

                PMMsg01 = MessageConfig.GetValue("PMMsg01", "Value", PMMsg01);
                PMMsg02 = MessageConfig.GetValue("PMMsg02", "Value", PMMsg02);
                PMMsg03 = MessageConfig.GetValue("PMMsg03", "Value", PMMsg03);

                PMMsg11 = MessageConfig.GetValue("PMMsg11", "Value", PMMsg11);

                IPAddress = propertyConfig.GetValue("IPAddress", "Value", IPAddress);
                PortNumber = Convert.ToInt32(propertyConfig.GetValue("PortNumber", "Value", PortNumber.ToString()));

                myTapi = new Tapi();
                myConn = new Conn();
                myCommon = new Common();
                myTapi.TAPI_Open();
                myTapi.TAPI_GetGeneralInfo();
            }
            catch (Exception ex)
            {
                PDALogger(LOGLEVEL.ERROR, "Share:Shared:InitVariables:" + ex.Message);
            }
        }
        #endregion Load Config

        #region Key mapping
        public static void KeyMap(int hbIndex, ushort sbIndex, ushort type)
        {
            try
            {
                Bluebird.KeyMapping.BBKeyMapping mBBKeyMapping = new Bluebird.KeyMapping.BBKeyMapping();
                if (mBBKeyMapping != null)
                {
                    mBBKeyMapping.Init();
                    mBBKeyMapping.SetKeyData(hbIndex, sbIndex, type);
                    mBBKeyMapping.Close();
                    mBBKeyMapping = null;
                    PDALogger(LOGLEVEL.DEBUG, "Share:Shared:KeyMap:Key mapping successful.");
                }
            }
            catch (Exception ex)
            {
                PDALogger(LOGLEVEL.ERROR, "Share:Shared:KeyMap:" + ex.Message);
            }
        }

        public static void DefaultKeyMap()
        {
            try
            {
                Bluebird.KeyMapping.BBKeyMapping mBBKeyMapping = new Bluebird.KeyMapping.BBKeyMapping();
                if (mBBKeyMapping != null)
                {
                    mBBKeyMapping.Init();
                    ////m_BBKeyMapping.SetDefaultKey();
                    mBBKeyMapping.SetKeyData(28, 117, 5);
                    mBBKeyMapping.SetKeyData(29, 117, 5);
                    mBBKeyMapping.Close();
                    mBBKeyMapping = null;
                    PDALogger(LOGLEVEL.DEBUG, "Share:Shared:DefaultKeyMap:Set to default.");
                }
            }
            catch (Exception ex)
            {
                PDALogger(LOGLEVEL.ERROR, "Share:Shared:DefaultKeyMap:" + ex.Message);
            }
        }
        #endregion Key mapping

        #region Data Connection
        public static bool RadioConnected()
        {
            radioEnabled = myTapi.TAPI_IsRadioEnabled();
            return radioEnabled;
        }

        public static int Ping(string ip, int timeout)
        {
            string info = string.Empty;
            IPEndPoint host = new IPEndPoint(Dns.GetHostEntry(ip).AddressList[0], 0);
            if (host == null | Environment.OSVersion.Platform != PlatformID.WinCE)
            {
                info = "ip error!";
                return -1;
            }

            int result = -1;
            IntPtr icmpHandle;
            int iIP;
            string sData;
            IP_OPTION_INFORMATION oICMPOptions = new IP_OPTION_INFORMATION();
            ICMP_ECHO_REPLY icmpReply = new ICMP_ECHO_REPLY();
            int iReplies;

            icmpHandle = IcmpCreateFile();
            iIP = BitConverter.ToInt32(host.Address.GetAddressBytes(), 0);
            sData = "abcdefghijklmnopqrstuvwxyz012345";
            oICMPOptions.TTL = 255;
            iReplies = IcmpSendEcho(icmpHandle, iIP, sData, (short)sData.Length, ref oICMPOptions, ref icmpReply, Marshal.SizeOf(icmpReply), timeout);

            if (icmpReply.Status == 0)
            {
                result = icmpReply.RoundTripTime;
                info = "ping bytes=" + sData.Length.ToString() + " time=" + result.ToString() + "ms TTL=" + oICMPOptions.TTL.ToString();
            }
            else
            {
                info = "ping " + ip + " timed out.";
            }

            PDALogger(LOGLEVEL.DEBUG, "Share:Shared:Ping:" + info);
            IcmpCloseHandle(icmpHandle);
            return result;
        }

        public static void Connect()
        {
            try
            {
                ////if (!myTapi.TAPI_IsRadioEnabled())
                ////{
                ////    PDALogger(LOGLEVEL.DEBUG, "Share:Shared:Connect:Radio is not connected.");
                ////    if (myTapi.TAPI_SetRadioState(true) != (uint)WAN.Tapi.LINECALLRETURN.LINEERR_OK)
                ////    {
                ////        throw new Exception("Failt to set radio.");
                ////    }
                ////}
                ////else
                ////{
                ////    PDALogger(LOGLEVEL.DEBUG, "Share:Shared:Connect:Radio is connected.");
                ////}

                uint uRet = 0;
                uRet = myConn.CONN_Connect();

                if (uRet == (uint)Conn.CONNECTIONSTATUS.CONNMGR_STATUS_CONNECTED)
                    PDALogger(Shared.LOGLEVEL.DEBUG, "Share:Shared:Connect:Data transmission connected.");
                else
                    throw new Exception(string.Format("Data transmission failed. {0}", (WAN.Conn.CONNECTIONSTATUS)uRet));
            }
            catch (Exception ex)
            {
                PDALogger(LOGLEVEL.ERROR, "Share:Shared:Connect:" + ex.Message);
            }
        }

        public static void Disconnect()
        {
            try
            {
                myConn.CONN_Disconnect();
                PDALogger(Shared.LOGLEVEL.DEBUG, "Share:Shared:Disconnect:Data transmission disconnected.");
            }
            catch (Exception ex)
            {
                PDALogger(LOGLEVEL.ERROR, "Share:Shared:Disconnect:" + ex.Message);
            }
        }

        public static string SIMCard()
        {
            myTapi.TAPI_GetGeneralInfo();
            PDALogger(LOGLEVEL.DEBUG, "Share:Shared:SIMCard:" + myTapi.lineGeneralInfo.IMSIorSIMId);
            return myTapi.lineGeneralInfo.IMSIorSIMId;
        }
        #endregion Data Connection
    }
}
