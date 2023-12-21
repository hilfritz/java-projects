using System;
using System.Collections.Generic;
using System.Text;

namespace BluebirdRFID
{
    class Classic : ISO14443
    {
        byte[] abyWriteData;
        byte[] abyWriteValue;

        public Classic(ref RFIDReader clsRFReader)
            : base(ref clsRFReader)
        {
            abyWriteData = new byte[16]{0x01, 0x02, 0x03, 0x04, 0x05, 0x06, 0x07, 0x08, 
                                        0x09, 0x0A, 0x0B, 0x0C, 0x0D, 0x0E, 0x0F, 0x10};
            abyWriteValue = new byte[4] { 0x00, 0x00, 0x00, 0x24 };
        }    

        void CopyToBytes(byte[] abyBuf, int nData, int nIndexint, int nCopySize)
        {
            byte[] abyData = BitConverter.GetBytes(nData);
            Array.Copy(abyData, 0, abyBuf, nIndexint, nCopySize);
        }

        public bool DetectCard()
        {
            if (base.REQA()
                && base.Multilist())
                return true;
            return false;
        }

        public bool ClassicCommandFlow(uint dwCmdFlow)
        {
            bool bRet = false;
           byte[] abyCmdData = new byte[128];

            switch (dwCmdFlow)
            {
                case 0: // Read block
                    if (this.DetectCard()
                        && this.Login(0x04, 0x20)
                        && this.ReadBlock(0x04))
                        bRet = true;
                    break;
                case 1: // Write block
                    if (this.DetectCard()
                        && this.Login(0x04, 0x20)
                        && this.WriteBlock(0x04, 0x10, abyWriteData))
                        bRet = true;
                    break;
                case 2: // Decrease block
                    if (this.DetectCard()
                        && this.Login(0x04, 0x20)
                        && this.WriteValueBlock(0x04, abyWriteValue)
                        && this.DecreaseVBlock(0x04, 25))
                        bRet = true;
                    break;
                case 3: // Increase block
                    if (this.DetectCard()
                        && this.Login(0x04, 0x20)
                        && this.WriteValueBlock(0x04, abyWriteValue)
                        && this.IncreaseVBlock(0x04, 25))
                        bRet = true;
                    break;
                case 4: // Read value block
                    if (this.DetectCard()
                        && this.Login(0x04, 0x20)
                        && this.WriteValueBlock(0x04, abyWriteValue)
                        && this.ReadValueBlock(0x04))
                        bRet = true;
                    break;
                case 5: // Write value block
                    if (this.DetectCard()
                        && this.Login(0x04, 0x20)
                        && this.WriteValueBlock(0x04, abyWriteValue))
                        bRet = true;
                    break;
                case 6: // Copy value block
                    if (this.DetectCard()
                        && this.Login(0x04, 0x20)
                        && this.WriteValueBlock(0x04, abyWriteValue)
                        && this.CopyValue(0x04, 0x05)
                        && this.ReadValueBlock(0x05))
                        bRet = true;
                    break;
            };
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

        public bool Login(byte byABL, byte byASC)
        {
            bool bRet = false;
            m_strMsg = "Login : ";
            m_abyCmdBuf[0] = 0x02;
            m_abyCmdBuf[1] = byABL;
            m_abyCmdBuf[2] = byASC;

            if (m_RFReader.SendCommand("login", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool DecreaseVBlock(byte byABL, int nValue)
        {
            bool bRet = false;
            m_strMsg = "Decrease value block : ";
            m_abyCmdBuf[0] = 0x05;
            m_abyCmdBuf[1] = byABL;
            this.CopyToBytes(m_abyCmdBuf, nValue, 2, 4);

            if (m_RFReader.SendCommand("dec vblock", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool IncreaseVBlock(byte byABL, int nValue)
        {
            bool bRet = false;
            m_strMsg = "Increase value block : ";
            m_abyCmdBuf[0] = 0x05;
            m_abyCmdBuf[1] = byABL;
            this.CopyToBytes(m_abyCmdBuf, nValue, 2, 4);

            if (m_RFReader.SendCommand("inc vblock", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool CopyValue(byte bySelfABL, byte byDestABL)
        {
            bool bRet = false;
            m_strMsg = "Copy value : ";
            m_abyCmdBuf[0] = 0x02;
            m_abyCmdBuf[1] = bySelfABL;
            m_abyCmdBuf[2] = byDestABL;

            if (m_RFReader.SendCommand("copy vblock", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool ReadValueBlock(byte byABL)
        {
            bool bRet = false;
            m_strMsg = "Read value block : ";
            m_abyCmdBuf[0] = 0x01;
            m_abyCmdBuf[1] = byABL;

            if (m_RFReader.SendCommand("read vblock", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool WriteValueBlock(byte byABL, byte[] abyValue)
        {
            bool bRet = false;
            m_strMsg = "Write value block : ";
            m_abyCmdBuf[0] = 0x05;
            m_abyCmdBuf[1] = byABL;
            base.CopyBuf(abyValue, 0, m_abyCmdBuf, 2, 4);


            if (m_RFReader.SendCommand("write vblock", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }
    }
}
