using System;
using System.Collections.Generic;
using System.Text;

namespace BluebirdRFID
{
    class CD21 : CDLight
    {
        byte[] abyAppName;

        public CD21(ref RFIDReader clsRFReader)
            : base(ref clsRFReader)
        {
            abyAppName = new byte[16] { 0x31, 0x54, 0x49, 0x43, 0x2E, 0x49, 0x43, 0x41, 0xD6, 0x20, 0x08, 0x05, 0x91, 0x01, 0x00, 0x00 };
        }

        public bool CD21CommandFlow(uint dwCmdFlow)
        {

            bool bRet = false;
            byte[] abyCmdData = new byte[128];
            byte[] abyResData = new byte[128];

            switch (dwCmdFlow)
            {
                case 0: // Get answer to reset
                    if (DetectCard()
                        && GetATR())
                        bRet = true;
                    break;
                case 1: // Select application
                    if (DetectCard()
                        && base.SelectApplication(0x10, abyAppName))
                        bRet = true;
                    break;
                case 2: // Status
                    if (DetectCard()
                        && base.SelectApplication(0x10, abyAppName)
                        && this.Status())
                        bRet = true;
                    break;
                case 3: // Abort secure session
                    if (base.SAM_Open()
                        && base.DetectCard()
                        && base.SelectApplication(0x10, abyAppName)
                        && base.CopyBuf(m_abyResBuf, 28, abyCmdData, 0, m_abyResBuf[27])
                        && base.SAM_SelectDiversifier(m_abyResBuf[27], abyCmdData)
                        && base.SAM_GetChallenge(0x00, 0x04)
                        && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, m_abyResBuf[0])
                        && base.OpenSecureSession(0x81, 0x00, (byte)(m_abyResBuf[0] - 2), abyCmdData)
                        && this.AbortSecureSession(0x00, 0x00))
                        bRet = true;
                    break;
                case 4: // Read record stamped
                    if (DetectCard()
                        && base.SelectApplication(0x10, abyAppName)
                        && this.ReadRecordStamped(0x01, 0x44))
                        bRet = true;
                    break;
                case 5: // Reload EP
                    if (base.SAM_Open()
                       && base.DetectCard()
                       && base.SelectApplication(0x10, abyAppName)
                       && base.CopyBuf(m_abyResBuf, 28, abyCmdData, 0, m_abyResBuf[27])
                       && base.SAM_SelectDiversifier(m_abyResBuf[27], abyCmdData)
                       && this.GetEP(0x07, 0x21))
                    {
                        abyCmdData[0] = 0x7C;
                        abyCmdData[1] = 0x00;
                        abyCmdData[2] = 0x07;
                        abyCmdData[3] = 0x21;
                        base.CopyBuf(m_abyResBuf, 1, abyCmdData, 4, 35);    // GEP_DataOut
                        abyCmdData[39] = 0xB8;  // RFP_INS
                        abyCmdData[40] = 0x00;  // RFP_P1
                        abyCmdData[41] = 0x00;  // RFP_P2
                        abyCmdData[42] = 0x17;  // RFP_LC
                        abyCmdData[43] = 0x00;  // RFP_AleaL
                        base.CopyBuf(m_abyResBuf, 12, abyCmdData, 44, 5);   // REP_Data, Money Batch, EquipType
                        base.CopyBuf(m_abyResBuf, 20, abyCmdData, 49, 5);   // RFP_Amount, Time
                        abyCmdData[49] = 0x80;
                        abyCmdData[50] = 0x00;
                        abyCmdData[51] = 0x00;

                        if (this.SAM_EPLoad(0xFF, 0x36, abyCmdData)
                            && this.SAM_GetResponse(0x0B))
                        {
                            base.CopyBuf(abyCmdData, 0, abyResData, 0, 54);
                            abyCmdData[0] = m_abyResBuf[3]; // Challenge in[2]
                            base.CopyBuf(abyResData, 15, abyCmdData, 1, 5); // Date, RFU, KVC, RFU
                            abyCmdData[6] = 0x80;
                            abyCmdData[7] = 0x00;
                            abyCmdData[8] = 0x00;
                            base.CopyBuf(abyResData, 26, abyCmdData, 9, 6); // Time, SAM ID
                            base.CopyBuf(m_abyResBuf, 4, abyCmdData, 15, 8);    // SAM Transaction, Crypt Hi
                            if (this.ReloadEP(m_abyResBuf[1], m_abyResBuf[2], 0x17, abyCmdData, 0x03)
                                && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, 3)
                                && this.SAM_EPCheck(0x03, abyCmdData))
                                bRet = true;
                        }
                    }
                    break;
                case 6: // Debit EP
                    if (base.SAM_Open()
                       && base.DetectCard()
                       && base.SelectApplication(0x10, abyAppName)
                       && base.CopyBuf(m_abyResBuf, 28, abyCmdData, 0, m_abyResBuf[27])
                       && base.SAM_SelectDiversifier(m_abyResBuf[27], abyCmdData)
                       && this.GetEP(0x09, 0x1E))
                    {
                        abyCmdData[0] = 0x7C;
                        abyCmdData[1] = 0x00;
                        abyCmdData[2] = 0x09;
                        abyCmdData[3] = 0x1E;
                        base.CopyBuf(m_abyResBuf, 1, abyCmdData, 4, 35);    // GEP_Dataout
                        abyCmdData[36] = 0xBA;  // RFP_INS
                        abyCmdData[37] = 0x00;  // RFP_P1
                        abyCmdData[38] = 0x00;  // RFP_P2
                        abyCmdData[39] = 0x14;  // RFP_LC
                        abyCmdData[40] = 0x00;  // RFP_AleaL
                        abyCmdData[41] = 0x80;  // Amount
                        abyCmdData[42] = 0x00;
                        base.CopyBuf(m_abyResBuf, 14, abyCmdData, 43, 5);   // Time
                        if (this.SAM_EPPurchase(0xFF, 0x30, abyCmdData)
                            && this.SAM_GetResponse(0x0B))
                        {
                            base.CopyBuf(abyCmdData, 0, abyResData, 0, 0x30);
                            abyCmdData[0] = m_abyResBuf[3]; // Challenge in[2]
                            abyCmdData[1] = 0x80;   // Amount
                            abyCmdData[2] = 0x00;
                            base.CopyBuf(abyResData, 17, abyCmdData, 3, 9); // Date, RFU, KVC, RFU
                            base.CopyBuf(m_abyResBuf, 4, abyCmdData, 12, 8);    // SAM Transaction, Crypto Hi
                            if (this.DebitEP(m_abyResBuf[1], m_abyResBuf[2], 0x14, abyCmdData, 0x03)
                                && base.CopyBuf(m_abyResBuf, 1, abyCmdData, 0, 3)
                            && this.SAM_EPCheck(0x03, abyCmdData))
                                bRet = true;
                        }
                    }
                    break;
            }
            base.SAM_Close();
            return bRet;
        }

        public bool Status()
        {
            bool bRet = false;
            m_strMsg = "Status : ";
            m_abyCmdBuf[0] = 0x00;

            if (m_RFReader.SendCalypsoCmd(0x5C, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool AbortSecureSession(byte byP1, byte byP2)
        {
            bool bRet = false;
            m_strMsg = "Abort Secure Session : ";
            m_abyCmdBuf[0] = 0x03;
            m_abyCmdBuf[1] = byP1;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = 0x00;

            if (m_RFReader.SendCalypsoCmd(0x5E, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool ReadRecordStamped(byte byP1, byte byP2)
        {
            bool bRet = false;
            m_strMsg = "Read Record Stamped : ";
            m_abyCmdBuf[0] = 0x02;
            m_abyCmdBuf[1] = byP1;
            m_abyCmdBuf[2] = byP2;

            if (m_RFReader.SendCalypsoCmd(0x5D, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool GetEP(byte byP2, byte byLe)
        {
            bool bRet = false;
            m_strMsg = "Get EP : ";
            m_abyCmdBuf[0] = 0x03;
            m_abyCmdBuf[1] = 0x00;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLe;

            if (m_RFReader.SendCalypsoCmd(0x58, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool DebitEP(byte byP1, byte byP2, byte byLc, byte[] abyData, byte byLe)
        {
            bool bRet = false;
            m_strMsg = "Debit EP : ";
            m_abyCmdBuf[0] = (byte)(0x04 + byLc);
            m_abyCmdBuf[1] = byP1;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);
            m_abyCmdBuf[4 + byLc] = byLe;

            if (m_RFReader.SendCalypsoCmd(0x59, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool UndebitEP(byte byP1, byte byP2, byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "Undebit EP : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = byP1;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x5A, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool ReloadEP(byte byP1, byte byP2, byte byLc, byte[] abyData, byte byLe)
        {
            bool bRet = false;
            m_strMsg = "Reload EP : ";
            m_abyCmdBuf[0] = (byte)(0x04 + byLc);
            m_abyCmdBuf[1] = byP1;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);
            m_abyCmdBuf[4 + byLc] = byLe;

            if (m_RFReader.SendCalypsoCmd(0x5B, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        // SAM
        public bool SAM_EPLoad(byte byP2, byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "EP Load : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = 0x00;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x13, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SAM_EPPurchase(byte byP2, byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "EP Purchase : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = 0x00;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x14, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SAM_EPCancelPurchase(byte byP2, byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "EP Cancel Purchase : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = 0x00;
            m_abyCmdBuf[2] = byP2;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x11, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SAM_EPCheck(byte byLc, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "EP Check : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byLc);
            m_abyCmdBuf[1] = 0x00;
            m_abyCmdBuf[2] = 0x00;
            m_abyCmdBuf[3] = byLc;
            Array.Copy(abyData, 0, m_abyCmdBuf, 4, byLc);

            if (m_RFReader.SendCalypsoCmd(0x12, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }
    }
}
