// <copyright file="Common.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA
{
    using System;
    using System.Collections.Generic;
    using System.Data;
    using System.Drawing;
    using System.Globalization;
    using System.IO;
    using System.Runtime.InteropServices;
    using System.Text;
    using System.Windows.Forms;
    using System.Xml;
    using CodeBetter.Json;
    using log4net;
    using log4net.Config;
    using PDA.MessageTypes;
    using Share;

    /// <summary>
    /// Common vaiables and methods used in PDA
    /// </summary>
    public class Common
    {
        public static SocketController SocketController;
        public static bool AppRunning = false;
        public static bool UIWaitForReply = false;

        public static RFIDIntf RFIDIntf = null;

        public static Screen ActiveScrn = Screen.BACKGROUND;
        public static Stack<Screen> ScreenStack = new Stack<Screen>();

        public static PDAMessage MsgScrn = null;
        public static int MsgScrnTimeout = 20;  // seconds
        public static DateTime MsgScrnClosedDT = Convert.ToDateTime(null);
        public static int BGReplyTimeout = 20;  // seconds
        public static int SocketConnTimeout = 3;    // seconds, timeout for establishing the connection.

        public static bool LoginSuccess = false;
        public static bool LoggingOut = false;
        public static string SessionID = string.Empty;
        public static DateTime LoginDateTime = Convert.ToDateTime(null);
        public static int SessionDuration = 30; // minutes
        public static int SendingLoopFQ = 1;    // minutes

        public static Timer InternalTimer = null;
        public static long TickPassed = 0;
        public static DateTime InactiveTimeStamp = Convert.ToDateTime(null);

        public static string[] SiteIDSIMCard = { "TLS" }; // Site IDs requiring to record SIM card number.
        public static string[] SiteIDNoCauseCode ={ "TLS" }; // Site IDs which do not required the cause code and remedy code when the status is at JOBDONE or FLTFOUND

        public static string IDColName = "ID";
        public static string PMTypeColName = "Type";
        public static string TypeColName = "Type";
        public static string DTColName = "DT";  // Store the date and time in DateTime format
        public static int IDColWidth = 135;
        public static int PMTypeColWidth = 135;
        public static int TypeColWidth = 75;
        public static int DateTimeColWidth = 170;
        public static string DateTimeColName = "DateTime";  // Store the date and time in string format for display
        public static string OSColName = "OS";  // Original Status column name
        public static string CSColName = "CS";  // Current Status column name

        public static DataSet InboxListDataset = null;
        public static DataSet InboxDataset = null;
        public static string InboxTableName = "WO Inbox";
        public static DataSet OutboxDataset = null;
        public static string OutboxTableName = "WO Outbox";
        public static string LastUISentWOID = string.Empty;
        public static CMWO LastUISentCMWO = null;
        public static PMWO LastUISentPMWO = null;
        public static string LastBGSentWOID = string.Empty;
        public static CMWO LastBGSentCMWO = null;
        public static PMWO LastBGSentPMWO = null;
        public static Queue<CMWO> CMWOQueue = new Queue<CMWO>();
        public static Queue<PMWO> PMWOQueue = new Queue<PMWO>();
        public static readonly object OutboxListLocker = new object();

        private const int SCALER = 2;
        private static Common.MsgScrnStyle msgStyle = Common.MsgScrnStyle.TEMP;
        private static string dtFormat = "dd/MM/yyyy HH:mm:ss";
        private static string dFormat = "dd/MM/yyyy";
        private static string tFormat = "HH:mm:ss";
        private static DateTimeFormatInfo dtFormatInfo = new DateTimeFormatInfo();

        public static event EventHandler LogoutRequest;

        #region Enumeration
        /// <summary>
        /// PDALogin screen style
        /// </summary>
        public enum PDALoginStyle : int
        {
            FIRSTLOGIN = 1,
            RETURNLOGIN = 2
        }

        /// <summary>
        /// PDAWO screen style
        /// </summary>
        public enum PDAWOStyle : int
        {
            CMSEARCH = 1,
            PMSEARCH = 2,
            CMWOLIST = 3,
            PMWOLIST = 4,
            INBOXLIST = 5
        }

        /// <summary>
        /// Message screen style
        /// </summary>
        public enum MsgScrnStyle : int
        {
            /// <summary>
            /// Transition screen when PDA is wait for the reply from back-end.
            /// </summary>
            TEMP = 0,

            /// <summary>
            /// Notification screen to display message from application.
            /// </summary>
            ACK = 1,

            /// <summary>
            /// Confirmation screen when user attempts to delete/delete all Inbox WOs.
            /// </summary>
            CONFIRM = 2,

            /// <summary>
            /// Requesting screen when user attempts to Back/Close from unsaved WO detial screen.
            /// </summary>
            REQUEST = 3,

            /// <summary>
            /// Show the list of filter result when the defect codes drop down list is clicked.
            /// </summary>
            LIST = 4
        }

        /// <summary>
        /// CMWO status
        /// </summary>
        public enum CMWOStatus : int
        {
            UNKNOWN = -1,
            APPR = 0,
            ACK = 1,
            INPRG = 2,
            EOT = 3,
            RJEOT = 4,
            REJECT = 5,
            FLTFOUND = 6,
            JOBDONE = 7
        }

        /// <summary>
        /// Indicator for different defect codes
        /// </summary>
        public enum DefectCodes : int
        {
            FAILURECLASS = 1,
            PROBLEMCODE = 2,
            CAUSECODE = 3,
            REMEDYCODE = 4,
            NULL = 5
        }

        /// <summary>
        /// Indicator for UI screens
        /// </summary>
        public enum Screen : int
        {
            UNKNOWN = -1,
            BACKGROUND = 0,
            MESSAGE = 1,
            LISTMSG = 2,
            LOGIN = 11,
            WOSEARCH = 12,
            CMWODETAILS = 21,
            PMWODETAILS = 22,
        }
        #endregion Enumeration

        [DllImport("coredll.dll")]
        private static extern uint SetSystemTime(ref SYSTEMTIME systemTime);

        public struct SYSTEMTIME
        {
            public short Year;
            public short Month;
            public short DayOfWeek;
            public short Day;
            public short Hour;
            public short Minute;
            public short Second;
            public short Milliseconds;
        }

        public static void Initialization()
        {
            MsgScrnTimeout = Convert.ToInt32(Shared.propertyConfig.GetValue("MsgScrnTimeout", "Value", MsgScrnTimeout.ToString()));
            BGReplyTimeout = Convert.ToInt32(Shared.propertyConfig.GetValue("BGReplyTimeout", "Value", BGReplyTimeout.ToString()));
            SocketConnTimeout = Convert.ToInt32(Shared.propertyConfig.GetValue("SocketConnTimeout", "Value", SocketConnTimeout.ToString()));

            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:Common:Initialization:MsgScrnTimeout:" + MsgScrnTimeout);
            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:Common:Initialization:BGReplyTimeout:" + BGReplyTimeout);
            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:Common:Initialization:SocketConnTimeout:" + SocketConnTimeout);

            SetDTFormatInfo();
        }

        #region MessageBox
        /// <summary>
        /// subscribe the event associated with Message screen
        /// </summary>
        public static void SubscribeMsgEvents()
        {
            try
            {
                MsgScrn.Closed += new EventHandler(MsgScrn_Closed);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:SubscribeMsgEvents: " + ex.Message);
            }
        }

        /// <summary>
        /// The default Message screen using the defined message and timeuot period.
        /// </summary>
        /// <returns>dialog result</returns>
        public static DialogResult DisplayMsgScrn()
        {
            return DisplayMsgScrn(msgStyle, Shared.ScrnMsg, Shared.TimeoutMsg, MsgScrnTimeout);
        }

        /// <summary>
        /// Define the Message screen of ACK, CONFIRM or REQUEST style (no timeout associated).
        /// </summary>
        /// <param name="style">The style of the Message screen</param>
        /// <param name="message">message shown</param>
        /// <returns>dialog result</returns>
        public static DialogResult DisplayMsgScrn(Common.MsgScrnStyle style, string message)
        {
            try
            {
                if (style == Common.MsgScrnStyle.TEMP)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:DisplayMsgScrn:Indicated wrong Message Screen Style. Indicated:" + style.ToString());
                }

                return DisplayMsgScrn(style, message, string.Empty, 0);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:DisplayMsgScrn(CONFIRM):" + ex.Message);
                return DialogResult.Abort;
            }
        }

        /// <summary>
        /// Define the Message screen of the general style.
        /// </summary>
        /// <param name="style">The style of Message screen</param>
        /// <param name="message">message shown first</param>
        /// <param name="timeoutMsg">message shown after timeout if applicable</param>
        /// <param name="timeout">timeout period</param>
        /// <returns>dialog result</returns>
        public static DialogResult DisplayMsgScrn(Common.MsgScrnStyle style, string message, string timeoutMsg, int timeout)
        {
            try
            {
                if (MsgScrn == null)
                {
                    MsgScrn = new PDAMessage(style, message, timeoutMsg, timeout);
                    SubscribeMsgEvents();

                    Common.SetCurrentScrn(Common.Screen.MESSAGE);
                    DialogResult result = MsgScrn.ShowDialog();
                    return result;
                }
                else
                {
                    MsgScrn.UpdateView(style, message, timeoutMsg, timeout);
                    return DialogResult.None;
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:LoadMsgScrn:" + ex.Message);
                return DialogResult.Abort;
            }
        }

        /// <summary>
        /// Action taken when the Message screen is closed. The closed DateTime is recorded.
        /// </summary>
        /// <param name="sender">event sender</param>
        /// <param name="e">event argument</param>
        private static void MsgScrn_Closed(object sender, EventArgs e)
        {
            RemoveCurrentScrn();
            MsgScrn = null;
            MsgScrnClosedDT = DateTime.Now;
        }
        #endregion MessageBox

        #region Scaler
        /// <summary>
        /// Convert the defined pixel length into actual pixel length shown on the screen.
        /// </summary>
        /// <param name="length_design">defined pixel length in code</param>
        /// <returns>actual pixel length shown on screen</returns>
        public static int Scaler(int length_design)
        {
            int length_display = length_design * SCALER;
            return length_display;
        }

        /// <summary>
        /// Convert the defined Point object into actual Point object shown on the screen.
        /// </summary>
        /// <param name="point_design">defined Point object</param>
        /// <returns>actual Point object shown on screen</returns>
        public static Point Scaler(Point point_design)
        {
            Point point_display = new Point();
            point_display.X = point_design.X * SCALER;
            point_display.Y = point_design.Y * SCALER;

            return point_display;
        }

        /// <summary>
        /// Convert the defined Size object into actual Size object shown on the screen.
        /// </summary>
        /// <param name="size_design">defined Size object</param>
        /// <returns>actual Size object shown on screen</returns>
        public static Size Scaler(Size size_design)
        {
            Size size_display = new Size();
            size_display.Width = size_design.Width * SCALER;
            size_display.Height = size_design.Height * SCALER;

            return size_display;
        }

        /// <summary>
        /// Convert the retrieved actual length into the nominal length should be defined in code
        /// </summary>
        /// <param name="length_design">actual length retrieved from screen</param>
        /// <returns>nominal length should be defined in code</returns>
        public static int ReScaler(int length_display)
        {
            int length_design = length_display / SCALER;
            return length_design;
        }

        /// <summary>
        /// Convert the retrieved actual Point object into the nominal Point object should be defined in code
        /// </summary>
        /// <param name="point_design">actual Point object from screen</param>
        /// <returns>nominal Point object should be defined in code</returns>
        public static Point ReScaler(Point point_display)
        {
            Point point_design = new Point();
            point_design.X = point_display.X / SCALER;
            point_design.Y = point_display.Y / SCALER;

            return point_design;
        }

        /// <summary>
        /// Convert the retrieved actual Size object into the nominal Size object should be defined in code
        /// </summary>
        /// <param name="point_design">actual Size object from screen</param>
        /// <returns>nominal Size object should be defined in code</returns>
        public static Size ReScaler(Size size_display)
        {
            Size size_design = new Size();
            size_design.Width = size_display.Width / SCALER;
            size_design.Height = size_display.Height / SCALER;

            return size_design;
        }
        #endregion Scaler

        #region DateTime
        /// <summary>
        /// Convert DateTime object into string with defined dtFormat
        /// </summary>
        /// <param name="dt">DateTime object</param>
        /// <returns>string in defined format</returns>
        public static string DTForm(DateTime dt)
        {
            if (dt == Convert.ToDateTime(null))
                return string.Empty;
            else
                return string.Format("{0:" + dtFormat + "}", dt);
        }

        public static void SetDTFormatInfo()
        {
            dtFormatInfo.ShortDatePattern = "dd/MM/yyyy";
            dtFormatInfo.ShortTimePattern = "HH:mm:ss";
            dtFormatInfo.DateSeparator = "/";
            dtFormatInfo.TimeSeparator = ":";
        }

        /// <summary>
        /// Convert the date/time string into DateTime object with defined format
        /// </summary>
        /// <param name="dt">date/time string</param>
        /// <returns>DateTime object</returns>
        public static DateTime DTForm(string dt)
        {
            if (dt == string.Empty)
                return Convert.ToDateTime(null);
            else
                return Convert.ToDateTime(dt, dtFormatInfo);
        }

        /// <summary>
        /// Convert the DateTime object into date string with defined dFormat
        /// </summary>
        /// <param name="dt">DateTime object</param>
        /// <returns>date string</returns>
        public static string DForm(DateTime dt)
        {
            return string.Format("{0:" + dFormat + "}", dt);
        }

        /// <summary>
        /// Convert the DateTime object into time string with defined tFormat
        /// </summary>
        /// <param name="dt">DateTime object</param>
        /// <returns>time string</returns>
        public static string TForm(DateTime dt)
        {
            return string.Format("{0:" + tFormat + "}", dt);
        }

        /// <summary>
        /// Update system time with the DateTime received from back-end
        /// </summary>
        /// <param name="dt">DateTime to be updated</param>
        /// <param name="precision">threshold used to update the system time</param>
        public static void UpdateDT(DateTime dt, int precision)
        {
            try
            {
                TimeZone localZone = TimeZone.CurrentTimeZone;
                DateTime currentUTC = localZone.ToUniversalTime(dt);
                long delta = (long)((TimeSpan)(currentUTC - DateTime.UtcNow)).TotalSeconds;
                if (Math.Abs(delta) > precision)
                {
                    SYSTEMTIME updateDT = new SYSTEMTIME();
                    updateDT.Day = (short)currentUTC.Day;
                    updateDT.DayOfWeek = (short)currentUTC.DayOfWeek;
                    updateDT.Hour = (short)currentUTC.Hour;
                    updateDT.Milliseconds = (short)currentUTC.Millisecond;
                    updateDT.Minute = (short)currentUTC.Minute;
                    updateDT.Month = (short)currentUTC.Month;
                    updateDT.Second = (short)currentUTC.Second;
                    updateDT.Year = (short)currentUTC.Year;
                    SetSystemTime(ref updateDT);
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:Common:UpdateDT:System time has been updated as: {0} in UTC.", Common.DTForm(currentUTC)));
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:Common:UpdateDT:" + ex.Message);
            }
        }

        /// <summary>
        /// Activate the application internal timer when user logs in.
        /// </summary>
        public static void ActivateTimer()
        {
            try
            {
                if (InternalTimer == null)
                    InternalTimer = new Timer();
                InternalTimer.Interval = 1000;
                InternalTimer.Tick += new EventHandler(InternalTimer_Tick);
                InternalTimer.Enabled = true;
                TickPassed = 0;
                ResetTimeoutStamp();
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:Common:ActivateTimer:Internal Timer Activated");
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:ActivateTimer:" + ex.Message);
            }
        }

        /// <summary>
        /// Deactivate the application internal timer when user logs out.
        /// </summary>
        public static void DeactivateTimer()
        {
            try
            {
                if (InternalTimer != null)
                {
                    InternalTimer.Enabled = false;
                    InternalTimer.Dispose();
                }

                TickPassed = 0;
                ResetTimeoutStamp();
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:Common:DeactivateTimer:Internal Timer Deactivated");
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:DeactivateTimer:" + ex.Message);
            }
        }

        /// <summary>
        /// Get the current timer from internal timer.
        /// </summary>
        /// <returns>current DateTime</returns>
        public static DateTime Now()
        {
            return DateTime.Now;
        }

        /// <summary>
        /// Record the tick stamp for logging purpose. Perform the resending of pending WOs.
        /// The session timeout will use the comparison between DateTimes.
        /// </summary>
        /// <param name="sender">event sender</param>
        /// <param name="e">event argument</param>
        private static void InternalTimer_Tick(object sender, EventArgs e)
        {
            if (LoginSuccess)
            {
                TickPassed++;

                if (TickPassed % 300 == 0)
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:Common:InternalTimer_Tick:" + TickPassed.ToString());

                if (TickPassed % 5 == 0)
                {
                    FileInfo file = new FileInfo(Shared.OutboxPath);

                    if (CMWOQueue.Count > 0 || PMWOQueue.Count > 0)
                    {
                        lock (OutboxListLocker)
                        {
                            while (CMWOQueue.Count > 0 || PMWOQueue.Count > 0)
                            {
                                if (CMWOQueue.Count > 0)
                                {   // Queue CM WO into OutboxList.xml
                                    if (Common.QueueCMWO(file, CMWOQueue.Peek()))
                                    {
                                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:Common:InternalTimer_Tick:Saved {0} in {1}", CMWOQueue.Peek().WONumber, file.Name));
                                        CMWOQueue.Dequeue();
                                        continue;
                                    }
                                    else break;
                                }

                                if (PMWOQueue.Count > 0)
                                {   // Queue PM WO into OutboxList.xml
                                    if (Common.QueuePMWO(file, PMWOQueue.Peek()))
                                    {
                                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:Common:InternalTimer_Tick:Saved {0} in {1}", PMWOQueue.Peek().WONumber, file.Name));
                                        PMWOQueue.Dequeue();
                                        continue;
                                    }
                                    else break;
                                }
                            }

                            SocketController.OutboxXML.ReloadXMLProperty();
                        }
                    }
                }

                if (Now() >= InactiveTimeStamp.AddMinutes(SessionDuration))
                {
                    ResetTimeoutStamp();
                    LogoutRequest.Invoke("TIMEOUT", null);
                }
            }
            else
            {
                DeactivateTimer();
            }
        }

        public static void ResetTimeoutStamp()
        {
            InactiveTimeStamp = Now();
        }

        /// <summary>
        /// Prevent the user to  change the clock time of the PDA when the application is running.
        /// </summary>
        public static void DisableClock()
        {
            Byte[] offValue = new byte[1];
            offValue[0] = 0x30;
            Microsoft.Win32.RegistryKey registryKey =
            Microsoft.Win32.Registry.LocalMachine.OpenSubKey(@"\Software\Microsoft\Clock\", true);
            registryKey.SetValue("AppState", offValue);
            registryKey.Close();
        }

        /// <summary>
        /// Allow the user to change the clock time of the PDA after the application closes.
        /// </summary>
        public static void EnableClock()
        {
            Byte[] onValue = new byte[1];
            onValue[0] = 0x11;
            Microsoft.Win32.RegistryKey registryKey =
            Microsoft.Win32.Registry.LocalMachine.OpenSubKey(@"\Software\Microsoft\Clock\", true);
            registryKey.SetValue("AppState", onValue);
            registryKey.Close();
        }

        #endregion DateTime

        #region Json
        /// <summary>
        /// Convert object into Json string
        /// </summary>
        /// <param name="obj">an instance of object</param>
        /// <returns>Json string</returns>
        public static string SerializeObject(object obj)
        {
            return Converter.Serialize(obj);
        }

        /// <summary>
        /// Conver the Json string into object
        /// </summary>
        /// <typeparam name="T">object type</typeparam>
        /// <param name="str">Json string</param>
        /// <returns>an instance of object</returns>
        public static object DeserializeObject<T>(string str)
        {
            return Converter.Deserialize<T>(str);
        }
        #endregion Json

        #region Set
        /// <summary>
        /// Check whether a string item belongs to a string list.
        /// Used to check whether the site is inside the sites requiring the SIM card, and
        /// whether the WO id is inside the WO list.
        /// </summary>
        /// <param name="item">string item</param>
        /// <param name="list">string list</param>
        /// <returns>boolean result</returns>
        public static bool BelongTo(string item, string[] list)
        {
            if (list != null && list.Length > 0)
            {
                foreach (string i in list)
                {
                    if (item.Equals(i)) return true;
                }
            }

            return false;
        }
        #endregion Set

        #region Screen Layout
        /// <summary>
        /// Set the screen on top of the screen stack, when a new screen is shown.
        /// </summary>
        /// <param name="screen">screen index</param>
        public static void SetCurrentScrn(Screen screen)
        {
            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:Common:SetCurrentScrn:" + screen.ToString());
            try
            {
                ScreenStack.Push(screen);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:SetCurrentScrn:" + ex.Message);
            }
        }

        /// <summary>
        /// Remove the top screen from the screen stack, when a screen is closed.
        /// </summary>
        public static void RemoveCurrentScrn()
        {
            try
            {
                if (ScreenStack.Count > 0)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:Common:RemoveCurrentScrn:" + ScreenStack.Peek().ToString());
                    ScreenStack.Pop();
                }
                else
                    Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:RemoveCurrentScrn:No screen is inside stack.");
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:RemoveCurrentScrn:" + ex.Message);
            }
        }
        #endregion Screen Layout

        #region XMLFile Operation
        /// <summary>
        /// Create a empty DataTable for the empty WO list case.
        /// </summary>
        /// <returns>empty DataTable</returns>
        public static DataTable GetEmptyDataTable()
        {
            DataTable dt = new DataTable("Empty");
            DataColumn col1 = new DataColumn(IDColName, typeof(string));
            DataColumn col2 = new DataColumn(TypeColName, typeof(string));
            DataColumn col3 = new DataColumn(DateTimeColName, typeof(DateTime));

            dt.Columns.Add(col1);
            dt.Columns.Add(col2);
            dt.Columns.Add(col3);
            return dt;
        }

        /// <summary>
        /// Save the CMWO into the XML file. 
        /// However it is used only for saving the CMWO into InboxList.xml
        /// The previous record will be overwritten by the latest one.
        /// </summary>
        /// <param name="file">target XML file</param>
        /// <param name="wo">CM work order</param>
        public static void SaveCMWO(FileInfo file, CMWORecord wo)
        {
            try
            {
                CMWOSaved cmwoSaved = new CMWOSaved(wo);

                DirectoryInfo directory = file.Directory;
                if (!directory.Exists)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:SaveCMWO:{0} is not found.", directory.ToString()));
                    Directory.CreateDirectory(directory.ToString());
                }

                if (ExistenceCheck(file, wo.WONumber))
                    RemoveWO(file, wo.WONumber);

                XmlDocument doc = new XmlDocument();
                XmlNode wosNode;
                if (!file.Exists)
                {
                    wosNode = doc.CreateElement("WOs");
                    doc.AppendChild(wosNode);
                }
                else
                {
                    doc.Load(file.FullName);
                }

                cmwoSaved.CreateCMWORecord(ref doc);
                doc.Save(file.FullName);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:SaveCMWO:" + ex.Message);
            }
        }

        /// <summary>
        /// Save the CMWO into the XML file. 
        /// However it is used only for saving the CMWO into OutboxList.xml.
        /// The previous record will not be overwritten by later ones.
        /// </summary>
        /// <param name="file">target XML file</param>
        /// <param name="wo">CM work order</param>
        /// <returns>Boolean result</returns>
        public static bool QueueCMWO(FileInfo file, CMWO wo)
        {
            try
            {
                CMWOSubmit cmwoSubmit = new CMWOSubmit(Common.SessionID, wo);

                DirectoryInfo directory = file.Directory;
                if (!directory.Exists)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:QueueCMWO:{0} is not found.", directory.ToString()));
                    Directory.CreateDirectory(directory.ToString());
                }

                XmlDocument doc = new XmlDocument();
                XmlNode wosNode;
                if (!file.Exists)
                {
                    wosNode = doc.CreateElement("WOs");
                    doc.AppendChild(wosNode);
                }
                else
                {
                    doc.Load(file.FullName);
                }

                cmwoSubmit.CreateCMWO(ref doc);
                doc.Save(file.FullName);
                return true;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:QueueCMWO:" + ex.Message);
                return false;
            }
        }

        /// <summary>
        /// Save the PMWO into the XML file. 
        /// However it is used only for saving the PMWO into InboxList.xml
        /// The previous record will be overwritten by the latest one.
        /// </summary>
        /// <param name="file">target XML file</param>
        /// <param name="wo">PM work order</param>
        public static void SavePMWO(FileInfo file, PMWO wo)
        {
            try
            {
                PMWOSaved pmwoSaved = new PMWOSaved(wo);

                DirectoryInfo directory = file.Directory;
                if (!directory.Exists)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:SavePMWO:{0} is not found.", directory.ToString()));
                    Directory.CreateDirectory(directory.ToString());
                }

                if (ExistenceCheck(file, wo.WONumber))
                    RemoveWO(file, wo.WONumber);

                XmlDocument doc = new XmlDocument();
                XmlNode wosNode;
                if (!file.Exists)
                {
                    wosNode = doc.CreateElement("WOs");
                    doc.AppendChild(wosNode);
                }
                else
                {
                    doc.Load(file.FullName);
                }

                pmwoSaved.CreatePMWO(ref doc);
                doc.Save(file.FullName);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:SavePMWO:" + ex.Message);
            }
        }

        /// <summary>
        /// Save the PMWO into the XML file. 
        /// However it is used only for saving the PMWO into OutboxList.xml.
        /// The previous record will not be overwritten by later ones.
        /// </summary>
        /// <param name="file">target XML file</param>
        /// <param name="wo">PM work order</param>
        /// <returns></returns>
        public static bool QueuePMWO(FileInfo file, PMWO wo)
        {
            try
            {
                PMWOSubmit pmwoSubmit = new PMWOSubmit(Common.SessionID, wo);

                DirectoryInfo directory = file.Directory;
                if (!directory.Exists)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:QueuePMWO:{0} is not found.", directory.ToString()));
                    Directory.CreateDirectory(directory.ToString());
                }

                XmlDocument doc = new XmlDocument();
                XmlNode wosNode;
                if (!file.Exists)
                {
                    wosNode = doc.CreateElement("WOs");
                    doc.AppendChild(wosNode);
                }
                else
                {
                    doc.Load(file.FullName);
                }

                pmwoSubmit.CreatePMWO(ref doc);
                doc.Save(file.FullName);
                return true;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:QueuePMWO:" + ex.Message);
                return false;
            }
        }

        /// <summary>
        /// Remove a work order fromt the XML file.
        /// When a WO is modified and saved, a saved WO is sent, a WO submission is ACKed or a WO is deleted from user inbox
        /// </summary>
        /// <param name="file">target XML file</param>
        /// <param name="id">work order ID</param>
        public static void RemoveWO(FileInfo file, string id)
        {
            DataSet ds = new DataSet();
            DataSet dsFiltered = new DataSet();
            DataTable refreshedTable = new DataTable();
            try
            {
                DirectoryInfo directory = file.Directory;
                if (!directory.Exists)
                {
                    ds = null;
                    dsFiltered = null;
                    refreshedTable.Dispose();
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:RemoveWO:{0} is not found.", directory.ToString()));
                    Directory.CreateDirectory(directory.ToString());
                    return;
                }

                if (!file.Exists)
                {
                    ds = null;
                    dsFiltered = null;
                    refreshedTable.Dispose();
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:RemoveWO:{0} is not found.", file.ToString()));
                    return;
                }

                ds.ReadXml(file.FullName);
                dsFiltered.DataSetName = "WOs";
                refreshedTable.TableName = "WOs";

                if (ds.Tables.Count > 0)
                {
                    if (ds.Tables[0] != null && ds.Tables[0].Rows.Count > 0)
                    {
                        refreshedTable = ds.Tables[0].Clone();
                        foreach (DataRow row in ds.Tables[0].Rows)
                        {
                            if (!row[IDColName].ToString().Equals(id))
                            {
                                refreshedTable.ImportRow(row);
                            }
                        }

                        if (refreshedTable.Rows != null)
                        {
                            dsFiltered.Tables.Add(refreshedTable);
                            dsFiltered.WriteXml(file.FullName);
                        }
                    }
                }

                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:Common:RemoveWO:WO {0} is removed successfully in {1}.", id, file.Name));
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:RemoveWO:" + ex.Message);
            }
            finally
            {
                ds = null;
                dsFiltered = null;
                refreshedTable.Dispose();
            }
        }

        /// <summary>
        /// Clear all the records in the XML file (Delete all button in User Inbox)
        /// </summary>
        /// <param name="file">target XML file</param>
        public static void ClearWOs(FileInfo file)
        {
            DataSet dsFiltered = new DataSet();
            DataTable refreshedTable = new DataTable();
            try
            {
                DirectoryInfo directory = file.Directory;
                if (!directory.Exists)
                {
                    dsFiltered = null;
                    refreshedTable.Dispose();
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:ClearWOs:{0} is not found.", directory.ToString()));
                    Directory.CreateDirectory(directory.ToString());
                    return;
                }

                if (!file.Exists)
                {
                    dsFiltered = null;
                    refreshedTable.Dispose();
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:ClearWOs:{0} is not found.", file.ToString()));
                    return;
                }

                dsFiltered.DataSetName = "WOs";
                refreshedTable.TableName = "WOs";
                dsFiltered.Tables.Add(refreshedTable);
                dsFiltered.WriteXml(file.FullName);

                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:Common:ClearWOs:File {0} is cleared successfully.", file.Name));
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:ClearWOs:" + ex.Message);
            }
            finally
            {
                dsFiltered = null;
                refreshedTable.Dispose();
            }
        }

        /// <summary>
        /// Load the list of WOs in InboxList.xml into InboxListDataset (for displaying WOs in User Inbox list).
        /// Only WO ID, WO Type and WO saved DateTime is retrieved.
        /// </summary>
        /// <param name="file">target XML file</param>
        public static void LoadInboxList(FileInfo file)
        {
            try
            {
                DirectoryInfo directory = file.Directory;
                if (!directory.Exists)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadInboxList:{0} is not found.", directory.ToString()));
                    Directory.CreateDirectory(directory.ToString());
                    InboxDataset = null;
                    return;
                }

                if (!file.Exists)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadInboxList:{0} is not found.", file.ToString()));
                    InboxDataset = null;
                    return;
                }

                XMLProperty inboxListXML = new XMLProperty(Shared.InboxPath, "WO");
                if (inboxListXML.XMLNodeList.Count > 0)
                {
                    InboxListDataset = new DataSet();
                    InboxListDataset.Tables.Add(InboxTableName);
                    InboxListDataset.Tables[0].Columns.Add(IDColName, typeof(string));
                    InboxListDataset.Tables[0].Columns.Add(TypeColName, typeof(string));
                    InboxListDataset.Tables[0].Columns.Add(DateTimeColName, typeof(string));
                    InboxListDataset.Tables[0].Columns.Add(DTColName, typeof(DateTime));

                    string[] input = { "Type", "DT" };
                    foreach (XmlNode node in inboxListXML.XMLNodeList)
                    {
                        string[] output = inboxListXML.GetColValues(node.ChildNodes, input);

                        DataRow row = InboxListDataset.Tables[0].NewRow();
                        row.BeginEdit();
                        row[IDColName] = node.Attributes[0].Value;
                        row[TypeColName] = output[0];
                        row[DateTimeColName] = output[1];
                        row[DTColName] = Common.DTForm(output[1]);
                        row.EndEdit();
                        InboxListDataset.Tables[0].Rows.Add(row);
                    }

                    InboxListDataset.Tables[0].DefaultView.Sort = DTColName + " DESC";
                    InboxListDataset.AcceptChanges();
                }
                else
                {
                    InboxListDataset = null;
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:LoadInboxList:" + ex.Message);
                InboxListDataset = null;
            }
        }

        /// <summary>
        /// Check whether a work order is inside the XML file (before attempting to remove the WO)
        /// </summary>
        /// <param name="file">target XML file</param>
        /// <param name="id">work order ID</param>
        /// <returns>boolean result</returns>
        public static bool ExistenceCheck(FileInfo file, string id)
        {
            try
            {
                string[] woIDs = LoadWOIDs(file);
                return BelongTo(id, woIDs);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:ExistenceCheck:" + ex.Message);
                return false;
            }
        }

        /// <summary>
        /// Load the list of WOs inside the XML file (to check whether the a WO is inside the file).
        /// </summary>
        /// <param name="file">target XML file</param>
        /// <returns>work order list</returns>
        public static string[] LoadWOIDs(FileInfo file)
        {
            try
            {
                DirectoryInfo directory = file.Directory;
                if (!directory.Exists)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadWOIDs:{0} is not found.", directory.ToString()));
                    Directory.CreateDirectory(directory.ToString());
                    return null;
                }

                if (!file.Exists)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadWOIDs:{0} is not found.", file.ToString()));
                    return null;
                }

                XMLProperty woListXML = new XMLProperty(file.FullName, "WO");
                if (woListXML.XMLNodeList.Count > 0)
                {
                    string[] woIDs = new string[woListXML.XMLNodeList.Count];
                    for (int i = 0; i < woListXML.XMLNodeList.Count; i++)
                    {
                        woIDs[i] = woListXML.XMLNodeList[i].Attributes[0].Value;
                    }

                    return woIDs;
                }
                else
                {
                    return null;
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:LoadWOIDs:" + ex.Message);
                return null;
            }
        }

        /// <summary>
        /// Load the WO details as the Json string from the InboxList.xml, (which contains the last saved DateTime column)
        /// the Json string uses CMWOSaved/PMWOSaved message type for parsing
        /// </summary>
        /// <param name="file">target XML file</param>
        /// <param name="id">work order ID</param>
        /// <returns>Json string</returns>
        public static string LoadInboxWO(FileInfo file, string id)
        {
            try
            {
                DirectoryInfo directory = file.Directory;
                if (!directory.Exists)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadInboxWO:{0} is not found.", directory.ToString()));
                    Directory.CreateDirectory(directory.ToString());
                    return string.Empty;
                }

                if (!file.Exists)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadInboxWO:{0} is not found.", file.ToString()));
                    return string.Empty;
                }

                InboxDataset = new DataSet();
                InboxDataset.ReadXml(file.FullName);
                if (InboxDataset != null && InboxDataset.Tables.Count > 0)
                {
                    InboxDataset.Tables[0].Columns["ID"].ColumnName = IDColName;
                    InboxDataset.Tables[0].Columns["Type"].ColumnName = TypeColName;
                    InboxDataset.Tables[0].Columns["DT"].ColumnName = DateTimeColName;
                    InboxDataset.Tables[0].Columns["CS"].ColumnName = CSColName;

                    if (InboxDataset.Tables[0].Rows.Count > 0)
                    {
                        DataRow selectedRow = null;
                        foreach (DataRow row in InboxDataset.Tables[0].Rows)
                        {
                            if (row[IDColName].ToString().Equals(id))
                            {
                                selectedRow = InboxDataset.Tables[0].NewRow();
                                selectedRow = row;
                                break;
                            }
                        }

                        if (selectedRow == null)
                        {
                            Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadInboxWO:WO {0} is not inside the local storage.", id));
                            return string.Empty;
                        }

                        string calculatedCS = string.Empty;
                        string type = selectedRow[TypeColName].ToString();
                        if (type.Equals("CM"))
                        {
                            CMWOSaved cmwoSaved = new CMWOSaved(selectedRow);
                            calculatedCS = cmwoSaved.CheckSum();
                            if (calculatedCS.Equals(selectedRow[CSColName].ToString()))
                            {
                                CMWORecord cmwo = cmwoSaved.GetCMWORecord();
                                Message message = new Message(Message.HEADER.CMWOSAVED, cmwo.ToString());
                                return message.ToString();
                            }
                            else
                            {
                                ////Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:Common:LoadInboxWO:Correct CS:" + calculatedCS);
                                DisplayMsgScrn(MsgScrnStyle.ACK, string.Format(Shared.WOMsg13, selectedRow[IDColName].ToString()));
                                Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadInboxWO:WO {0} has corrupted.", selectedRow[IDColName].ToString()));
                                return string.Empty;
                            }
                        }
                        else if (type.Equals("PM"))
                        {
                            PMWOSaved pmwoSaved = new PMWOSaved(selectedRow);
                            calculatedCS = pmwoSaved.CheckSum();
                            if (calculatedCS.Equals(selectedRow[CSColName].ToString()))
                            {
                                PMWO pmwo = pmwoSaved.GetPMWO();
                                Message message = new Message(Message.HEADER.PMWOSAVED, pmwo.ToString());
                                return message.ToString();
                            }
                            else
                            {
                                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, calculatedCS);
                                DisplayMsgScrn(MsgScrnStyle.ACK, string.Format(Shared.WOMsg13, selectedRow[IDColName].ToString()));
                                Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadInboxWO:WO {0} has corrupted.", selectedRow[IDColName].ToString()));
                                return string.Empty;
                            }
                        }
                        else
                        {
                            Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadInboxWO:Unknown WO type {0} for WO {1}.", type, id));
                            return string.Empty;
                        }
                    }
                    else
                    {
                        Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadInboxWO:WO {0} is not inside the local storage.", id));
                        return string.Empty;
                    }
                }
                else
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadInboxWO:WO {0} is not inside the local storage.", id));
                    return string.Empty;
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:LoadInboxWO:" + ex.Message);
                return string.Empty;
            }
        }

        /// <summary>
        /// Load the WO details as the Json string from the OutboxList.xml, (which doesn't contain the extra DateTime column)<para/>
        /// the Json string uses CMWOSubmit/PMWOSubmit message type for parsing
        /// </summary>
        /// <param name="file">target XML file</param>
        /// <param name="id">work order ID</param>
        /// <returns>Json string</returns>
        public static string LoadOutboxWO(FileInfo file, string id)
        {
            try
            {
                DirectoryInfo directory = file.Directory;
                if (!directory.Exists)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadOutboxWO:{0} is not found.", directory.ToString()));
                    Directory.CreateDirectory(directory.ToString());
                    return string.Empty;
                }

                if (!file.Exists)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadOutboxWO:{0} is not found.", file.ToString()));
                    return string.Empty;
                }

                OutboxDataset = new DataSet();
                OutboxDataset.ReadXml(file.FullName);
                if (OutboxDataset != null && OutboxDataset.Tables.Count > 0)
                {
                    OutboxDataset.Tables[0].Columns["ID"].ColumnName = IDColName;
                    OutboxDataset.Tables[0].Columns["Type"].ColumnName = TypeColName;
                    OutboxDataset.Tables[0].Columns["CS"].ColumnName = CSColName;

                    if (OutboxDataset.Tables[0].Rows.Count > 0)
                    {
                        DataRow selectedRow = null;
                        foreach (DataRow row in OutboxDataset.Tables[0].Rows)
                        {
                            if (row[IDColName].ToString().Equals(id))
                            {
                                selectedRow = OutboxDataset.Tables[0].NewRow();
                                selectedRow = row;
                                break;
                            }
                        }

                        if (selectedRow == null)
                        {
                            Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadOutboxWO:WO {0} is not inside the local storage.", id));
                            return string.Empty;
                        }

                        string calculatedCS = string.Empty;
                        string type = selectedRow[TypeColName].ToString();
                        if (type.Equals("CM"))
                        {
                            CMWOSubmit cmwoSubmit = new CMWOSubmit(selectedRow);
                            calculatedCS = cmwoSubmit.CheckSum();
                            if (calculatedCS.Equals(selectedRow[CSColName].ToString()))
                            {
                                Message message = new Message(Message.HEADER.CMWOSUBMIT, cmwoSubmit.ToString());
                                return "CM|" + message.ToString();
                            }
                            else
                            {
                                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:Common:LoadOutboxWO:Correct CS:" + calculatedCS);
                                Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadOutboxWO:WO {0} has corrupted.", selectedRow[IDColName].ToString()));
                                return string.Empty;
                            }
                        }
                        else if (type.Equals("PM"))
                        {
                            PMWOSubmit pmwoSubmit = new PMWOSubmit(selectedRow);
                            calculatedCS = pmwoSubmit.CheckSum();
                            if (calculatedCS.Equals(selectedRow[CSColName].ToString()))
                            {
                                Message message = new Message(Message.HEADER.PMWOSUBMIT, pmwoSubmit.ToString());
                                return "PM|" + message.ToString();
                            }
                            else
                            {
                                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, calculatedCS);
                                Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadOutboxWO:WO {0} has corrupted.", selectedRow[IDColName].ToString()));
                                return string.Empty;
                            }
                        }
                        else
                        {
                            Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadOutboxWO:Unknown WO type {0} for WO {1}.", type, id));
                            return string.Empty;
                        }
                    }
                    else
                    {
                        Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadOutboxWO:WO {0} is not inside the local storage.", id));
                        return string.Empty;
                    }
                }
                else
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:LoadOutboxWO:WO {0} is not inside the local storage.", id));
                    return string.Empty;
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:LoadOutboxWO:" + ex.Message);
                return string.Empty;
            }
        }

        /// <summary>
        /// Import the WOs from one from to another without any validation on the WO values.
        /// This is used to copy the WOs from BackupList.xml to OutboxList.xml when user logs in.
        /// </summary>
        /// <param name="fileSource">source file info</param>
        /// <param name="fileTarget">target file info</param>
        public static void ImportWORecords(FileInfo fileSource, FileInfo fileTarget)
        {
            DataSet dsSource = new DataSet();
            DataSet dsTarget = new DataSet();
            DataTable tableTarget = new DataTable();

            try
            {
                DirectoryInfo dirSource = fileSource.Directory;
                if (!dirSource.Exists)
                {
                    dsSource = null;
                    dsTarget = null;
                    tableTarget.Dispose();
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:ImportWORecords:{0} is not found.", dirSource.ToString()));
                    Directory.CreateDirectory(dirSource.ToString());
                    return;
                }

                if (!fileSource.Exists)
                {
                    dsSource = null;
                    dsTarget = null;
                    tableTarget.Dispose();
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:ImportWORecords:{0} is not found.", fileSource.ToString()));
                    return;
                }

                dsSource.ReadXml(fileSource.FullName);
                if (dsSource.Tables.Count == 0 || dsSource.Tables[0] == null || dsSource.Tables[0].Rows.Count == 0)
                {
                    fileSource.Delete();
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:ImportWORecords:Empty file {0}.", fileSource.ToString()));
                    return;
                }

                DirectoryInfo dirTarget = fileTarget.Directory;
                if (!dirTarget.Exists)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:ImportWORecords:{0} is not found.", dirTarget.ToString()));
                    Directory.CreateDirectory(dirTarget.ToString());
                }

                if (!fileTarget.Exists)
                {   //The OutboxList.xml may be created by SocketController constructer when the application starts
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("PDA:Common:ImportWORecords:{0} is not found.", fileTarget.ToString()));
                    dsTarget.DataSetName = "WOs";
                    tableTarget.TableName = "WOs";
                    tableTarget = dsSource.Tables[0].Clone();
                }
                else
                {
                    dsTarget.ReadXml(fileTarget.FullName);
                    if (dsTarget.Tables.Count > 0 && dsTarget.Tables[0] != null && dsTarget.Tables[0].Rows.Count > 0)
                    {
                        if (dsTarget.Tables[0].Columns.Count > dsSource.Tables[0].Columns.Count)
                            tableTarget = dsTarget.Tables[0].Clone();
                        else
                            tableTarget = dsSource.Tables[0].Clone();

                        foreach (DataRow row in dsTarget.Tables[0].Rows)
                        {
                            tableTarget.ImportRow(row);
                        }
                        dsTarget.Tables.Clear();
                    }
                    else
                    {
                        dsTarget.DataSetName = "WOs";
                        tableTarget.TableName = "WOs";
                        tableTarget = dsSource.Tables[0].Clone();
                    }
                }

                foreach (DataRow row in dsSource.Tables[0].Rows)
                {
                    tableTarget.ImportRow(row);
                }

                if (tableTarget.Rows != null && tableTarget.Rows.Count > 0)
                {
                    dsTarget.Tables.Add(tableTarget);
                    dsTarget.WriteXml(fileTarget.FullName);
                }
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:Common:ImportWORecords:WOs are successfully imported from {0} to {1}.", fileSource.Name, fileTarget.Name));
                fileSource.Delete();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:Common:ImportWORecords:" + ex.Message);
            }
            finally
            {
                dsSource = null;
                dsTarget = null;
                tableTarget.Dispose();
            }
        }
        #endregion XMLFile Operation
    }
}