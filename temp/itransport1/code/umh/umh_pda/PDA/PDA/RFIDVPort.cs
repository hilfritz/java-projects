// <copyright file="RFIDVPort.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA
{
    using System;
    using System.Collections.Generic;
    using System.Net;
    using System.Net.Sockets;
    using System.Text;
    using System.Threading;
    using Share;

    /// <summary>
    /// Virtual port of reading the RFID. RFIDVPort creates the socket receiving the message RFID reading application.
    /// Used when the RFID is scanned from a separate application.
    /// </summary>
    public class RFIDVPort
    {
        private static int port = 5001;
        private static IPAddress ipAd = IPAddress.Parse("127.0.0.1");    // Local IP address 
        private TcpListener myList = new TcpListener(ipAd, port);        // Local port
        private Socket serverSocket = null;
        private bool run = true;

        public RFIDVPort()
        {
            Thread vPort = new Thread(StartListen);
            vPort.Start();
        }

        public static event EventHandler OnRFIDScanned;

        public void ClosePort()
        {
            try
            {
                this.run = false;
                if (serverSocket != null) serverSocket = null;
                this.myList.Stop();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:RFIDVPort:ClosePort:" + ex.Message);
            }
        }

        public void RFIDReceived(byte[] bytes)
        {
            try
            {
                byte[] rfid = bytes;
                OnRFIDScanned.Invoke(rfid, EventArgs.Empty);

                string rfid_str = string.Empty;
                for (int i = 0; i < rfid.Length; i++)
                {
                    rfid_str += string.Format("{0:x}", rfid[i]) + " ";
                }

                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:RFIDIntf:RFIDReceived:" + rfid_str);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:RFIDIntf:RFIDReceived:" + ex.Message);
            }
        }

        private void StartListen()
        {
            try
            {
                #region Get Local IPAddress
                // Use the Pending method to poll the underlying socket instance for client connection requests.
                ////IPHostEntry ipHostInfo = Dns.GetHostEntry("localhost");
                ////IPAddress ipAddress = ipHostInfo.AddressList[1];
                ////for (int i = 0; i < ipHostInfo.AddressList.Length; i++)
                ////{
                ////    Shared.PDALogger(Shared.LOGLEVEL.DEBUG, ipHostInfo.AddressList[i].ToString());
                ////}
                #endregion Get Local IPAddress
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:RFIDVPort:StartListen:The server is running at port:" + port);
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:RFIDVPort:StartListen:The local End point is:" + myList.LocalEndpoint);
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:RFIDVPort:StartListen:IP address is:" + ((IPEndPoint)myList.LocalEndpoint).Address.ToString());
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:RFIDVPort:StartListen:Waiting for a connection...");

                while (run)
                {
                    this.myList.Start();
                    if (this.myList.Pending())
                    {
                        this.serverSocket = this.myList.AcceptSocket();
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:RFIDVPort:StartListen:Connection accepted from " + serverSocket.RemoteEndPoint);

                        byte[] bytes = new byte[100];
                        string msg = string.Empty;
                        int len = serverSocket.Receive(bytes);

                        msg = GetString(bytes, len);
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, msg);

                        this.SendACK();
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:RFIDVPort:StartListen:Sent Acknowledgement\n");
                        this.serverSocket.Close();
                        this.myList.Stop();

                        byte[] b = this.TrimBytes(bytes, len);

                        if (b.Length > 0 && !(b.Length == 1 && b[0] == 0xfb))
                        {
                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:RFIDVPort:StartListen:Tag detected.");
                            OnRFIDScanned.Invoke(b, EventArgs.Empty);
                        }
                        else
                            Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:RFIDVPort:StartListen:Not tag detected.");
                    }

                    Thread.Sleep(100);
                }
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:RFIDVPort:StartListen:" + ex.Message);
            }
        }

        private byte[] TrimBytes(byte[] input, int length)
        {
            // Ignore the first byte, which is indicating the length the message.
            byte[] output = new byte[length - 1];
            for (int i = 1; i < length; i++)
            {
                output[i - 1] = input[i];
            }

            return output;
        }

        private string GetString(byte[] input, int length)
        {
            string output = string.Empty;
            for (int i = 0; i < length; i++)
            {
                output += string.Format("{0:x} ", input[i]).ToUpper();
            }

            return output;
        }

        private void SendACK()
        {
            try
            {
                byte[] bytes = { 0x6 };
                this.serverSocket.Send(bytes);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:RFIDIntf:SendACK:" + ex.Message);
            }
        }
    }
}
