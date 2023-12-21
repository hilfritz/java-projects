namespace PDA
{
    partial class PDAMessage
    {
        /// <summary>
        /// Required designer variable.
        /// </summary>
        private System.ComponentModel.IContainer components = null;
        private System.Windows.Forms.MainMenu mainMenu1;

        /// <summary>
        /// Clean up any resources being used.
        /// </summary>
        /// <param name="disposing">true if managed resources should be disposed; otherwise, false.</param>
        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows Form Designer generated code

        /// <summary>
        /// Required method for Designer support - do not modify
        /// the contents of this method with the code editor.
        /// </summary>
        private void InitializeComponent()
        {
            this.mainMenu1 = new System.Windows.Forms.MainMenu();
            this.labelMsg = new System.Windows.Forms.Label();
            this.timerOneSec = new System.Windows.Forms.Timer();
            this.buttonNO = new System.Windows.Forms.Button();
            this.buttonYes = new System.Windows.Forms.Button();
            this.buttonCancel = new System.Windows.Forms.Button();
            this.SuspendLayout();
            // 
            // labelMsg
            // 
            this.labelMsg.Location = new System.Drawing.Point(25, 71);
            this.labelMsg.Name = "labelMsg";
            this.labelMsg.Size = new System.Drawing.Size(190, 60);
            this.labelMsg.Text = "Message...";
            this.labelMsg.TextAlign = System.Drawing.ContentAlignment.TopCenter;
            // 
            // timerOneSec
            // 
            this.timerOneSec.Interval = 1000;
            this.timerOneSec.Tick += new System.EventHandler(this.TimerOneSec_Tick);
            // 
            // buttonNO
            // 
            this.buttonNO.Location = new System.Drawing.Point(90, 177);
            this.buttonNO.Name = "buttonNO";
            this.buttonNO.Size = new System.Drawing.Size(60, 20);
            this.buttonNO.TabIndex = 1;
            this.buttonNO.Text = "NO";
            this.buttonNO.Click += new System.EventHandler(this.ButtonNO_Click);
            // 
            // buttonYes
            // 
            this.buttonYes.Location = new System.Drawing.Point(25, 177);
            this.buttonYes.Name = "buttonYes";
            this.buttonYes.Size = new System.Drawing.Size(60, 20);
            this.buttonYes.TabIndex = 3;
            this.buttonYes.Text = "Yes";
            this.buttonYes.Click += new System.EventHandler(this.ButtonYes_Click);
            // 
            // buttonCancel
            // 
            this.buttonCancel.Location = new System.Drawing.Point(155, 177);
            this.buttonCancel.Name = "buttonCancel";
            this.buttonCancel.Size = new System.Drawing.Size(60, 20);
            this.buttonCancel.TabIndex = 5;
            this.buttonCancel.Text = "Cancel";
            this.buttonCancel.Click += new System.EventHandler(this.ButtonCancel_Click);
            // 
            // PDAMessage
            // 
            this.AutoScaleDimensions = new System.Drawing.SizeF(96F, 96F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Dpi;
            this.AutoScroll = true;
            this.ClientSize = new System.Drawing.Size(240, 268);
            this.ControlBox = false;
            this.Controls.Add(this.buttonCancel);
            this.Controls.Add(this.buttonYes);
            this.Controls.Add(this.buttonNO);
            this.Controls.Add(this.labelMsg);
            this.Menu = this.mainMenu1;
            this.Name = "PDAMessage";
            this.Text = "Message";
            this.ResumeLayout(false);

        }

        #endregion

        private System.Windows.Forms.Label labelMsg;
        private System.Windows.Forms.Timer timerOneSec;
        private System.Windows.Forms.Button buttonNO;
        private System.Windows.Forms.Button buttonYes;
        private System.Windows.Forms.Button buttonCancel;
    }
}