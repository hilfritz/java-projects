using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;
using System.IO;
using Bluebird.RFID;

namespace BluebirdRFID
{
    public partial class BluebirdRFID : Form
    {
        bool m_bIsOpen;
        RFIDReader m_pRFReader;
        byte m_byTagType;

        public BluebirdRFID()
        {            
            InitializeComponent();

            m_pRFReader = new RFIDReader(this);
            m_bIsOpen = false;
            m_byTagType = (byte)'a';
        }


        public void ShowMsg(String strMsg)
        {
            m_tbxBoard.Text += strMsg;
            m_tbxBoard.Text += "\r\n";
        }

        public void ShowMsg(String strMsg, bool log)
        {
            m_tbxBoard.Text += strMsg;
            m_tbxBoard.Text += "\r\n";

            if (log)
            {
                if (!this.textBoxEquipID.Text.Equals(string.Empty))
                {
                    m_tbxBoard.Text += this.textBoxEquipID.Text;
                    m_tbxBoard.Text += "\r\n";
                }

                char[] newline = { '\r', '\n' };
                string[] strMsgs = strMsg.Split(newline);
                FileStream fs = new FileStream(@"\ProgramStore\PROGRAM\RFID\records.txt", FileMode.Append, FileAccess.Write, FileShare.Read);
                StreamWriter sw = new StreamWriter(fs);
                try
                {
                    sw.WriteLine(DateTime.Now.ToString() + "," + this.textBoxEquipID.Text + "," + strMsgs[strMsgs.Length - 1]);
                    sw.Flush();
                    sw.Close();
                    fs.Close();
                }
                catch
                {
                    sw.Close();
                    fs.Close();
                }
            }
        }

        private void InitComboBox_SelectItem()
        {
            m_cmbCardlist.Items.Clear();
            m_cmbCardlist.Items.Add("==== Command Select ====");
            m_cmbCardlist.Items.Add("1. ISO 14443A");
            m_cmbCardlist.Items.Add("2. ISO 14443B");
            m_cmbCardlist.Items.Add("3. ISO 15693");
            m_cmbCardlist.Items.Add("4. Mifare Ultralight");
            m_cmbCardlist.Items.Add("5. Mifare Classic");
            m_cmbCardlist.Items.Add("6. Mifare DESFire");
            m_cmbCardlist.Items.Add("7. Calypso CDLight");
            m_cmbCardlist.Items.Add("8. Calypso CD21");
            m_cmbCardlist.Items.Add("9. ASK CTS512B");


            m_cmbCardlist.SelectedIndex = 0;
        }

        // Open : RF COM port open and RFReader On
        private void m_btnOpen_Click(object sender, EventArgs e)
        {
            if (!m_bIsOpen)
            {
                String strMsg = "Open ... ";
                if (m_pRFReader.OpenComm("COM5:", 1, 9600, 1)
                    && m_pRFReader.OpenReader(1, 0))
                {
                    m_btnOpen.Enabled = false;
                    m_btnClose.Enabled = true;
                    m_cmbCardlist.Enabled = true;
                    m_btnExecute.Enabled = true;
                    m_cmbCommandlist.Enabled = true;
                    m_bIsOpen = true;
                    InitComboBox_SelectItem();
                    strMsg += "success\r\n";
                }
                else
                {
                    strMsg += "fail\r\n";
                }
                m_tbxBoard.Text = strMsg;
            }
        }
        // RFReader Off and RF COM port close
        private void m_btnClose_Click(object sender, EventArgs e)
        {
            if (m_bIsOpen)
            {
                String strMsg = "Close ... ";
                if (m_pRFReader.CloseReader()
                    && m_pRFReader.CloseComm())
                {
                    m_btnOpen.Enabled = true;
                    m_btnClose.Enabled = false;
                    m_cmbCardlist.Enabled = false;
                    m_btnExecute.Enabled = false;
                    m_cmbCommandlist.Enabled = false;
                    m_bIsOpen = false;
                    strMsg += "success\r\n";
                }
                else
                {
                    strMsg += "fail\r\n";
                }
                m_tbxBoard.Text = strMsg;
            }

        }

        private void m_btnExit_Click(object sender, EventArgs e)
        {
            if (m_bIsOpen)
            {
                m_pRFReader.CloseReader();
                m_pRFReader.CloseComm();
            }
            this.Close();

        }

