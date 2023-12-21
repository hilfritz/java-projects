using System;
using System.Collections.Generic;
using System.Text;
using Bluebird.RFID;

namespace BluebirdRFID
{    
    class ISO14443
    {
        protected RFIDReader m_RFReader;
        protected byte[] m_abyCmdBuf;
        protected byte[] m_abyResBuf;
        protected byte[] m_abyUID;
        protected byte[] m_abyProtocol;

        protected String m_strMsg;
        
        public ISO14443(ref RFIDReader RFReader)
        {
            m_RFReader  = RFReader;
            m_abyCmdBuf = new byte[312];
            m_abyResBuf = new byte[312];
            m_abyUID = new byte[16];
            m_abyProtocol = new byte[8];
            m_strMsg    = null;
        }

        public bool CopyBuf(byte[] abySource, int nSourceIndex, byte[] abyDest, int nDestIndex, int nLen)
        {
            Array.Copy(abySource, nSourceIndex, abyDest, nDestIndex, nLen);
            return true;
        }

        public String BufToString(byte[] abyBuf, int nLength)
        {
            String str = "";
            for (int i = 0; i < nLength; i++)
            {
                str += String.Format("0x{0:x} ", abyBuf[i]);
            }
            str += "\r\n";
            return str;
        }

        public bool CommandFlow(uint dwCmdFlow)
        {
            bool bRet = false;
            
            switch (dwCmdFlow)
            {
                case 0: // REQA
                    if (REQA())
                        bRet = true;
                    break;
                case 1: // Multilist
                    if (REQA()
                        && Multilist())
                        bRet = true;
                    break;
                case 2: // Halt A
                    if (REQA()
                        && Multilist()
                        && HaltA())
                        bRet = true;
                    break;
                case 3: // Select
                    if (REQA()
                        && Multilist()
                        && Select(m_abyResBuf))
                        bRet = true;
                    break;
                case 4: // RATS
                    if (REQA()
                        && Multilist()
                        && RATS(0x01))
                        bRet = true;
                    break;
                case 5:	// HighSpeedSelect
                    if (REQA()
                        && HighSpeedSelect(0x14))
                        bRet = true;
                    break;
                case 6:	// PPSR
                    if (REQA()
                        && Multilist()
                        && RATS(0x01)
                        && PPSR(0x01, 0x14))
                        bRet = true;
                    break;
                case 7:	// REQB
                    if (REQB(0x00, 0x01))
                        bRet = true;
                    break;
                case 8:	// Halt B
                    if (REQB(0x00, 0x01)
                        && HaltB(m_abyUID))
                        bRet = true;
                    break;
                case 9:	// Attrib
                    if (REQB(0x00, 0x01)
                        && Attrib(m_abyUID, m_abyProtocol, 0x01, 0x00))
                        bRet = true;
                    break;
                case 10: // DeSelect (B)
                    if (REQB(0x00, 0x01)
                        && Attrib(m_abyUID, m_abyProtocol, 0x01, 0x00)
                        && DeSelect(0x01))
                        bRet = true;
                    break;
            }
            return bRet;
        }

        public String BuftoString(byte[] abyBuf, int nLength)
        {
            String strResult = null;
            String strTemp   = null;

            for (int i = 0; i < nLength; i++)
            {
                strTemp = "0x" + abyBuf[i];
                strResult.Insert(i * 5, strTemp);
            }

            return strResult;
        }

