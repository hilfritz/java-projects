using System;
using System.Collections.Generic;
using System.Text;

namespace BluebirdRFID
{
    class CTS512B : ISO14443
    {

        public CTS512B(ref RFIDReader clsRFReader)
            : base(ref clsRFReader)
        {
        }

        public bool CTS512BCommandFlow(uint dwCmdFlow)
        {
            int i = 0;
            bool bRet = false;
          
            switch (dwCmdFlow)
            {
                case 0: // Select card
                    if (this.RequestT()
                        && this.Identify()
                        && this.Select(m_abyResBuf[1], m_abyResBuf[2]))
                        bRet = true;
                    break;
                case 1: // Read / Write
                    if (this.RequestT()
                        && this.Identify()
                        && this.Select(m_abyResBuf[1], m_abyResBuf[2])
                        && this.Read(0x08)
                        && this.Write(0x08, 0x11, 0x22)
                        && this.Update(0x07, 0x33, 0x44)
                        && this.MultiRead(0x06))
                        bRet = true;
                    break;
                case 2: // Deactivate
                    if (this.RequestT()
                        && this.Identify()
                        && this.Select(m_abyResBuf[1], m_abyResBuf[2])
                        && this.Deactivate())
                        bRet = true;
                    break;
            };
            return bRet;
            
        }
                        
        public bool RequestT()
        {
            bool bRet = false;
            m_strMsg = "Request T : ";
            m_abyCmdBuf[0] = 0x00;           

            if (m_RFReader.SendCommand("ctx reqt", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool Identify()
        {
            bool bRet = false;
            m_strMsg = "Identify : ";
            m_abyCmdBuf[0] = 0x00;

            if (m_RFReader.SendCommand("ctx identify", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool Select(byte bySerialNumMsb, byte bySerialNumLsb)
        {
            bool bRet = false;
            m_strMsg = "Select : ";
            m_abyCmdBuf[0] = 0x02;
            m_abyCmdBuf[1] = bySerialNumMsb;
            m_abyCmdBuf[2] = bySerialNumLsb;

            if (m_RFReader.SendCommand("ctx select", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SelectAll()
        {
            bool bRet = false;
            m_strMsg = "Select all : ";
            m_abyCmdBuf[0] = 0x00;

            if (m_RFReader.SendCommand("ctx selectall", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool Read(byte byAddr)
        {
            bool bRet = false;
            m_strMsg = "Read : ";
            m_abyCmdBuf[0] = 0x01;
            m_abyCmdBuf[1] = byAddr;

            if (m_RFReader.SendCommand("ctx read", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool Write(byte byAddr, byte byDataMsb, byte byDataLsb)
        {
            bool bRet = false;
            m_strMsg = "Write : ";
            m_abyCmdBuf[0] = 0x03;
            m_abyCmdBuf[1] = byAddr;
            m_abyCmdBuf[2] = byDataMsb;
            m_abyCmdBuf[3] = byDataLsb;

            if (m_RFReader.SendCommand("ctx write", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool Update(byte byAddr, byte byDataMsb, byte byDataLsb)
        {
            bool bRet = false;
            m_strMsg = "Update : ";
            m_abyCmdBuf[0] = 0x03;
            m_abyCmdBuf[1] = byAddr;
            m_abyCmdBuf[2] = byDataMsb;
            m_abyCmdBuf[3] = byDataLsb;

            if (m_RFReader.SendCommand("ctx update", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool Deactivate()
        {
            bool bRet = false;
            m_strMsg = "Deactivate : ";
            m_abyCmdBuf[0] = 0x00;
         
            if (m_RFReader.SendCommand("ctx deactivate", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool MultiRead(byte byAddBlkAddr)
        {
            bool bRet = false;
            m_strMsg = "Multi read : ";
            m_abyCmdBuf[0] = 0x01;
            m_abyCmdBuf[1] = byAddBlkAddr;

            if (m_RFReader.SendCommand("ctx multiread", m_abyCmdBuf)
                && m_RFReader.GetData(m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }
    }
}
