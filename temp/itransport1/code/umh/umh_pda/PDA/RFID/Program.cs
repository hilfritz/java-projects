// <copyright file="Program.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace RFID
{
    using System;
    using System.Collections.Generic;
    using System.IO;
    using System.Net;
    using System.Net.Sockets;
    using System.Text;
    using Share;

    public class Program
    {
        private static bool mbIsOpen = false;
        private static CBBAPI cbbAPI = new CBBAPI();
        private static byte tagType = (byte)'d';

        private static byte[] cmdBuf = new byte[312];
        private static byte[] respondBuf = new byte[312];

        private static byte[] rfidValue;

        public static void Main(string[] args)
        {
            log4net.Config.XmlConfigurator.Configure(new FileInfo(Shared.RFIDlogConfigPath));
            if (!OpenPort()) return;
            Scan();
            ClosePort();
            if (!Send(rfidValue)) return;
        }

        #region Common
        private static byte[] GetBuf(byte[] abyBuf, int nLength)
        {
            byte[] result = new byte[nLength];
            for (int i = 0; i < nLength; i++)
            {
                result[i] = abyBuf[i];
            }

            return result;
        }

        private static string GetString(byte[] bytes, int length)
        {
            string str = string.Empty;
            for (int i = 0; i < length; i++)
            {
                str += string.Format("{0:x}", bytes[i]) + " ";
            }

            return str;
        }
        #endregion Common

        #region RFID Scanning
        private static bool OpenPort()
        {
            try
            {
                if (!mbIsOpen)
                {
                    if (cbbAPI.OpenComm("COM5:", 1, 9600, 1) && cbbAPI.OpenReader(1, 0))
                    {
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "RFID:Program:OpenPort:Open RFID reader port successfully.");
                        mbIsOpen = true;
                        return true;
                    }
                    else
                    {
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "RFID:Program:OpenPort:Opening RFID reader port failed.");
                        return false;
                    }
                }
                else return true;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "RFID:Program:OpenPort:" + ex.Message);
                return false;
            }
        }

        private static bool ClosePort()
        {
            try
            {
                if (mbIsOpen)
                {
                    if (cbbAPI.CloseReader() && cbbAPI.CloseComm())
                    {
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "RFID:Program:ClosePort:Close RFID reader port successfully.");
                        mbIsOpen = false;
                        return true;
                    }
                    else
                    {
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "RFID:Program:ClosePort:Closing RFID reader port failed.");
                        return false;
                    }
                }
                else return true;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "RFID:Program:ClosePort:" + ex.Message);
                return false;
            }
        }

        private static bool Scan()
        {
            // Tag type 3: ISO15693
            // Scan request: Inventory request
            try
            {
                cmdBuf[0] = 0x00;

                if (cbbAPI.SendCommand("y", cmdBuf) && cbbAPI.GetData(respondBuf))
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "RFID:Program:Scan:Reset fields successfully.");
                }
                else
                {
                    throw new Exception("Resetting fields failed.");
                }

                cmdBuf[0] = 0x01;
                cmdBuf[1] = tagType;
                if (cbbAPI.SendCommand("o", cmdBuf) && cbbAPI.GetData(respondBuf))
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "RFID:Program:Scan:Set tag type successfully.");
                }
                else
                {
                    throw new Exception("Setting tag type failed.");
                }

                if (ChangeDataCodingMode(0x00) && InventoryRequest(0x01, 0x01, 0x00, 0x00, null))
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "RFID:Program:Scan:RFID reading completed.");
                }
                else
                    return false;

                return true;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "RFID:Program:Scan:" + ex.Message);
                return false;
            }
        }

        private static bool ChangeDataCodingMode(byte byMode)
        {
            try
            {
                bool bRet = false;
                cmdBuf[0] = 0x01;
                cmdBuf[1] = byMode;

                if (cbbAPI.SendCommand("changedata mode", cmdBuf) && cbbAPI.GetData(respondBuf)) bRet = true;

                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "RFID:Program:ChangeDataCodingMode:" + GetString(respondBuf, respondBuf[0] + 1));
                return bRet;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "RFID:Program:ChangeDataCodingMode:" + ex.Message);
                return false;
            }
        }

        private static bool InventoryRequest(byte bySlot, byte byAFIF, byte byAFIV, byte byMSKL, byte[] abyMSKV)
        {
            try
            {
                bool bRet = false;
                cmdBuf[0] = (byte)(4 + byMSKL);
                cmdBuf[1] = bySlot;
                cmdBuf[2] = byAFIF;
                cmdBuf[3] = byAFIV;
                cmdBuf[4] = byMSKL;

                if (byMSKL > 0) Array.Copy(abyMSKV, 0, cmdBuf, 5, 8);
                if (cbbAPI.SendCommand("inventory", cmdBuf) && cbbAPI.GetData(respondBuf)) bRet = true;

                rfidValue = GetBuf(respondBuf, respondBuf[0] + 1);
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "RFID:Program:InventoryRequest:" + GetString(respondBuf, respondBuf[0] + 1));
                return bRet;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "RFID:Program:InventoryRequest:" + ex.Message);
                return false;
            }
        }
        #endregion RFID Scanning

        #region Socket connection
        private static bool Send(byte[] bytes)
        {
            try
            {
                IPAddress ipAd = IPAddress.Parse("127.0.0.1");
                IPEndPoint remoteEndPoint = new IPEndPoint(ipAd, 5001);
                Socket clientSocket = new Socket(AddressFamily.InterNetwork, SocketType.Stream, ProtocolType.Tcp);
                clientSocket.Connect(remoteEndPoint);
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "RFID:Program:Send:Connected");

                clientSocket.Send(bytes);

                byte[] b = new byte[10];
                int len = clientSocket.Receive(b);

                string msg = GetString(b, len);
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "RFID:Program:Send:" + msg);

                if (b[0] == 0x6)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "RFID:Program:Send:ACK received.");
                    clientSocket.Close();
                }

                return true;
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "RFID:Program:Send:" + ex.Message);
                return false;
            }
        }
        #endregion Socket connection
    }
}
