using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;
using Microsoft.WindowsMobile.PocketOutlook;
using Microsoft.WindowsMobile.PocketOutlook.MessageInterception;

namespace WANSample
{
    public partial class FormMain : Form
    {
        private static WANSample.Common myCommon;
        private static WANSample.Tapi myTapi;
        private static WANSample.Conn myConn;
        private MessageInterceptor messageInterceptor;


        public FormMain()
        {
            InitializeComponent();
            this.buttonExit.Focus();
        }

        private void FormMain_Load(object sender, EventArgs e)
        {
            MessageBox.Show("This sample is provided for demonstration purpose only. You are welcome to modify the code to suit your requirement.\n Please refer to the MSDN help files for description of all the WAN related calls.", "WAN_Sample");

            myTapi = new WANSample.Tapi();
            myCommon = new WANSample.Common();
            myConn = new WANSample.Conn();

            myTapi.tapiMessageEvent += new EventHandler(onTapiMessageEvent);
            if (myTapi.TAPI_Open() == 0)
                buttonDial.Enabled = true;

            checkBoxEnableRadio.Checked = myTapi.TAPI_IsRadioEnabled();
            PopulateSettings(null, null);
            timer1.Enabled = true;

            messageInterceptor = new MessageInterceptor();
            messageInterceptor.InterceptionAction = InterceptionAction.NotifyAndDelete;
            messageInterceptor.MessageReceived += new MessageInterceptorEventHandler(Message_Received);
        }

        void Message_Received(object sender, MessageInterceptorEventArgs e)
        {
            if (e.Message is SmsMessage)
            {
                SmsMessage sms = (SmsMessage)e.Message;
                listBoxSmsStatus.Items.Clear();
                listBoxSmsStatus.Items.Add(WANSample.Properties.Resources.youHaveMessage);
                listBoxSmsStatus.Items.Add(WANSample.Properties.Resources.from + sms.From.Address.ToString());
                listBoxSmsStatus.Items.Add(WANSample.Properties.Resources.msg + sms.Body);

                FlashStatusBar(WANSample.Properties.Resources.youHaveSMSMessage, 8);
            }
        }
        
        private void buttonExit_Click(object sender, EventArgs e)
        {
  			myTapi.tapiMessageEvent -= null;
			myTapi.TAPI_Close();

			Application.Exit();
        }

        private void FormMain_KeyUp(object sender, KeyEventArgs e)
        {
            this.buttonExit.Focus();
        }

        private void onTapiMessageEvent(object sender, EventArgs e)
        {
            this.Invoke(new EventHandler(UpdatePhoneStatus));
        }

        private void UpdatePhoneStatus(object sender, EventArgs e)
        {
            listBoxPhoneStatus.Items.Add(myTapi.lineCurrentDevice.lineClassState.ToString());

            // Incoming call
            if (myTapi.lineCurrentDevice.lineClassState == WANSample.Tapi.LINECALLSTATE.LINECALLSTATE_OFFERING)
            {
                listBoxPhoneStatus.Items.Clear();
                listBoxPhoneStatus.Items.Add(WANSample.Properties.Resources.incomingPhoneCall);
                listBoxPhoneStatus.Items.Add(WANSample.Properties.Resources.clickAnswerToRepsond);
                FlashStatusBar(WANSample.Properties.Resources.incomingPhoneCall, 8);
                buttonAnswer.Enabled = true;
            }
            else if (myTapi.lineCurrentDevice.lineClassState == WANSample.Tapi.LINECALLSTATE.LINECALLSTATE_CONNECTED)
            {
                buttonHangup.Enabled = true;
            }
            else
            {
                if (myTapi.lineCurrentDevice.lineClassState == WANSample.Tapi.LINECALLSTATE.LINECALLSTATE_DISCONNECTED)
                {
                    buttonHangup_Click(null, null);
                    buttonAnswer.Enabled = false;
                    buttonHangup.Enabled = false;
                }
            }

            Application.DoEvents();
        }

