using System;
using System.Collections.Generic;
using System.Text;

namespace BluebirdRFID
{
    class ISO15693
    {
        protected RFIDReader m_RFReader;
        protected byte[] m_abyCmdBuf;
        protected byte[] m_abyResBuf;
        protected byte[] m_abyUID;

        protected String m_strMsg;
        protected byte[] abyWriteData;
        protected byte[] abyWriteMultiData;
        
        public ISO15693(ref RFIDReader RFReader)
        {
            m_RFReader  = RFReader;
            m_abyCmdBuf = new byte[312];
            m_abyResBuf = new byte[312];
            m_abyUID = new byte[16];
            m_strMsg    = null;

            abyWriteData = new byte[4]{0x11, 0x22, 0x33, 0x44};
            abyWriteMultiData = new byte[8] { 0x55, 0x66, 0x77, 0x88, 0x99, 0xAA, 0xBB, 0xCC };
        }
        
        public bool CopyBuf(byte[] abySource, int nSourceIndex, byte[] abyDest, int nDestIndex, int nLen)
        {
            Array.Copy(abySource, nSourceIndex, abyDest, nDestIndex, nLen);
            return true;
        }

        public String BufToString(byte[] abyBuf, int nLength)
        {
            String str = "";
            if (abyBuf[0] < 0x10)
            {
                str += str += String.Format("0{0:x}\r\n", abyBuf[0]);
            }

            for (int i = 1; i < nLength; i++)
            {
                if (abyBuf[i] < 0x10)
                {
                    str += String.Format("0{0:x}", abyBuf[i]);
                }
                else
                {
                    str += String.Format("{0:x}", abyBuf[i]);
                }
            }
            return str.ToUpper();
        }

        public bool CommandFlow(uint dwCmdFlow)
        {
            bool bRet = false;
            switch (dwCmdFlow)
            {
                case 0: // Inventory request
                    if(this.ChangeDataCodingMode(0x00)
                        && this.InventoryRequest(0x01, 0x01, 0x00, 0x00, null))
                        bRet = true;
                    break;
                case 1: // Get system information request
                    if (this.ChangeDataCodingMode(0x00)
                        && this.InventoryRequest(0x01, 0x01, 0x00, 0x00, null)
                        && this.CopyBuf(m_abyResBuf, 4, m_abyUID, 0, 8)
                        && this.GetSystemInfoReqeust(0x00, m_abyUID))
                        bRet = true;
                    break;
                case 2: // Get multiple block securiry status request
                    if (this.ChangeDataCodingMode(0x00)
                        && this.InventoryRequest(0x01, 0x01, 0x00, 0x00, null)
                        && this.CopyBuf(m_abyResBuf, 4, m_abyUID, 0, 8)
                        && this.GetMultiBlockSecurityStatusRequest(0x00, 0x00, 0x1C, m_abyUID))
                        bRet = true;
                    break;
                case 3: // Quiet/Select/Ready request
                    if (this.ChangeDataCodingMode(0x00)
                       && this.InventoryRequest(0x01, 0x01, 0x00, 0x00, null)
                       && this.CopyBuf(m_abyResBuf, 4, m_abyUID, 0, 8)
                       && this.StayQuietRequest(m_abyUID)
                       && this.ResetToReadyRequest(0x00, m_abyUID))
                        bRet = true;
                    break;
                case 4: // Read/Write single block reqeust
                    if (this.ChangeDataCodingMode(0x00)
                       && this.InventoryRequest(0x01, 0x01, 0x00, 0x00, null)
                       && this.CopyBuf(m_abyResBuf, 4, m_abyUID, 0, 8)
                       && this.WriteSingleBlock(0x00, 0x00, 0x02, abyWriteData, m_abyUID)
                       && this.ReadSingleBlock(0x00, 0x00, 0x02, m_abyUID))
                        bRet = true;
                    break;
                case 5: // Read/Write multiple block request
                    if (this.ChangeDataCodingMode(0x00)
                       && this.InventoryRequest(0x01, 0x01, 0x00, 0x00, null)
                       && this.CopyBuf(m_abyResBuf, 4, m_abyUID, 0, 8)
                       && this.WriteMultiBlockRequest(0x00, 0x00, 0x02, 0x02, 8, abyWriteMultiData, m_abyUID)
                       && this.ReadMultiBlockRequest(0x00, 0x00, 0x02, 0x02, m_abyUID))
                        bRet = true;
                    break;
                case 6: // Write AFI, DSFID value
                    if (this.ChangeDataCodingMode(0x00)
                       && this.InventoryRequest(0x01, 0x01, 0x00, 0x00, null)
                       && this.CopyBuf(m_abyResBuf, 4, m_abyUID, 0, 8)
                       && this.WriteAFI(0x00, 0x00, 0x01, m_abyUID)
                       && this.WriteAFI(0x00, 0x00, 0x00, m_abyUID)
                        && this.WriteDSFIDRequest(0x00, 0x00, 0x01, m_abyUID)
                        && this.WriteDSFIDRequest(0x00, 0x00, 0x00, m_abyUID))
                        bRet = true;
                    break;
            };
            return bRet;
        }


