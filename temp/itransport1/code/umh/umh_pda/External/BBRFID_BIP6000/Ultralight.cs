using System;
using System.Collections.Generic;
using System.Text;

namespace BluebirdRFID
{
    class Ultralight : ISO14443
    {
        byte[] abyWriteDataA;
        byte[] abyWriteDataB;
        byte[] abyWriteDataC;
        byte[] abyWriteDataD;


        public Ultralight(ref RFIDReader clsRFReader)
            : base(ref clsRFReader)
        {
            abyWriteDataA = new byte[4] { 0x01, 0x02, 0x03, 0x04 };
            abyWriteDataB = new byte[4] { 0x05, 0x06, 0x07, 0x08 };
            abyWriteDataC = new byte[4] { 0x09, 0x0A, 0x0B, 0x0C };
            abyWriteDataD = new byte[4] { 0x0D, 0x0E, 0x0F, 0x10 };
        }
    

        void CopyToBytes(byte[] abyBuf, int nData, int nIndexint, int nCopySize)
        {
            byte[] abyData = BitConverter.GetBytes(nData);
            Array.Copy(abyData, 0, abyBuf, nIndexint, nCopySize);
        }

        public bool DetectCard()
        {
            if (base.REQA()
                && base.Multilist()
                && base.Select(m_abyResBuf))
                return true;
            return false;
        }

        public bool UltralightCommandFlow(uint dwCmdFlow)
        {
            bool bRet = false;
           
            switch (dwCmdFlow)
            {
                case 0:
                    if (this.DetectCard()
                        && this.ReadBlock(0x04))
                        bRet = true;
                    break;
                case 1:
                    if (this.DetectCard()
                        && this.WriteBlock(0x04, 0x04, abyWriteDataA)
                        && this.WriteBlock(0x05, 0x04, abyWriteDataB)
                        && this.WriteBlock(0x06, 0x04, abyWriteDataC)
                        && this.WriteBlock(0x07, 0x04, abyWriteDataD))
                        bRet = true;
                    break;
            }
            return bRet;
        }

        public bool ReadBlock(byte byBlockAddress)
        {
            bool bRet = false;
            m_strMsg = "Read block : ";
            m_abyCmdBuf[0] = 0x01;
            m_abyCmdBuf[1] = byBlockAddress;
            
            if (m_RFReader.SendCommand("read block", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool WriteBlock(byte byBlockAddress, byte byDataLen, byte[] abyData)
        {
            bool bRet = false;
            m_strMsg = "Write block : ";
            m_abyCmdBuf[0] = (byte)(0x01 + byDataLen);
            m_abyCmdBuf[1] = byBlockAddress;
            base.CopyBuf(abyData, 0, m_abyCmdBuf, 2, byDataLen);

            if (m_RFReader.SendCommand("write block", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }
        
    }


}