        private void FlashStatusBar(String msg, int times)
        {
            statusBar1.Text = msg;
            for (int i = 0; i < times; i++)
            {
                if (statusBar1.Visible == true) statusBar1.Visible = false;
                else statusBar1.Visible = true;
                Application.DoEvents();
                System.Threading.Thread.Sleep(500);
            }

            statusBar1.Visible = true;
        }

        #region Data Connection
        private void checkBoxConn_Click(object sender, EventArgs e)
        {
            uint uRet = 0;

            if (checkBoxConn.Checked == true)
            {
                listBoxDataStatus.Items.Clear();
                listBoxDataStatus.Items.Add(WANSample.Properties.Resources.attempting);
                Application.DoEvents();

                uRet = myConn.CONN_Connect();

                if (uRet == (uint)WANSample.Conn.CONNECTIONSTATUS.CONNMGR_STATUS_CONNECTED)
                    listBoxDataStatus.Items.Add(WANSample.Properties.Resources.connected);
                else
                {
                    listBoxDataStatus.Items.Add(WANSample.Properties.Resources.failed + (WANSample.Conn.CONNECTIONSTATUS)uRet);
                    checkBoxConn.Checked = false;
                    Application.DoEvents();
                }
            }
            else
            {
                myConn.CONN_Disconnect();
                listBoxDataStatus.Items.Add(WANSample.Properties.Resources.disconnected);
                MessageBox.Show(WANSample.Properties.Resources.toPhysicallyDrop);
            }
        }
        #endregion  // Data Connection

        #region Voice Call
        private void buttonDial_Click(object sender, EventArgs e)
        {
            uint uRet = 0;
            listBoxPhoneStatus.Items.Clear();

            if (myTapi.TAPI_IsRadioEnabled() == false)
                MessageBox.Show(WANSample.Properties.Resources.radioMustBeEnabled);
            else
                if (textBoxPhNumber.Text.Length > 0)
                {
                    listBoxPhoneStatus.Items.Add(WANSample.Properties.Resources.dialing);
                    Application.DoEvents();

                    uRet = myTapi.TAPI_MakeCall(textBoxPhNumber.Text);
                    if (uRet == (uint)WANSample.Tapi.LINECALLRETURN.LINEERR_OK)
                    {
                        buttonDial.Enabled = false;
                        buttonHangup.Enabled = true;
                    }
                }
        }

        private void buttonHangup_Click(object sender, EventArgs e)
        {
            myTapi.TAPI_DropCall();
            buttonDial.Enabled = true;
            buttonHangup.Enabled = false;
        }

        private void buttonAnswer_Click(object sender, EventArgs e)
        {
            myTapi.TAPI_AnswerCall();
            buttonAnswer.Enabled = false;
        }
        #endregion  // Voice Call

        #region Send SMS
        private void buttonSendSms_Click(object sender, EventArgs e)
        {
            listBoxSmsStatus.Items.Clear();
            listBoxSmsStatus.Items.Add(WANSample.Properties.Resources.attempting);
            Application.DoEvents();

            // Send the SMS message
            SmsMessage msg = new SmsMessage(textBoxAddress.Text, textBoxMsg.Text);

            try
            {
                msg.Send();
            }
            catch (System.Exception er)
            {
                listBoxSmsStatus.Items.Add(WANSample.Properties.Resources.failed + er.ToString());
            }
            finally
            {
                listBoxSmsStatus.Items.Add(WANSample.Properties.Resources.messageSent);
            }
        }
        #endregion  // Send SMS

        #region Radio Status
        private void checkBoxEnableRadio_Click(object sender, EventArgs e)
        {
            FormMsg fMsg = new FormMsg(WANSample.Properties.Resources.pleaseWaitRadioSet);  // Creates the form object

            //fMsg.DoScale();

            fMsg.Show();
            Application.DoEvents();

            uint ret = 0;
            if ((ret = myTapi.TAPI_SetRadioState(checkBoxEnableRadio.Checked)) !=
                (uint)WANSample.Tapi.LINECALLRETURN.LINEERR_OK)
            {
                checkBoxEnableRadio.Checked = !checkBoxEnableRadio.Checked;
                statusBar1.Text = WANSample.Properties.Resources.failedToSetRadio;
            }

            PopulateSettings(null, null);
            fMsg.Close();
        }