        private void m_btnExecute_Click(object sender, EventArgs e)
        {
            uint nSelectIndex = (uint)m_cmbCardlist.SelectedIndex;
            uint nCommandIndex = (uint)m_cmbCommandlist.SelectedIndex;
            ISO14443 clsISO14443;
            ISO15693 clsISO15693;
            m_tbxBoard.Text = "";

            m_pRFReader.ResetField();
            m_pRFReader.SetTagType(m_byTagType);

            switch (nSelectIndex)
            {
                case 1: // ISO 14443 A standard command
                    clsISO14443 = new ISO14443(ref m_pRFReader);
                    clsISO14443.CommandFlow(nCommandIndex);
                    break;
                case 2: // ISO14443 B standard command
                    clsISO14443 = new ISO14443(ref m_pRFReader);
                    clsISO14443.CommandFlow(nCommandIndex+7);
                    break;
                case 3: // ISO 15693 standard command
                    clsISO15693 = new ISO15693(ref m_pRFReader);
                    clsISO15693.CommandFlow(nCommandIndex);
                    break;
                case 4: // Mifare ultralight card command 
                    clsISO14443 = new Ultralight(ref m_pRFReader);
                    ((Ultralight)clsISO14443).UltralightCommandFlow(nCommandIndex);
                    break;
                case 5: // Mifare classic card command 
                    clsISO14443 = new Classic(ref m_pRFReader);
                    ((Classic)clsISO14443).ClassicCommandFlow(nCommandIndex);
                    break;
                case 6: // Mifare desfire card & SAM card command
                    clsISO14443 = new DESFire(ref m_pRFReader);
                    ((DESFire)clsISO14443).DESFireCommandFlow(nCommandIndex);                    
                    break;
                case 7: // Innovatron CDLight card & ASK CSAM card command 
                    clsISO14443 = new CDLight(ref m_pRFReader);
                    ((CDLight)clsISO14443).CDLightCommandFlow(nCommandIndex);
                    break;
                case 8: // STMicro CD21 card & ASK CSAM card command
                    clsISO14443 = new CD21(ref m_pRFReader);
                    ((CD21)clsISO14443).CD21CommandFlow(nCommandIndex);
                    break;
                case 9: // ASK CTS512B card command
                    clsISO14443 = new CTS512B(ref m_pRFReader);
                    ((CTS512B)clsISO14443).CTS512BCommandFlow(nCommandIndex);
                    break;
            }
        }
        // Select command test flow.
        private void m_cmbCardlist_SelectedIndexChanged(object sender, EventArgs e)
        {
            int nIndex = m_cmbCardlist.SelectedIndex;
            m_cmbCommandlist.Items.Clear();
            m_tbxBoard.Text = "";
            switch (nIndex)
            {                
                case 1: // ISO 14443 A  - 3, 4 standard commands
                    m_cmbCommandlist.Items.Add("RequestA");                 // 0
                    m_cmbCommandlist.Items.Add("MultiList");                // 1
                    m_cmbCommandlist.Items.Add("Halt A");                   // 2
                    m_cmbCommandlist.Items.Add("Select");                   // 4
                    m_cmbCommandlist.Items.Add("RATS");                     // 5
                    m_cmbCommandlist.Items.Add("High Speed Select");        // 6
                    m_cmbCommandlist.Items.Add("PPSR");                     // 7
                    ShowMsg("ISO 14443A Command");
                    m_byTagType = (byte)'a';
                    break;
                case 2: // ISO 14443 B - 3, 4 standard commands
                    m_cmbCommandlist.Items.Add("RequestB");                 // 0
                    m_cmbCommandlist.Items.Add("HaltB");                    // 1
                    m_cmbCommandlist.Items.Add("Attrib");                   // 2
                    m_cmbCommandlist.Items.Add("DeSelect");                 // 3
                    ShowMsg("ISO 14443 B");
                    m_byTagType = (byte)'b';
                    break;
                case 3: // ISO 15693 - 3
                    m_cmbCommandlist.Items.Add("Inventory Request");                        // 0
                    m_cmbCommandlist.Items.Add("Get System Information Request");           // 1
                    m_cmbCommandlist.Items.Add("Get Multi Block Security Status Request");  // 2
                    m_cmbCommandlist.Items.Add("Quiet / Select / Ready Request");           // 3
                    m_cmbCommandlist.Items.Add("Write/Read Single Block Request");          // 4
                    m_cmbCommandlist.Items.Add("Write/Read Multiple Block Request");        // 5
                    m_cmbCommandlist.Items.Add("Write AFI/DSFID Request");
                    ShowMsg("ISO 15693A Command");
                    m_byTagType = (byte)'d'; // or 'e' or 'i' or 's' or 'v'
                    break;
                case 4: // NXP, Mifare Ultralight card commands
                    m_cmbCommandlist.Items.Add("Read Block");              // 0
                    m_cmbCommandlist.Items.Add("Write Block");             // 1
                    ShowMsg("Mifare Ultralight Command");
                    m_byTagType = (byte)'a';
                    break;
                case 5: // NXP, Mifare classic card commands
                    m_cmbCommandlist.Items.Add("Read Block");               // 0
                    m_cmbCommandlist.Items.Add("Write Block");              // 1
                    m_cmbCommandlist.Items.Add("Decrease Block");           // 2
                    m_cmbCommandlist.Items.Add("Increase VBlock");          // 3
                    m_cmbCommandlist.Items.Add("Read Value");               // 4
                    m_cmbCommandlist.Items.Add("Write Value");              // 5
                    m_cmbCommandlist.Items.Add("Copy Value");               // 6
                    ShowMsg("Mifare Classic Command");
                    m_byTagType = (byte)'a';
                    break;
                case 6: // NXP, Mifare DESFire card & Mifare DESFIre SAM card commands
                    m_cmbCommandlist.Items.Add("Select card");                      // 0
                    m_cmbCommandlist.Items.Add("Format PICC");                      // 1
                    m_cmbCommandlist.Items.Add("Create Application");               // 2
                    m_cmbCommandlist.Items.Add("Create Data File");                 // 3
                    m_cmbCommandlist.Items.Add("Create Record File");               // 4
                    m_cmbCommandlist.Items.Add("Create Value File");                // 5
                    m_cmbCommandlist.Items.Add("Data File(Wirte/Read)");            // 6
                    m_cmbCommandlist.Items.Add("Record File(Write/Read)");          // 7
                    m_cmbCommandlist.Items.Add("Value File(Debit/Credit/GetValue)");// 8
                    m_cmbCommandlist.Items.Add("File Settings(Get/Change)");        // 9
                    m_cmbCommandlist.Items.Add("Change Key");                       // 10
                    m_cmbCommandlist.Items.Add("Change Key Entry");                 // 11
                    ShowMsg("Mifare DESFire Command");
                    m_byTagType = (byte)'a';
                    break;
                case 7: // Innovatron, CDLight card commands
                    m_cmbCommandlist.Items.Add("Get ATR");                          // 0
                    m_cmbCommandlist.Items.Add("Append record");                    // 1
                    m_cmbCommandlist.Items.Add("Update record");                    // 2
                    m_cmbCommandlist.Items.Add("Write record");                     // 3
                    m_cmbCommandlist.Items.Add("Increase");                         // 4
                    m_cmbCommandlist.Items.Add("Increase multiple");                // 5
                    ShowMsg("Calypso CDLight Command");
                    m_byTagType = (byte)'b';
                    break;
                case 8: // STMicro, CD21 card commands
                    m_cmbCommandlist.Items.Add("Get ATR");                          // 0
                    m_cmbCommandlist.Items.Add("Select Application");               // 1
                    m_cmbCommandlist.Items.Add("Status");                           // 2
                    m_cmbCommandlist.Items.Add("Abort Secure Session");             // 3
                    m_cmbCommandlist.Items.Add("Read Record Stamped");              // 4
                    m_cmbCommandlist.Items.Add("Reload EP");                        // 5
                    m_cmbCommandlist.Items.Add("Debit EP");                         // 6
                    ShowMsg("Calypso CD21 Command");
                    m_byTagType = (byte)'b';
                    break;
                case 9: // ASK, CTS512B card commands
                    m_cmbCommandlist.Items.Add("Select card");                      // 0
                    m_cmbCommandlist.Items.Add("Read/Write/Update/Multi read");     // 1
                    m_cmbCommandlist.Items.Add("Deactive card");                    // 2
                    ShowMsg("ASK CTS512B Command");
                    m_byTagType = (byte)'b';
                    break;
                default:
                    ShowMsg("Command Select... \r\n");
                    return;
            }
            m_cmbCommandlist.SelectedIndex = 0;
        }

    }
}