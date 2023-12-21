// <copyright file="ReceivedDataPackets.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA
{
    using System;
    using System.Collections.Generic;
    using System.IO;
    using System.Text;
    using PDA.MessageTypes;
    using Share;

    /// <summary>
    /// Common class used to parse the message and trigger the corresponding events
    /// </summary>
    public class ReceivedDataPackets
    {
        private static PDALogin pdaLogin;
        
        /// <summary>
        /// First parse function after the message is received.
        /// The messages will be validation by checking the screen where the request was sent, and
        /// distributed into different screens for further process.
        /// The communication thread interfere with the UI thread here.
        /// </summary>
        /// <param name="msg">message received</param>
        public static void ParseMessage(string msg)
        {
            try
            {
                if (SocketController.ActiveScrnQueue.Count > 0)
                {
                    Common.ActiveScrn = SocketController.ActiveScrnQueue.Dequeue();
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ReceivedDataPackets:ParseMessage:Active screen:" + Common.ActiveScrn.ToString());
                }
                else
                {
                    Common.ActiveScrn = Common.Screen.UNKNOWN;
                    Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:ReceivedDataPackets:ParseMessage:No active screen in queue.");
                }

                Message message = new Message(msg);
                Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:ReceivedDataPackets:ParseMessage:" + message.Header.ToString());
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ReceivedDataPackets:ParseMessage:" + message.Content);
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ReceivedDataPackets:ParseMessage:" + message.CheckSum);

                switch (message.Header)
                {
                    case Message.HEADER.INTERNALMSG:
                        switch (Common.ActiveScrn)
                        {
                            case Common.Screen.CMWODETAILS:
                            case Common.Screen.PMWODETAILS:
                            case Common.Screen.WOSEARCH:
                                break;

                            case Common.Screen.LOGIN:
                                break;
                        }

                        break;

                    case Message.HEADER.SERVERACK:
                        {
                            ServerACK serverACK = new ServerACK();
                            serverACK = ServerACK.GetObj(message.Content);
                            switch (serverACK.MessageType)
                            {
                                case Message.HEADER.LOGOUTREQUEST:
                                    if (Common.ActiveScrn != Common.Screen.WOSEARCH)
                                        throw new Exception(string.Format("Invalid {0} at screen {1}.", message.Header.ToString(), Common.ActiveScrn.ToString()));
                                    else
                                        pdaLogin.Invoke(pdaLogin.LoginDataReceived, msg);
                                    break;

                                case Message.HEADER.CMWOSUBMIT:
                                case Message.HEADER.PMWOSUBMIT:
                                    if (Common.ActiveScrn == Common.Screen.CMWODETAILS || Common.ActiveScrn == Common.Screen.PMWODETAILS)
                                    {   // Successful submission of work order, starts the resending if the process has not started.
                                        pdaLogin.WOSelScrn.Invoke(pdaLogin.WOSelScrn.WODataReceived, msg);
                                        Common.SocketController.SendNextWO(false, false);
                                    }
                                    else if (Common.ActiveScrn == Common.Screen.BACKGROUND)
                                    {
                                        // Remove the sent work order and append another work order if there is any.
                                        Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:ReceivedDataPackets:ParseMessage:" + Shared.WOMsg20);
                                        Common.SocketController.SendNextWO(true, true);
                                    }
                                    else
                                        throw new Exception(string.Format("Invalid {0} at screen {1}.", message.Header.ToString(), Common.ActiveScrn.ToString()));
                                    break;
                            }
                        }

                        break;

                    case Message.HEADER.SERVERNACK:
                        {
                            ServerNACK serverNACK = new ServerNACK();
                            serverNACK = ServerNACK.GetObj(message.Content);
                            switch (serverNACK.MessageType)
                            {
                                case Message.HEADER.LOGOUTREQUEST:
                                    if (Common.ActiveScrn != Common.Screen.WOSEARCH)
                                        throw new Exception(string.Format("Invalid {0} at screen {1}.", message.Header.ToString(), Common.ActiveScrn.ToString()));
                                    else
                                        pdaLogin.Invoke(pdaLogin.LoginDataReceived, msg);
                                    break;

                                case Message.HEADER.CMWOSUBMIT:
                                case Message.HEADER.PMWOSUBMIT:
                                    if (Common.ActiveScrn == Common.Screen.CMWODETAILS || Common.ActiveScrn == Common.Screen.PMWODETAILS)
                                    {
                                        // Unsuccessful WO submission from UI, starts the resending if the process has not started.
                                        pdaLogin.WOSelScrn.Invoke(pdaLogin.WOSelScrn.WODataReceived, msg);
                                        Common.SocketController.SendNextWO(false, false);
                                    }
                                    else if (Common.ActiveScrn == Common.Screen.BACKGROUND)
                                    {
                                        // Skip the previous WO and append another record if there is any.
                                        Shared.PDALogger(Shared.LOGLEVEL.INFO, "PDA:ReceivedDataPackets:ParseMessage:" + Shared.WOMsg21);
                                        Common.SocketController.SendNextWO(true, false);
                                    }
                                    else
                                        throw new Exception(string.Format("Invalid {0} at screen {1}.", message.Header.ToString(), Common.ActiveScrn.ToString()));
                                    break;
                            }
                        }

                        break;

                    case Message.HEADER.LOGINSUCCESS:
                    case Message.HEADER.LOGINFAIL:
                    case Message.HEADER.LOGINFAIL1:
                    case Message.HEADER.LOGINFIAL2:
                        if (Common.ActiveScrn != Common.Screen.LOGIN)
                            throw new Exception(string.Format("Invalid {0} at screen {1}.", message.Header.ToString(), Common.ActiveScrn.ToString()));
                        else
                            pdaLogin.Invoke(pdaLogin.LoginDataReceived, msg);
                        break;

                    case Message.HEADER.SEARCHRESULT:
                    case Message.HEADER.CMWODETAILS:
                    case Message.HEADER.PMWODETAILS:
                        if (Common.ActiveScrn != Common.Screen.WOSEARCH)
                            throw new Exception(string.Format("Invalid {0} at screen {1}.", message.Header.ToString(), Common.ActiveScrn.ToString()));
                        else
                            pdaLogin.WOSelScrn.Invoke(pdaLogin.WOSelScrn.WODataReceived, msg);
                        break;

                    case Message.HEADER.CMWOSAVED:
                    case Message.HEADER.PMWOSAVED:
                        pdaLogin.WOSelScrn.Invoke(pdaLogin.WOSelScrn.WODataReceived, msg);
                        break;

                    case Message.HEADER.FILTERRESULT:
                        if (Common.ActiveScrn != Common.Screen.CMWODETAILS && Common.ActiveScrn != Common.Screen.PMWODETAILS)
                            throw new Exception(string.Format("Invalid {0} at screen {1}.", message.Header.ToString(), Common.ActiveScrn.ToString()));
                        else
                            pdaLogin.WOSelScrn.Invoke(pdaLogin.WOSelScrn.WODataReceived, msg);
                        break;
                        
                    case Message.HEADER.SESSIONTIMEOUT:
                        pdaLogin.Invoke(pdaLogin.LoginDataReceived, msg);
                        break;
                }

                switch (Common.ActiveScrn)
                {
                    case Common.Screen.BACKGROUND:
                        Common.SocketController.BGWaitForReplay = false;
                        break;

                    case Common.Screen.UNKNOWN:
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:ConnSocket:OnDataReceived:waiting screen:" + Common.Screen.UNKNOWN.ToString());
                        break;

                    default:
                        Common.UIWaitForReply = false;
                        break;
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:ReceivedDataPackets:ParseMessage:" + ex.Message);
            }
        }

        /// <summary>
        /// Pass the UI object to ReceiveDataPacket class to enable the communication thread invoking to UI thread.
        /// </summary>
        /// <param name="form">PDALogin object</param>
        public static void PassControl(PDALogin form)
        {
            pdaLogin = form;
        }
    }
}