        public bool ChangeDataCodingMode(byte byMode)
        {
            bool bRet = false;
            m_strMsg = "Change data coding mode : ";
            m_abyCmdBuf[0] = 0x01;
            m_abyCmdBuf[1] = byMode;

            if (m_RFReader.SendCommand("changedata mode", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool InventoryRequest(byte bySlot, byte byAFIF, byte byAFIV, byte byMSKL, byte[] abyMSKV)
        {
            bool bRet = false;
            m_strMsg = "Inventory request : ";
            m_abyCmdBuf[0] = (byte)(4 + byMSKL);
            m_abyCmdBuf[1] = bySlot;
            m_abyCmdBuf[2] = byAFIF;
            m_abyCmdBuf[3] = byAFIV;
            m_abyCmdBuf[4] = byMSKL;
            if (byMSKL > 0)
                this.CopyBuf(abyMSKV, 0, m_abyCmdBuf, 5, 8);

            if (m_RFReader.SendCommand("inventory", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg, true);
            return bRet;
        }

        public bool StayQuietRequest(byte[] abyUID)
        {
            bool bRet = false;
            m_strMsg = "Stay quiet request : ";
            m_abyCmdBuf[0] = 0x08;
            this.CopyBuf(abyUID, 0, m_abyCmdBuf, 1, 8);

            if (m_RFReader.SendCommand("quiet request", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool ResetToReadyRequest(byte byMode, byte[] abyUID)
        {
            bool bRet = false;
            m_strMsg = "Reset to ready request : ";
            m_abyCmdBuf[0] = 0x1;
            m_abyCmdBuf[1] = byMode;
            if (byMode == 0x00)
            {
                m_abyCmdBuf[0] += 8;
                this.CopyBuf(abyUID, 0, m_abyCmdBuf, 2, 8);
            }

            if (m_RFReader.SendCommand("ready request", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SelectRequest(byte[] abyUID)
        {
            bool bRet = false;
            m_strMsg = "Select request : ";
            m_abyCmdBuf[0] = 0x1;
            m_abyCmdBuf[0] = 0x08;
            this.CopyBuf(abyUID, 0, m_abyCmdBuf, 1, 8);

            if (m_RFReader.SendCommand("select request", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool ReadSingleBlock(byte byMode, byte bySEC, byte byBNUM, byte[] abyUID)
        {
            bool bRet = false;
            m_strMsg = "Read single block : ";
            m_abyCmdBuf[0] = 0x03;
            m_abyCmdBuf[1] = byMode;
            m_abyCmdBuf[2] = bySEC;
            m_abyCmdBuf[3] = byBNUM;

            if (byMode == 0x00)
            {
                m_abyCmdBuf[0] += 8;
                this.CopyBuf(abyUID, 0, m_abyCmdBuf, 4, 8);
            }

            if (m_RFReader.SendCommand("readsingle block", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool WriteSingleBlock(byte byMode, byte byRESP, byte byBNUM, byte[] abyData, byte[] abyUID)
        {
            bool bRet = false;
            m_strMsg = "Write single block : ";
            m_abyCmdBuf[0] = 0x07;
            m_abyCmdBuf[1] = byMode;
            m_abyCmdBuf[2] = byRESP;
            m_abyCmdBuf[3] = byBNUM;
            this.CopyBuf(abyData, 0, m_abyCmdBuf, 4, 4);

            if (byMode == 0x00)
            {
                m_abyCmdBuf[0] += 8;
                this.CopyBuf(abyUID, 0, m_abyCmdBuf, 8, 8);
            }

            if (m_RFReader.SendCommand("writesingle block", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool LockBlockRequest(byte byMode, byte byRESP, byte byBNUM, byte[] abyUID)
        {
            bool bRet = false;
            m_strMsg = "Lock block request : ";
            m_abyCmdBuf[0] = 0x03;
            m_abyCmdBuf[1] = byMode;
            m_abyCmdBuf[2] = byRESP;
            m_abyCmdBuf[3] = byBNUM;
            if (byMode == 0x00)
            {
                m_abyCmdBuf[0] += 8;
                this.CopyBuf(abyUID, 0, m_abyCmdBuf, 4, 8);
            }

            if (m_RFReader.SendCommand("lock block", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool GetSystemInfoReqeust(byte byMode, byte[] abyUID)
        {
            bool bRet = false;
            m_strMsg = "Get system info request : ";
            m_abyCmdBuf[0] = 0x01;
            m_abyCmdBuf[1] = byMode;
            if (byMode == 0x00)
            {
                m_abyCmdBuf[0] += 8;
                this.CopyBuf(abyUID, 0, m_abyCmdBuf, 2, 8);
            }

            if (m_RFReader.SendCommand("getsystem info", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool ReadMultiBlockRequest(byte byMode, byte bySEC, byte byBNUM, byte byBCNT, byte[] abyUID)
        {
            bool bRet = false;
            m_strMsg = "Read multi block request : ";
            m_abyCmdBuf[0] = 0x04;
            m_abyCmdBuf[1] = byMode;
            m_abyCmdBuf[2] = bySEC;
            m_abyCmdBuf[3] = byBNUM;
            m_abyCmdBuf[4] = byBCNT;
            if (byMode == 0x00)
            {
                m_abyCmdBuf[0] += 8;
                this.CopyBuf(abyUID, 0, m_abyCmdBuf, 5, 8);
            }

            if (m_RFReader.SendCommand("readmulti block", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool WriteMultiBlockRequest(byte byMode, byte byRESP, byte byBNUM, byte byBCNT, 
            byte byDataLen, byte[] abyData, byte[] abyUID)
        {
            bool bRet = false;
            m_strMsg = "Write multi block request : ";
            m_abyCmdBuf[0] = (byte)(0x04 + byDataLen);
            m_abyCmdBuf[1] = byMode;
            m_abyCmdBuf[2] = byRESP;
            m_abyCmdBuf[3] = byBNUM;
            m_abyCmdBuf[4] = byBCNT;
            this.CopyBuf(abyData, 0, m_abyCmdBuf, 5, byDataLen);
            
            if (byMode == 0x00)
            {
                m_abyCmdBuf[0] += 8;
                this.CopyBuf(abyUID, 0, m_abyCmdBuf, (5+byDataLen), 8);
            }

            if (m_RFReader.SendCommand("writemulti block", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool WriteAFI(byte byMode, byte byRESP, byte byAFIV, byte[] abyUID)
        {
            bool bRet = false;
            m_strMsg = "Write AFI : ";
            m_abyCmdBuf[0] = 0x03;
            m_abyCmdBuf[1] = byMode;
            m_abyCmdBuf[2] = byRESP;
            m_abyCmdBuf[3] = byAFIV;
           
            if (byMode == 0x00)
            {
                m_abyCmdBuf[0] += 8;
                this.CopyBuf(abyUID, 0, m_abyCmdBuf, 4, 8);
            }

            if (m_RFReader.SendCommand("write afi", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool LockAFIRequest(byte byMode, byte byRESP, byte[] abyUID)
        {
            bool bRet = false;
            m_strMsg = "Lock AFI request : ";
            m_abyCmdBuf[0] = 0x02;
            m_abyCmdBuf[1] = byMode;
            m_abyCmdBuf[2] = byRESP;
            

            if (byMode == 0x00)
            {
                m_abyCmdBuf[0] += 8;
                this.CopyBuf(abyUID, 0, m_abyCmdBuf, 3, 8);
            }

            if (m_RFReader.SendCommand("lock afi", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool WriteDSFIDRequest(byte byMode, byte byRESP, byte byDSFID, byte[] abyUID)
        {
            bool bRet = false;
            m_strMsg = "Write DSFID request : ";
            m_abyCmdBuf[0] = 0x03;
            m_abyCmdBuf[1] = byMode;
            m_abyCmdBuf[2] = byRESP;
            m_abyCmdBuf[3] = byDSFID;

            if (byMode == 0x00)
            {
                m_abyCmdBuf[0] += 8;
                this.CopyBuf(abyUID, 0, m_abyCmdBuf, 4, 8);
            }

            if (m_RFReader.SendCommand("write dsfid", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool LockDSFIDRequest(byte byMode, byte byRESP, byte[] abyUID)
        {
            bool bRet = false;
            m_strMsg = "Lock DSFID request : ";
            m_abyCmdBuf[0] = 0x02;
            m_abyCmdBuf[1] = byMode;
            m_abyCmdBuf[2] = byRESP;

            if (byMode == 0x00)
            {
                m_abyCmdBuf[0] += 8;
                this.CopyBuf(abyUID, 0, m_abyCmdBuf, 3, 8);
            }

            if (m_RFReader.SendCommand("lock dsfid", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool GetMultiBlockSecurityStatusRequest(byte byMode, byte byBNUM, byte byBCNT, byte[] abyUID)
        {
            bool bRet = false;
            m_strMsg = "Get multi block secure status request : ";
            m_abyCmdBuf[0] = 0x03;
            m_abyCmdBuf[1] = byMode;
            m_abyCmdBuf[2] = byBNUM;
            m_abyCmdBuf[3] = byBCNT;

            if (byMode == 0x00)
            {
                m_abyCmdBuf[0] += 8;
                this.CopyBuf(abyUID, 0, m_abyCmdBuf, 4, 8);
            }

            if (m_RFReader.SendCommand("get bss", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        
    }
}
