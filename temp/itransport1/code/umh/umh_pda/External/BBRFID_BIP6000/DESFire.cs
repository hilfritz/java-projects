using System;
using System.Collections.Generic;
using System.Text;

namespace BluebirdRFID
{
    class DESFire : ISO14443
    {
        byte[] abyWriteData;
        byte[] arOldKeyEntry;
        byte[] arNewKeyEntryA;
        byte[] arNewKeyEntryB;
        byte[] arNewKeyEntryC;
        byte[] arSamMasterKey;
        byte[] arSamNewKey;
        byte byProMas;


        public DESFire(ref RFIDReader clsRFReader)
            : base(ref clsRFReader)
        {
            abyWriteData = new byte[10] { 0x01, 0x02, 0x03, 0x04, 0x05, 0x06, 0x07, 0x08, 0x09, 0x0a };
            arSamMasterKey = new byte[16] { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
            arSamNewKey = new byte[16] { 0x2, 0x14, 0x26, 0x38, 0x42, 0x54, 0x66, 0x78, 0x82, 0x94, 0xa6, 0xb8, 0xc2, 0xd4, 0xe6, 0xf8 };
            arOldKeyEntry = new byte[57];
            arNewKeyEntryA = new byte[57];
            arNewKeyEntryB = new byte[57];
            arNewKeyEntryC = new byte[57];
            byProMas = 0;

        }

        void CopyToBytes(byte[] abyBuf, int nData, int nIndexint, int nCopySize)
        {
            byte[] abyData = BitConverter.GetBytes(nData);
            Array.Copy(abyData, 0, abyBuf, nIndexint, nCopySize);
        }

        public bool DESFireCommandFlow(uint dwCmdFlow)
        {
            bool bRet = false;
            byte[] abyCmdData = new byte[128];
            byte[] abyResData = new byte[128];

            switch (dwCmdFlow)
            {
                case 0: // Select card
                    if (this.DetectCard())
                        bRet = true;
                    break;
                case 1: // Format PICC
                    Array.Clear(abyCmdData, 0, 128);
                    if (this.DetectCard()
                        && this.SAM_Open()
                        && this.SelectApplication(0)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0x00, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.FormatPICC())
                        bRet = true;
                    break;
                case 2: // Create Application
                    Array.Clear(abyCmdData, 0, 128);
                    if (this.DetectCard()
                        && this.SAM_Open()
                        && this.SelectApplication(0)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0x00, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.FormatPICC()
                        && this.CreateApplication(0x0586, 0x13, 0x09)
                        && this.GetApplicationIDs())
                        bRet = true;
                    break;
                case 3: // Create Data File
                    Array.Clear(abyCmdData, 0, 128);
                    if (this.DetectCard()
                        && this.SAM_Open()
                        && this.SelectApplication(0)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0x00, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.FormatPICC()
                        && this.CreateApplication(0x0586, 0x13, 0x09)
                        && this.SelectApplication(0x0586)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.SetFileSettings(0x01, 0x01, 0x1234)
                        && this.CreateStandardFile(10)
                        && this.SetFileSettings(0x02, 0x01, 0x1234)
                        && this.CreateBackupFile(10)
                        && this.GetFileIDs())
                        bRet = true;
                    break;
                case 4: // Create Record File
                    Array.Clear(abyCmdData, 0, 128);
                    if (this.DetectCard()
                        && this.SAM_Open()
                        && this.SelectApplication(0)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0x00, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.FormatPICC()
                        && this.CreateApplication(0x0586, 0x13, 0x09)
                        && this.SelectApplication(0x0586)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.SetFileSettings(0x03, 0x01, 0x1234)
                        && this.CreateCyclicRecordFile(10, 2)
                        && this.SetFileSettings(0x04, 0x02, 0x1234)
                        && this.CreateLinearRecordFile(10, 2)
                        && this.GetFileIDs())
                        bRet = true;
                    break;
                case 5: // Create Value File
                    Array.Clear(abyCmdData, 0, 128);
                    if (this.DetectCard()
                        && this.SAM_Open()
                        && this.SelectApplication(0)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0x00, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.FormatPICC()
                        && this.CreateApplication(0x0586, 0x13, 0x09)
                        && this.SelectApplication(0x0586)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.SetFileSettings(0x05, 0x01, 0x1234)
                        && this.CreateValueFile(0x00, 0xFF, 0x03, false)
                        && this.GetFileIDs())
                        bRet = true;
                    break;
                case 6: // Read/Write Data File
                    Array.Clear(abyCmdData, 0, 128);
                    if (this.DetectCard()
                        && this.SAM_Open()
                        // Format card
                        && this.SelectApplication(0)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0x00, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.FormatPICC()
                        // Create application
                        && this.CreateApplication(0x0586, 0x13, 0x09)
                        // Create data file
                        && this.SelectApplication(0x0586)
                        && this.AuthenticateHost(0x00, 0, 0, 0x10, abyCmdData, 0, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.SetFileSettings(0x01, 0x01, 0x1234)
                        && this.CreateStandardFile(10)
                        // Write / Read file
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0, null)
                        && this.Authenticate(0x01, 0x00, 0x00, 0x00)
                        && this.SetFileSettings(0x01, 0x01, 0x1234)
                        && this.WriteData(0x00, 10, abyWriteData)
                        && this.ReadData(0x00, 10))
                        bRet = true;
                    break;
                case 7: // Read/Write Record File
                    Array.Clear(abyCmdData, 0, 128);
                    if (this.DetectCard()
                        && this.SAM_Open()
                        // Format card
                        && this.SelectApplication(0)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0x00, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.FormatPICC()
                        // Create application
                        && this.CreateApplication(0x0586, 0x13, 0x09)
                        // Create cyclic file
                        && this.SelectApplication(0x0586)
                        && this.AuthenticateHost(0x00, 0, 0, 0x10, abyCmdData, 0, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.SetFileSettings(0x03, 0x01, 0x1234)
                        && this.CreateCyclicRecordFile(10, 0x02)
                        // Write / Read file
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0, null)
                        && this.Authenticate(0x01, 0x00, 0x00, 0x00)
                        && this.SetFileSettings(0x03, 0x01, 0x1234)
                        && this.WriteRecord(0x00, 10, abyWriteData)
                        && this.CommitTransaction()
                        && this.SetFileSettings(0x03, 0x01, 0x1234)
                        && this.ReadRecord(0x00, 10, 1))
                        bRet = true;
                    break;
                case 8: // Debit/Credit Value File
                    Array.Clear(abyCmdData, 0, 128);
                    if (this.DetectCard()
                        && this.SAM_Open()
                        && this.SelectApplication(0)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0x00, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.FormatPICC()
                        // Create application
                        && this.CreateApplication(0x0586, 0x13, 0x09)
                        // Create value file
                        && this.SelectApplication(0x0586)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.SetFileSettings(0x05, 0x01, 0x1234)
                        && this.CreateValueFile(0x00, 0xFF, 0x10, false)
                        // Credit / Debit
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0, null)
                        && this.Authenticate(0x01, 0x00, 0x00, 0x00)
                        && this.SetFileSettings(0x05, 0x01, 0x1234)
                        && this.Credit(0x10)
                        && this.CommitTransaction()
                        && this.GetValue()
                        && this.SetFileSettings(0x05, 0x01, 0x1234)
                        && this.Debit(0x05)
                        && this.CommitTransaction()
                        && this.GetValue())
                        bRet = true;
                    break;
                case 9: // Change file settings
                    Array.Clear(abyCmdData, 0, 128);
                    if (this.DetectCard()
                        && this.SAM_Open()
                        && this.SelectApplication(0)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0x00, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.FormatPICC()
                        // Create application
                        && this.CreateApplication(0x0586, 0x13, 0x09)
                        // Create value file
                        && this.SelectApplication(0x0586)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.SetFileSettings(0x05, 0x01, 0x1234)
                        && this.CreateValueFile(0x00, 0xFF, 0x10, false)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0, null)
                        && this.Authenticate(0x02, 0x00, 0x00, 0x00)
                        && this.ChangeFileSettings(0x01, 0x4567)
                        && this.GetFileSettings(0x05))
                        bRet = true;
                    break;
                case 10: // Change key
                    Array.Clear(abyCmdData, 0, 128);
                    if (this.DetectCard()
                        && this.SAM_Open()
                        && this.SelectApplication(0)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0x00, null)
                        && this.Authenticate(0x00, 0x00, 0x00, 0x00)
                        && this.FormatPICC()
                        // Create application
                        && this.CreateApplication(0x0586, 0x13, 0x09)
                        && this.SelectApplication(0x0586)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0x00, null)
                        && this.Authenticate(0x00, 0x00, 0x08, 0x00)
                        && this.ChangeKey(0x00, 0x01, 0x00, 0x00, 0x0a, 0x00)
                        && this.SelectApplication(0x0586)
                        && this.AuthenticateHost(0, 0, 0, 0x10, abyCmdData, 0x00, null)
                        && this.Authenticate(0x00, 0x00, 0x09, 0x00)
                        && this.ChangeKey(0x00, 0x01, 0x00, 0x00, 0x0b, 0x00))
                        bRet = true;
                    break;
                case 11:    // Change key entry
		    byProMas = 0;
                    Array.Clear(abyCmdData, 0, 128);
                    Array.Clear(arOldKeyEntry, 0, 57);
                    Array.Clear(arNewKeyEntryA, 0, 57);
                    Array.Clear(arNewKeyEntryB, 0, 57);
                    Array.Clear(arNewKeyEntryC, 0, 57);
                    if (this.SAM_Open()
                        && this.GetKeyEntry(0x00)
                        && base.CopyBuf(m_abyResBuf, 4, arOldKeyEntry, 48, 9)
                        && base.CopyBuf(arOldKeyEntry, 48, arNewKeyEntryA, 48, 9)
                        && base.CopyBuf(arOldKeyEntry, 48, arNewKeyEntryB, 48, 9)
                        && base.CopyBuf(arOldKeyEntry, 48, arNewKeyEntryC, 48, 9)
                        && base.CopyBuf(arSamNewKey, 0, arNewKeyEntryA, 0, 16)
                        && base.CopyBuf(arSamNewKey, 0, arNewKeyEntryB, 16, 16)
                        && base.CopyBuf(arSamNewKey, 0, arNewKeyEntryC, 32, 16)
                        // Slot C
                        && this.AuthenticateHost(0x00, 0x00, 0x00, 0x10, arSamMasterKey, 0, null)
                        && this.ChangeKeyEntry(0x00, 0x00, (byProMas += 0x20), 0x39, arNewKeyEntryC)
                        // Slot B
                        && this.AuthenticateHost(0x00, 0x00, 0x00, 0x10, arSamMasterKey, 0, null)
                        && this.ChangeKeyEntry(0x00, 0x00, (byProMas += 0x40), 0x39, arNewKeyEntryB)
                        // Slot A
                        && this.AuthenticateHost(0x00, 0x00, 0x00, 0x10, arSamMasterKey, 0, null)
                        && this.ChangeKeyEntry(0x00, 0x00, (byProMas += 0x80), 0x39, arNewKeyEntryA)
                        // Restore Old key
                        && this.AuthenticateHost(0x00, 0x00, 0x00, 0x10, arSamNewKey, 0, null)
                        && this.ChangeKeyEntry(0x00, 0x00, byProMas, 0x39, arOldKeyEntry)
                        && this.AuthenticateHost(0x00, 0x00, 0x00, 0x10, abyCmdData, 0, null))
                        bRet = true;
                    break;
            };
            this.SAM_Close();
            return bRet;
        }

        public bool DetectCard()
        {
            if (base.REQA()
                && base.HighSpeedSelect(0x14))
                return true;
            return false;
        }

        // SAM
        public bool SAM_Open()
        {
            m_strMsg = "SAM Open";

            byte[] m_pCmdBuf = new byte[2];
            m_pCmdBuf[0] = 1;
            m_pCmdBuf[1] = 1;

            if (m_RFReader.DESFire(0, m_pCmdBuf, m_abyResBuf))
            {
                m_strMsg += "....success\r\n";
                return true;
            }
            m_strMsg += "....fail\r\n";
            return false;
        }

        public bool SAM_Close()
        {
            m_strMsg = "SAM Close";

            byte[] m_pCmdBuf = new byte[2];
            m_pCmdBuf[0] = 1;
            m_pCmdBuf[1] = 0;

            if (m_RFReader.DESFire(0, m_pCmdBuf, m_abyResBuf))
            {
                m_strMsg += "....success\r\n";
                return true;
            }
            m_strMsg += "....fail\r\n";
            return false;
        }

        // SAM
        public bool AuthenticateHost(byte byAuthMode, byte byKeyNo, byte byKeyVer,
            byte byKeyLen, byte[] abyKey, byte byIDLen, byte[] abySAMID)
        {
            bool bRet = false;
            m_strMsg = "Authenticate host : ";
            m_abyCmdBuf[0] = (byte)(3 + byKeyLen + byIDLen);
            m_abyCmdBuf[1] = byAuthMode;
            m_abyCmdBuf[2] = byKeyNo;
            m_abyCmdBuf[3] = byKeyVer;
            if (byKeyLen > 0)
                base.CopyBuf(abyKey, 0, m_abyCmdBuf, 4, byKeyLen);
            if (byIDLen > 0)
                base.CopyBuf(abySAMID, 0, m_abyCmdBuf, 4 + byKeyLen, byIDLen);

            if (m_RFReader.SendDESFireCmd(0x37, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        // RFID
        public bool Authenticate(byte byKeyNo, byte byAuthenticateMode, byte byKeyId, byte byKeyVersion)
        {
            bool bRet = false;
            m_strMsg = "Authenticate : ";
            m_abyCmdBuf[0] = 0x04;
            m_abyCmdBuf[1] = byKeyNo;
            m_abyCmdBuf[2] = byAuthenticateMode;
            m_abyCmdBuf[3] = byKeyId;
            m_abyCmdBuf[4] = byKeyVersion;

            if (m_RFReader.SendDESFireCmd(0x01, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool FormatPICC()
        {
            bool bRet = false;
            m_strMsg = "Format PICC : ";
            m_abyCmdBuf[0] = 0;

            if (m_RFReader.SendDESFireCmd(0x0A, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool GetApplicationIDs()
        {
            bool bRet = false;
            m_strMsg = "Get application IDs : ";
            m_abyCmdBuf[0] = 0;

            if (m_RFReader.SendDESFireCmd(0x08, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SelectApplication(int nAID)
        {
            bool bRet = false;
            m_strMsg = "Select application : ";
            m_abyCmdBuf[0] = 0x03;
            CopyToBytes(m_abyCmdBuf, nAID, 1, 3);

            if (m_RFReader.SendDESFireCmd(0x09, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool CreateApplication(int nAID, byte byKeySet, byte byKeyNo)
        {
            bool bRet = false;
            m_strMsg = "Create application : ";
            m_abyCmdBuf[0] = 0x05;
            CopyToBytes(m_abyCmdBuf, nAID, 1, 3);
            m_abyCmdBuf[4] = byKeySet;
            m_abyCmdBuf[5] = byKeyNo;

            if (m_RFReader.SendDESFireCmd(0x06, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool SetFileSettings(byte byFileNo, byte byComMode, int nAccessRights)
        {
            bool bRet = false;
            m_strMsg = "Set file settings : ";
            m_abyCmdBuf[0] = 0x04;
            m_abyCmdBuf[1] = byFileNo;
            m_abyCmdBuf[2] = byComMode;
            CopyToBytes(m_abyCmdBuf, nAccessRights, 3, 2);

            if (m_RFReader.SendDESFireCmd(0x20, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool GetFileSettings(byte byFID)
        {
            bool bRet = false;
            m_strMsg = "Get file settings : ";
            m_abyCmdBuf[0] = 0x01;
            m_abyCmdBuf[1] = byFID;

            if (m_RFReader.SendDESFireCmd(0x0D, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool ChangeFileSettings(byte byComMode, int nAccessRights)
        {
            bool bRet = false;
            m_strMsg = "Change file settings : ";
            m_abyCmdBuf[0] = 0x03;
            m_abyCmdBuf[1] = byComMode;
            this.CopyToBytes(m_abyCmdBuf, nAccessRights, 2, 2);

            if (m_RFReader.SendDESFireCmd(0x0E, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool GetFileIDs()
        {
            bool bRet = false;
            m_strMsg = "Get file IDs : ";
            m_abyCmdBuf[0] = 0x00;

            if (m_RFReader.SendDESFireCmd(0x0C, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool CreateStandardFile(int nSize)
        {
            bool bRet = false;
            m_strMsg = "Create Standard File : ";
            m_abyCmdBuf[0] = 0x03;
            this.CopyToBytes(m_abyCmdBuf, nSize, 1, 3);

            if (m_RFReader.SendDESFireCmd(0x0F, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool CreateBackupFile(int nSize)
        {
            bool bRet = false;
            m_strMsg = "Create backup File : ";
            m_abyCmdBuf[0] = 0x03;
            this.CopyToBytes(m_abyCmdBuf, nSize, 1, 3);

            if (m_RFReader.SendDESFireCmd(0x10, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool CreateValueFile(int nLowLimit, int nHighLimit, int nValue, bool bLimitedCredit)
        {
            bool bRet = false;
            m_strMsg = "Create value File : ";
            m_abyCmdBuf[0] = 13;
            this.CopyToBytes(m_abyCmdBuf, nLowLimit, 1, 4);
            this.CopyToBytes(m_abyCmdBuf, nHighLimit, 5, 4);
            this.CopyToBytes(m_abyCmdBuf, nValue, 9, 4);
            if (bLimitedCredit)
                m_abyCmdBuf[13] = 0x01;
            else
                m_abyCmdBuf[13] = 0x00;

            if (m_RFReader.SendDESFireCmd(0x11, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool CreateCyclicRecordFile(int nRecordSize, int nNumRecord)
        {
            bool bRet = false;
            m_strMsg = "Create cyclic record File : ";
            m_abyCmdBuf[0] = 0x06;
            this.CopyToBytes(m_abyCmdBuf, nRecordSize, 1, 3);
            this.CopyToBytes(m_abyCmdBuf, nNumRecord, 4, 3);

            if (m_RFReader.SendDESFireCmd(0x13, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool CreateLinearRecordFile(int nRecordSize, int nNumRecord)
        {
            bool bRet = false;
            m_strMsg = "Create linear record File : ";
            m_abyCmdBuf[0] = 0x06;
            this.CopyToBytes(m_abyCmdBuf, nRecordSize, 1, 3);
            this.CopyToBytes(m_abyCmdBuf, nNumRecord, 4, 3);

            if (m_RFReader.SendDESFireCmd(0x12, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool CommitTransaction()
        {
            bool bRet = false;
            m_strMsg = "Commit transaction : ";
            m_abyCmdBuf[0] = 0x00;

            if (m_RFReader.SendDESFireCmd(0x1E, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool ReadData(int nOffset, int nLength)
        {
            bool bRet = false;
            m_strMsg = "Read data : ";
            m_abyCmdBuf[0] = 0x06;
            this.CopyToBytes(m_abyCmdBuf, nOffset, 1, 3);
            this.CopyToBytes(m_abyCmdBuf, nLength, 4, 3);

            if (m_RFReader.SendDESFireCmd(0x15, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool WriteData(int nOffset, int nDataLen, byte[] abyWriteData)
        {
            bool bRet = false;
            m_strMsg = "Write data : ";
            m_abyCmdBuf[0] = (byte)(0x03 + nDataLen);
            this.CopyToBytes(m_abyCmdBuf, nOffset, 1, 3);
            base.CopyBuf(abyWriteData, 0, m_abyCmdBuf, 4, nDataLen);

            if (m_RFReader.SendDESFireCmd(0x17, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool ReadRecord(int nOffset, int nRecordSize, int nNumberOfBytesToRead)
        {
            bool bRet = false;
            m_strMsg = "Read record : ";
            m_abyCmdBuf[0] = 0x09;
            this.CopyToBytes(m_abyCmdBuf, nRecordSize, 1, 3);
            this.CopyToBytes(m_abyCmdBuf, nOffset, 4, 3);
            this.CopyToBytes(m_abyCmdBuf, nNumberOfBytesToRead, 7, 3);

            if (m_RFReader.SendDESFireCmd(0x16, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool WriteRecord(int nOffset, int nDataLen, byte[] abyWriteData)
        {
            bool bRet = false;
            m_strMsg = "Write record : ";
            m_abyCmdBuf[0] = (byte)(0x06 + nDataLen);
            this.CopyToBytes(m_abyCmdBuf, nOffset, 1, 3);
            this.CopyToBytes(m_abyCmdBuf, nDataLen, 4, 3);
            base.CopyBuf(abyWriteData, 0, m_abyCmdBuf, 7, nDataLen);

            if (m_RFReader.SendDESFireCmd(0x18, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool Credit(int nValue)
        {
            bool bRet = false;
            m_strMsg = "Credit : ";
            m_abyCmdBuf[0] = 0x04;
            this.CopyToBytes(m_abyCmdBuf, nValue, 1, 4);

            if (m_RFReader.SendDESFireCmd(0x1A, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool Debit(int nValue)
        {
            bool bRet = false;
            m_strMsg = "Debit : ";
            m_abyCmdBuf[0] = 0x04;
            this.CopyToBytes(m_abyCmdBuf, nValue, 1, 4);

            if (m_RFReader.SendDESFireCmd(0x1B, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool GetValue()
        {
            bool bRet = false;
            m_strMsg = "Get value : ";
            m_abyCmdBuf[0] = 0x00;

            if (m_RFReader.SendDESFireCmd(0x19, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool ChangeKey(byte byKeyNo, byte byKeyCompMeth, byte byCurKeyId, byte byCurKeyVersion,
            byte byNewKeyId, byte byNewKeyVersion)
        {
            bool bRet = false;
            m_strMsg = "Change Key : ";
            m_abyCmdBuf[0] = 0x06;
            m_abyCmdBuf[1] = byKeyNo;
            m_abyCmdBuf[2] = byKeyCompMeth;
            m_abyCmdBuf[3] = byCurKeyId;
            m_abyCmdBuf[4] = byCurKeyVersion;
            m_abyCmdBuf[5] = byNewKeyId;
            m_abyCmdBuf[6] = byNewKeyVersion;

            if (m_RFReader.SendDESFireCmd(0x04, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool GetKeyEntry(byte byKeyNo)
        {
            bool bRet = false;
            m_strMsg = "Get key entry : ";
            m_abyCmdBuf[0] = 0x01;
            m_abyCmdBuf[1] = byKeyNo;

            if (m_RFReader.SendDESFireCmd(0x32, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool ChangeKeyEntry(byte byOldKeyNoCEK, byte byKeyNo, byte byProMas,
            byte byKeyEntryLen, byte[] abyNewKeyEntry)
        {
            bool bRet = false;
            m_strMsg = "Change key entry : ";
            m_abyCmdBuf[0] = (byte)(0x03 + byKeyEntryLen);
            m_abyCmdBuf[1] = byOldKeyNoCEK;
            m_abyCmdBuf[2] = byKeyNo;
            m_abyCmdBuf[3] = byProMas;
            base.CopyBuf(abyNewKeyEntry, 0, m_abyCmdBuf, 4, byKeyEntryLen);

            if (m_RFReader.SendDESFireCmd(0x31, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool GetVersionSAM()
        {
            bool bRet = false;
            m_strMsg = "Get version SAM : ";
            m_abyCmdBuf[0] = 0x00;

            if (m_RFReader.SendDESFireCmd(0x36, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool GetVersion()
        {
            bool bRet = false;
            m_strMsg = "Get version : ";
            m_abyCmdBuf[0] = 0x00;

            if (m_RFReader.SendDESFireCmd(0x0B, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }

        public bool GetKeyVersion(byte byKeyNoTag)
        {
            bool bRet = false;
            m_strMsg = "Get key version : ";
            m_abyCmdBuf[0] = 0x01;
            m_abyCmdBuf[1] = byKeyNoTag;

            if (m_RFReader.SendDESFireCmd(0x05, m_abyCmdBuf, m_abyResBuf))
                bRet = true;

            m_strMsg += BufToString(m_abyResBuf, m_abyResBuf[0] + 1);
            m_RFReader.Lcdchs(m_strMsg);
            return bRet;
        }
    }
}
