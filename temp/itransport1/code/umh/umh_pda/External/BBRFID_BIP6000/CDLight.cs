using System;
using System.Collections.Generic;
using System.Text;
using System.Collections;
using Bluebird.RFID;

namespace BluebirdRFID
{
    class CDLight : ISO14443
    {

        byte[] abyAppName;
        byte[] abyWriteData;
        byte[] abyIncData;

        USIM_PPS_T m_tEnvSet;
        byte[] m_abyPPS;

        public CDLight(ref RFIDReader clsRFReader)
            : base(ref clsRFReader)
        {
            abyAppName = new byte[8] { 0x31, 0x54, 0x49, 0x43, 0x2E, 0x49, 0x43, 0x41 };
            abyWriteData = new byte[29]{0x01, 0x02, 0x03, 0x04, 0x05, 0x06, 0x07, 0x08, 0x09, 0x00,
							            0x09, 0x08, 0x07, 0x06, 0x05, 0x04, 0x03, 0x02, 0x01, 0x00, 
                                      0x01, 0x02, 0x03, 0x04, 0x05, 0x06, 0x07, 0x08, 0x09};
            abyIncData = new byte[32]{	0x01, 0x01, 0x02, 0x03, 0x02, 0x04, 0x05, 0x06,	0x03, 0x07, 0x08, 0x09,	0x04, 0x08, 0x07, 0x06, 
                0x05, 0x05, 0x04, 0x03,	0x06, 0x02, 0x01, 0x00,	0x07, 0x01, 0x02, 0x03, 0x08, 0x04, 0x05, 0x06 };


            m_abyPPS = new byte[5] { 0x04, 0xff, 0x10, 0x18, 0xf7 };

            m_tEnvSet.Protocol = 0;
            m_tEnvSet.F = 372;
            m_tEnvSet.D = 12;
            m_tEnvSet.Clk = 3.58;
            m_tEnvSet.CWT = 0x19;
            m_tEnvSet.BWT = 0x17;
            m_tEnvSet.BGT = 0x04;
            m_tEnvSet.EGT = 0x00;
        }

        public bool DetectCard()
        {
            if (REQB(0x00, 0x01)
                && Attrib(m_abyUID, m_abyProtocol, 0x01, 0x00))
                return true;
            return false;
        }        

