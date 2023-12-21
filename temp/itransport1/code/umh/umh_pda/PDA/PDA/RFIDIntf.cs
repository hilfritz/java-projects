// <copyright file="RFIDIntf.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA
{
    using System;
    using System.Collections.Generic;
    using System.Text;
    using System.Windows.Forms;
    using Share;

    /// <summary>
    /// The interface between the appliation UI and the virtual RFID reader port.
    /// Used when the RFID is scanned from a separate application.
    /// </summary>
    public class RFIDIntf
    {
        private PDALogin pdaLogin;
        private RFIDVPort rfidVPort = null;

        public RFIDIntf(PDALogin form)
        {
            this.pdaLogin = form;
            this.rfidVPort = new RFIDVPort();
            this.SubscribeEvents();
        }

        public void CloseIntf()
        {
            this.rfidVPort.ClosePort();
            this.rfidVPort = null;
        }

        private void SubscribeEvents()
        {
            RFIDVPort.OnRFIDScanned += new EventHandler(this.OnRFIDScanned);
        }

        private void OnRFIDScanned(object sender, EventArgs e)
        {
            try
            {
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, "PDA:RFIDIntf:OnRFIDScanned:Tag ID is received.");
                switch (Common.ScreenStack.Peek())
                {
                    case Common.Screen.CMWODETAILS:
                        this.pdaLogin.WOSelScrn.TaskScrnCM.Invoke(this.pdaLogin.WOSelScrn.TaskScrnCM.CMWORFIDScanned, (byte[])sender);
                        break;
                    case Common.Screen.PMWODETAILS:
                        this.pdaLogin.WOSelScrn.TaskScrnPM.Invoke(this.pdaLogin.WOSelScrn.TaskScrnPM.PMWORFIDScanned, (byte[])sender);
                        break;
                    case Common.Screen.WOSEARCH:
                        this.pdaLogin.WOSelScrn.Invoke(this.pdaLogin.WOSelScrn.WORFIDScanned, (byte[])sender);
                        break;
                    default:
                        Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("PDA:RFIDIntf:OnRFIDScanned:Invalid RFID scanning on {0}.", Common.ScreenStack.Peek()));
                        break;
                }

                Application.DoEvents();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:RFIDIntf:OnRFIDScanned:" + ex.Message);
            }
        }
    }
}