        private void PopulateSettings(object sender, EventArgs e)
        {
            listViewSettings.Items.Clear();

            ListViewItem lv1 = new ListViewItem("System Type");
            listViewSettings.Items.Add(lv1);

            uint lsType = myTapi.TAPI_GetSystemType();

            if (((lsType & ((uint)WANSample.Tapi.LINESYSTEMTYPE.LINESYSTEMTYPE_GSM)) != 0)
                        || ((lsType & ((uint)WANSample.Tapi.LINESYSTEMTYPE.LINESYSTEMTYPE_GPRS)) != 0)
                        || ((lsType & ((uint)WANSample.Tapi.LINESYSTEMTYPE.LINESYSTEMTYPE_EDGE)) != 0)
                        || ((lsType & ((uint)WANSample.Tapi.LINESYSTEMTYPE.LINESYSTEMTYPE_UMTS)) != 0)
                        || ((lsType & ((uint)WANSample.Tapi.LINESYSTEMTYPE.LINESYSTEMTYPE_HSDPA)) != 0))
            {
                lv1.SubItems.Add("GSM");
            }
            else
            {
                lv1.SubItems.Add("Unknown!");
            }

            // Signal Strength
            ListViewItem lv2 = new ListViewItem("Signal Strength");
            listViewSettings.Items.Add(lv2);
            lv2.SubItems.Add(myTapi.TAPI_GetSignalStrength().ToString() + " %");

            // Network Status
            ListViewItem lv3 = new ListViewItem("Network Status");
            listViewSettings.Items.Add(lv3);
            lv3.SubItems.Add(myTapi.TAPI_GetNetworkStatus().ToString());

            // Network Operator
            ListViewItem lv4 = new ListViewItem("Network Operator");
            listViewSettings.Items.Add(lv4);
            lv4.SubItems.Add(myTapi.TAPI_GetNetworkOperator());

            // Manufacturer
            myTapi.TAPI_GetGeneralInfo();
            ListViewItem lv5 = new ListViewItem("Radio Mfg");
            listViewSettings.Items.Add(lv5);
            lv5.SubItems.Add(myTapi.lineGeneralInfo.manufacturer);
            // Revision
            ListViewItem lv6 = new ListViewItem("Radio FW");
            listViewSettings.Items.Add(lv6);
            lv6.SubItems.Add(myTapi.lineGeneralInfo.revision);
            // Model
            ListViewItem lv7 = new ListViewItem("Radio Model");
            listViewSettings.Items.Add(lv7);
            lv7.SubItems.Add(myTapi.lineGeneralInfo.model);
            // IMEI
            ListViewItem lv8 = new ListViewItem("IMEI");
            listViewSettings.Items.Add(lv8);
            lv8.SubItems.Add(myTapi.lineGeneralInfo.IMEI);
            // IMSI or SIMId
            ListViewItem lv9;
            if (lsType == (uint)WANSample.Tapi.LINESYSTEMTYPE.LINESYSTEMTYPE_IDEN)
                lv9 = new ListViewItem("SIM ID");
            else
                lv9 = new ListViewItem("IMSI");
            listViewSettings.Items.Add(lv9);
            lv9.SubItems.Add(myTapi.lineGeneralInfo.IMSIorSIMId);
            // SIM Status
            ListViewItem lv10 = new ListViewItem("SIM Status");
            listViewSettings.Items.Add(lv10);
            lv10.SubItems.Add(myTapi.lineGeneralInfo.SIMStatus);
        }

        private void timer1_Tick(object sender, EventArgs e)
        {
            if (tabControl1.SelectedIndex == 0)
            {
                timer1.Enabled = false;
                PopulateSettings(null, null);
                timer1.Enabled = true;
            }
        }
        #endregion  // Radio Status




    }
}