        public bool CDLightCommandFlow(uint dwCmdFlow)
        {

            bool bRet = false;
            byte[] abyCmdData = new byte[128];
            byte[] abyResData = new byte[128];

            switch (dwCmdFlow)
            {
                case 0:
                    if (DetectCard()
                        && GetATR())
                        bRet = true;
                    break;
                case 1: // Transaction : Append record
                    if (SAM_Open()
                        && this.DetectCard()
                        && this.SelectApplication(0x08, abyAppName)
                        && base.CopyBuf(m_abyResBuf, 20, abyCmdData, 0, m_abyResBuf[19])
                        && this.SAM_SelectDiversifier(m_abyResBuf[19], abyCmdData)
                        && this.SAM_GetChallenge(0x00, 0x04)
                        && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, m_abyResBuf[0])
                        && this.OpenSecureSession(0x8b, 0x40, (byte)(m_abyResBuf[0] - 2), abyCmdData))
                    {
                        abyCmdData[0] = 0x30;
                        abyCmdData[1] = m_abyResBuf[1];
                        base.CopyBuf(m_abyResBuf, 1, abyCmdData, 2, m_abyResBuf[0]);
                        if (this.SAM_DigestInit(0x00, 0xFF, (byte)(m_abyResBuf[0]), abyCmdData)
                            && this.AppendRecord(0x40, 0x1D, abyWriteData))
                        {
                            base.CopyBuf(m_abyCmdBuf, 1, abyCmdData, 0, m_abyCmdBuf[0]);
                            base.CopyBuf(m_abyResBuf, 0, abyResData, 0, m_abyResBuf[0] + 1);
                            if (this.SAM_DigestUpdate(0x46, m_abyCmdBuf[0], abyCmdData)
                                && base.CopyBuf(abyResData, 1, abyCmdData, 0, abyResData[0])
                                && this.SAM_DigestUpdate(0x00, abyResData[0], abyCmdData))
                            {
                                if (this.SAM_DigestClose(0x04)
                                    && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, m_abyResBuf[0] - 2)
                                    && this.CloseSecureSession(0x00, (byte)(m_abyResBuf[0] - 2), abyCmdData)
                                    && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, m_abyResBuf[0] - 2)
                                    && this.SAM_ExternalAuthenticate(0x00, (byte)(m_abyResBuf[0] - 2), abyCmdData)
                                    && this.ReadRecord(0x01, 0x40))
                                {
                                    bRet = true;
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 2: // Transaction : Update record
                    if (SAM_Open()
                        && this.DetectCard()
                        && this.SelectApplication(0x08, abyAppName)
                        && base.CopyBuf(m_abyResBuf, 20, abyCmdData, 0, m_abyResBuf[19])
                        && this.SAM_SelectDiversifier(m_abyResBuf[19], abyCmdData)
                        && this.SAM_GetChallenge(0x00, 0x04)
                        && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, m_abyResBuf[0])
                        && this.OpenSecureSession(0x8B, 0x40, (byte)(m_abyResBuf[0] - 2), abyCmdData))
                    {
                        abyCmdData[0] = 0x30;
                        abyCmdData[1] = m_abyResBuf[1];
                        base.CopyBuf(m_abyResBuf, 1, abyCmdData, 2, m_abyResBuf[0]);
                        if (this.SAM_DigestInit(0x00, 0xFF, (byte)(m_abyResBuf[0]), abyCmdData)
                            && this.UpdateRecord(0x01, 0x40, 0x1D, abyWriteData))
                        {
                            base.CopyBuf(m_abyCmdBuf, 1, abyCmdData, 0, m_abyCmdBuf[0]);
                            base.CopyBuf(m_abyResBuf, 0, abyResData, 0, m_abyResBuf[0] + 1);
                            if (this.SAM_DigestUpdate(0x50, m_abyCmdBuf[0], abyCmdData)
                                && base.CopyBuf(abyResData, 1, abyCmdData, 0, abyResData[0])
                                && this.SAM_DigestUpdate(0x00, abyResData[0], abyCmdData))
                            {
                                if (this.SAM_DigestClose(0x04)
                                    && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, m_abyResBuf[0] - 2)
                                    && this.CloseSecureSession(0x00, (byte)(m_abyResBuf[0] - 2), abyCmdData)
                                    && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, m_abyResBuf[0] - 2)
                                    && this.SAM_ExternalAuthenticate(0x00, (byte)(m_abyResBuf[0] - 2), abyCmdData)
                                    && this.ReadRecord(0x01, 0x40))
                                {
                                    bRet = true;
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 3: // Write record
                    if (this.SAM_Open()
                        && this.DetectCard()
                        && this.SelectApplication(0x08, abyAppName)
                        && base.CopyBuf(m_abyResBuf, 20, abyCmdData, 0, m_abyResBuf[19])
                        && this.SAM_SelectDiversifier(m_abyResBuf[19], abyCmdData)
                        && this.SAM_GetChallenge(0x00, 0x04)
                        && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, m_abyResBuf[0])
                        && this.OpenSecureSession(0x8B, 0x40, (byte)(m_abyResBuf[0] - 2), abyCmdData))
                    {
                        abyCmdData[0] = 0x30;
                        abyCmdData[1] = m_abyResBuf[1];
                        base.CopyBuf(m_abyResBuf, 1, abyCmdData, 2, m_abyResBuf[0]);
                        if (this.SAM_DigestInit(0x00, 0xFF, (byte)(m_abyResBuf[0]), abyCmdData)
                            && this.WriteRecord(0x01, 0x40, 0x1D, abyWriteData))
                        {
                            base.CopyBuf(m_abyCmdBuf, 1, abyCmdData, 0, m_abyCmdBuf[0]);
                            base.CopyBuf(m_abyResBuf, 0, abyResData, 0, m_abyResBuf[0] + 1);
                            if (this.SAM_DigestUpdate(0x52, m_abyCmdBuf[0], abyCmdData)
                                && base.CopyBuf(abyResData, 1, abyCmdData, 0, abyResData[0])
                                && this.SAM_DigestUpdate(0x00, abyResData[0], abyCmdData))
                            {
                                if (this.SAM_DigestClose(0x04)
                                    && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, m_abyResBuf[0] - 2)
                                    && this.CloseSecureSession(0x00, (byte)(m_abyResBuf[0] - 2), abyCmdData)
                                    && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, m_abyResBuf[0] - 2)
                                    && this.SAM_ExternalAuthenticate(0x00, (byte)(m_abyResBuf[0] - 2), abyCmdData)
                                    && this.ReadRecord(0x01, 0x40))
                                {
                                    bRet = true;
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 4: // Increase
                    if (this.SAM_Open()
                        && this.DetectCard()
                        && this.SelectApplication(0x08, abyAppName)
                        && base.CopyBuf(m_abyResBuf, 20, abyCmdData, 0, m_abyResBuf[19])
                        && this.SAM_SelectDiversifier(m_abyResBuf[19], abyCmdData)
                        && this.SAM_GetChallenge(0x00, 0x04)
                        && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, m_abyResBuf[0])
                        && this.OpenSecureSession(0x8A, 0x58, (byte)(m_abyResBuf[0] - 2), abyCmdData))
                    {
                        abyCmdData[0] = 0x27;
                        abyCmdData[1] = m_abyResBuf[1];
                        base.CopyBuf(m_abyResBuf, 1, abyCmdData, 2, m_abyResBuf[0]);
                        if (this.SAM_DigestInit(0x00, 0xFF, (byte)(m_abyResBuf[0]), abyCmdData)
                            && this.Increase(0x00, 0x58, 0x3, abyWriteData))
                        {
                            base.CopyBuf(m_abyCmdBuf, 1, abyCmdData, 0, m_abyCmdBuf[0]);
                            base.CopyBuf(m_abyResBuf, 0, abyResData, 0, m_abyResBuf[0] + 1);
                            if (this.SAM_DigestUpdate(0x49, m_abyCmdBuf[0], abyCmdData)
                                && base.CopyBuf(abyResData, 1, abyCmdData, 0, abyResData[0])
                                && this.SAM_DigestUpdate(0x00, abyResData[0], abyCmdData))
                            {
                                if (this.SAM_DigestClose(0x04)
                                    && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, m_abyResBuf[0] - 2)
                                    && this.CloseSecureSession(0x00, (byte)(m_abyResBuf[0] - 2), abyCmdData)
                                    && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, m_abyResBuf[0] - 2)
                                    && this.SAM_ExternalAuthenticate(0x00, (byte)(m_abyResBuf[0] - 2), abyCmdData)
                                    && this.ReadRecord(0x01, 0xC8))
                                {
                                    bRet = true;
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 5: // Increase multi
                    if (this.SAM_Open()
                        && this.DetectCard()
                        && this.SelectApplication(0x08, abyAppName)
                        && base.CopyBuf(m_abyResBuf, 20, abyCmdData, 0, m_abyResBuf[19])
                        && this.SAM_SelectDiversifier(m_abyResBuf[19], abyCmdData)
                        && this.SAM_GetChallenge(0x00, 0x04)
                        && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, m_abyResBuf[0])
                        && this.OpenSecureSession(0x8A, 0xC8, (byte)(m_abyResBuf[0] - 2), abyCmdData))
                    {
                        abyCmdData[0] = 0x27;
                        abyCmdData[1] = m_abyResBuf[1];
                        base.CopyBuf(m_abyResBuf, 1, abyCmdData, 2, m_abyResBuf[0]);
                        if (this.SAM_DigestInit(0x00, 0xFF, (byte)(m_abyResBuf[0]), abyCmdData)
                            && this.IncreaseMulti(0xC8, 0x1C, abyIncData))
                        {
                            base.CopyBuf(m_abyCmdBuf, 1, abyCmdData, 0, m_abyCmdBuf[0]);
                            base.CopyBuf(m_abyResBuf, 0, abyResData, 0, m_abyResBuf[0] + 1);
                            if (this.SAM_DigestUpdate(0x4A, m_abyCmdBuf[0], abyCmdData)
                                && base.CopyBuf(abyResData, 1, abyCmdData, 0, abyResData[0])
                                && this.SAM_DigestUpdate(0x00, abyResData[0], abyCmdData))
                            {
                                if (this.SAM_DigestClose(0x04)
                                    && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, m_abyResBuf[0] - 2)
                                    && this.CloseSecureSession(0x00, (byte)(m_abyResBuf[0] - 2), abyCmdData)
                                    && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, m_abyResBuf[0] - 2)
                                    && this.SAM_ExternalAuthenticate(0x00, (byte)(m_abyResBuf[0] - 2), abyCmdData)
                                    && this.ReadRecord(0x01, 0xC8))
                                {
                                    bRet = true;
                                    break;
                                }
                            }
                        }
                    }
                    break;
            }
            this.SAM_Close();

            return bRet;

        }

        public bool GetATR()
        {
            bool bRet = false;
            m_strMsg = "Get ATR : ";
            m_abyCmdBuf[0] = 0x03;
            m_abyCmdBuf[1] = 0x00;
            m_abyCmdBuf[2] = 0x00;
            m_abyCmdBuf[3] = 0x00;

            if (m_RFReader.SendCalypsoCmd(0x40, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SelectApplication(byte byLc, byte[] pbyName)
        {
            bool bRet = false;
            m_strMsg = "Select Application : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = 0x04;
            m_abyCmdBuf[2] = 0x00;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(pbyName, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x42, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SelectFile(byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "Select File : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = 0x08;
            m_abyCmdBuf[2] = 0x00;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x43, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool AppendRecord(byte byP2, byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "Append Record : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = 0x00;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x46, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool Increase(byte byP1, byte byP2, byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "Increase : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = byP1;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x49, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool ReadRecord(byte byP1, byte byP2)
        {
            bool bRet = false;
            m_strMsg = "Read Record : ";
            m_abyCmdBuf[0] = 0x02;
            m_abyCmdBuf[1] = byP1;
            m_abyCmdBuf[2] = byP2;

            if (m_RFReader.SendCalypsoCmd(0x4C, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool UpdateRecord(byte byP1, byte byP2, byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "Update Record : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = byP1;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x50, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool WriteRecord(byte byP1, byte byP2, byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "Write Record : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = byP1;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x52, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool OpenSecureSession(byte byP1, byte byP2, byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "Open Secure Session : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = byP1;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x53, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool CloseSecureSession(byte byP1, byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "Close Secure Session : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = byP1;
            m_abyCmdBuf[2] = 0x00;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x54, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool GetChallenge()
        {
            bool bRet = false;
            m_strMsg = "Get Challenge : ";
            m_abyCmdBuf[0] = 0x03;
            m_abyCmdBuf[1] = 0x00;
            m_abyCmdBuf[2] = 0x00;
            m_abyCmdBuf[3] = 0x08;

            if (m_RFReader.SendCalypsoCmd(0x55, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool IncreaseMulti(byte byP2, byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "Close Secure Session : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = 0x00;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x4A, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }


        // Open IC COM port and power on ( ASK CSAM Card )
        public bool SAM_Open()
        {
            byte bySAMOnOff = 1;    

            m_strMsg = "SAM Open";
                       
            if (m_RFReader.OpenSAMComm(bySAMOnOff, ref m_tEnvSet, m_abyPPS, m_abyResBuf))
            {
                m_strMsg += "....success\r\n";
                return true;
            }
            m_strMsg += "....fail\r\n";
            return false;
        }

        public bool SAM_Close()
        {
            byte bySAMOnOff = 1;

            if (m_RFReader.OpenSAMComm(bySAMOnOff, ref m_tEnvSet, m_abyPPS, m_abyResBuf))
            {
                m_strMsg += "....success\r\n";
                return true;
            }
            m_strMsg += "....fail\r\n";
            return false;
        }

        public bool SAM_GetResponse(byte byLe)
        {
            bool bRet = false;
            m_strMsg = "Get Response : ";
            m_abyCmdBuf[0] = 0x03;
            m_abyCmdBuf[1] = 0x00;
            m_abyCmdBuf[2] = 0x00;
            m_abyCmdBuf[3] = byLe;

            if (m_RFReader.SendCalypsoCmd(0x17, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SAM_SelectDiversifier(byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "Select Diversifier : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = 0x00;
            m_abyCmdBuf[2] = 0x00;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x1D, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SAM_GetChallenge(byte byP2, byte byLe)
        {
            bool bRet = false;
            m_strMsg = "Get Challenge : ";
            m_abyCmdBuf[0] = 0x03;
            m_abyCmdBuf[1] = 0x00;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLe;

            if (m_RFReader.SendCalypsoCmd(0x16, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SAM_DigestInit(byte byP1, byte byP2, byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "Digest Init : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = byP1;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x0F, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SAM_DigestUpdate(byte byMode, byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "Digest Update : ";
            m_abyCmdBuf[0] = (byte)(0x04 + byLc);
            m_abyCmdBuf[1] = byMode;
            m_abyCmdBuf[2] = 0x00;
            m_abyCmdBuf[3] = 0x00;
            m_abyCmdBuf[4] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 5, byLc);

            if (m_RFReader.SendCalypsoCmd(0x10, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SAM_DigestClose(byte byLe)
        {
            bool bRet = false;
            m_strMsg = "Digest Close : ";
            m_abyCmdBuf[0] = 0x03;
            m_abyCmdBuf[1] = 0x00;
            m_abyCmdBuf[2] = 0x00;
            m_abyCmdBuf[3] = byLe;

            if (m_RFReader.SendCalypsoCmd(0x0E, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SAM_ExternalAuthenticate(byte byP2, byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "External Authenticate : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = 0x00;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x15, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SAM_GiveRandom(byte byP1, byte byP2, byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "Give Random : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = byP1;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x18, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }





























    }
}