        // ISO 14443 A
        public bool REQA()
        {
            bool bRet = false;
            m_strMsg = "iso reqa : ";
            m_abyCmdBuf[0] = 0;
            if (m_RFReader.SendCommand("iso reqa", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;
            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool Multilist()
        {
            int i;
            bool bRet = false;
            byte[] abyTemp = new byte[256];

            m_strMsg = "multilist : ";
            m_abyCmdBuf[0] = 0;
            if (!m_RFReader.SendCommand("multilist", m_abyCmdBuf))
                return false;

            for (i = 0; i < 2; i++)
            {
                m_RFReader.GetData(abyTemp);
                if (abyTemp[0] < 4)
                    break;

                Array.Copy(abyTemp, m_abyResBuf, abyTemp[0] + 1);
            }
            if (i > 0)
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool HaltA()
        {
            bool bRet = false;
            m_strMsg = "iso hlta : ";
            m_abyCmdBuf[0] = 0;
            if (m_RFReader.SendCommand("iso hlta", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;
            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool Select(byte[] abyUID)
        {
            bool bRet = false;
            m_strMsg = "select : ";
            m_abyCmdBuf[0] = abyUID[0];
            Array.Copy(abyUID, 1, m_abyCmdBuf, 1, abyUID[0]);
            if (m_RFReader.SendCommand("select", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;
            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool RATS(byte byCID)
        {
            bool bRet = false;
            m_strMsg = "iso rats : ";
            m_abyCmdBuf[0] = 0x01;
            m_abyCmdBuf[1] = byCID;
            if (m_RFReader.SendCommand("iso rats", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;
            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool PPSR(byte byCID, byte byDsiDsr)
        {
            bool bRet = false;
            m_strMsg = "PPSR : ";
            m_abyCmdBuf[0] = 0x02;
            m_abyCmdBuf[1] = byCID;
            m_abyCmdBuf[2] = byDsiDsr;
            if (m_RFReader.SendCommand("PPSR", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;
            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool HighSpeedSelect(byte byDsiDsr)
        {
            bool bRet = false;
            m_strMsg = "h : ";
            m_abyCmdBuf[0] = 0x01;
            m_abyCmdBuf[1] = byDsiDsr;
            if (m_RFReader.SendCommand("h", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;
            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool REQB(byte byAFI, byte byNBSLOT)
        {
            bool bRet = false;
            m_strMsg = "iso reqb : ";
            m_abyCmdBuf[0] = 0x02;
            m_abyCmdBuf[1] = byAFI;
            m_abyCmdBuf[2] = byNBSLOT;
            if (m_RFReader.SendCommand("iso reqb", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
            {
                Array.Copy(m_abyResBuf, 2, m_abyUID, 0, 4);
                Array.Copy(m_abyResBuf, 10, m_abyProtocol, 0, 3);
                bRet = true;
            }
            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SlotMarker(byte bySLOTNB)
        {
            bool bRet = false;
            m_strMsg = "iso slotmarker : ";
            m_abyCmdBuf[0] = 0x01;
            m_abyCmdBuf[1] = bySLOTNB;
            if (m_RFReader.SendCommand("iso slotmarker", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;
            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool HaltB(byte[] abyUID)
        {
            bool bRet = false;
            m_strMsg = "iso hltb : ";
            m_abyCmdBuf[0] = 0x04;
            Array.Copy(abyUID, 0, m_abyCmdBuf, 1, 4);
            if (m_RFReader.SendCommand("iso hltb", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;
            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool Attrib(byte[] abyUID, byte[] abyProtocol, byte byCID, byte byBitRate)
        {
            bool bRet = false;
            m_strMsg = "iso attrib : ";
            m_abyCmdBuf[0] = 0x09;
            Array.Copy(abyUID, 0, m_abyCmdBuf, 1, 4);
            Array.Copy(abyProtocol, 0, m_abyCmdBuf, 5, 3);
            m_abyCmdBuf[8] = byCID;
            m_abyCmdBuf[9] = byBitRate;
            if (m_RFReader.SendCommand("iso attrib", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
            {
                
                bRet = true;
            }
            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool DeSelect(byte byCID)
        {
            bool bRet = false;
            m_strMsg = "deselect : ";
            m_abyCmdBuf[0] = 0x01;
            m_abyCmdBuf[1] = byCID;
            if (m_RFReader.SendCommand("deselect", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;
            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool ExchangeAPDU(byte byLen, byte[] abyCardCmd)
        {
            bool bRet = false;
            m_strMsg = "iso hltb : ";
            m_abyCmdBuf[0] = byLen;
            Array.Copy(abyCardCmd, 0, m_abyCmdBuf, 1, byLen);
            if (m_RFReader.SendCommand("iso hltb", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;
            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }
    }
}
