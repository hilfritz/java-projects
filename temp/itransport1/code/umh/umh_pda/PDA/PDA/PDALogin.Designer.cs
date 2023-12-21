namespace PDA
{
    partial class PDALogin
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
            System.ComponentModel.ComponentResourceManager resources = new System.ComponentModel.ComponentResourceManager(typeof(PDALogin));
            this.mainMenu1 = new System.Windows.Forms.MainMenu();
            this.labelInfo = new System.Windows.Forms.Label();
            this.panel1 = new System.Windows.Forms.Panel();
            this.buttonExit = new System.Windows.Forms.Button();
            this.buttonSignIn = new System.Windows.Forms.Button();
            this.textBoxPwd = new System.Windows.Forms.TextBox();
            this.labelPwd = new System.Windows.Forms.Label();
            this.textBoxUserID = new System.Windows.Forms.TextBox();
            this.labelUserID = new System.Windows.Forms.Label();
            this.labelUMH = new System.Windows.Forms.Label();
            this.pictureBoxSteria = new System.Windows.Forms.PictureBox();
            this.labelAck = new System.Windows.Forms.Label();
            this.panel1.SuspendLayout();
            this.SuspendLayout();
            // 
            // labelInfo
            // 
            this.labelInfo.Location = new System.Drawing.Point(25, 180);
            this.labelInfo.Name = "labelInfo";
            this.labelInfo.Size = new System.Drawing.Size(190, 30);
            this.labelInfo.Text = "Info...";
            this.labelInfo.TextAlign = System.Drawing.ContentAlignment.TopCenter;
            // 
            // panel1
            // 
            this.panel1.Controls.Add(this.buttonExit);
            this.panel1.Controls.Add(this.buttonSignIn);
            this.panel1.Controls.Add(this.textBoxPwd);
            this.panel1.Controls.Add(this.labelPwd);
            this.panel1.Controls.Add(this.textBoxUserID);
            this.panel1.Controls.Add(this.labelUserID);
            this.panel1.Location = new System.Drawing.Point(5, 50);
            this.panel1.Name = "panel1";
            this.panel1.Size = new System.Drawing.Size(230, 125);
            // 
            // buttonExit
            // 
            this.buttonExit.Location = new System.Drawing.Point(150, 80);
            this.buttonExit.Name = "buttonExit";
            this.buttonExit.Size = new System.Drawing.Size(60, 20);
            this.buttonExit.TabIndex = 5;
            this.buttonExit.Text = "Exit";
            this.buttonExit.Click += new System.EventHandler(this.ButtonExit_Click);
            // 
            // buttonSignIn
            // 
            this.buttonSignIn.Location = new System.Drawing.Point(85, 80);
            this.buttonSignIn.Name = "buttonSignIn";
            this.buttonSignIn.Size = new System.Drawing.Size(60, 20);
            this.buttonSignIn.TabIndex = 4;
            this.buttonSignIn.Text = "Sign In";
            this.buttonSignIn.Click += new System.EventHandler(this.ButtonSignIn_Click);
            // 
            // textBoxPwd
            // 
            this.textBoxPwd.Location = new System.Drawing.Point(85, 49);
            this.textBoxPwd.MaxLength = 17;
            this.textBoxPwd.Name = "textBoxPwd";
            this.textBoxPwd.PasswordChar = '*';
            this.textBoxPwd.Size = new System.Drawing.Size(125, 21);
            this.textBoxPwd.TabIndex = 2;
            // 
            // labelPwd
            // 
            this.labelPwd.Location = new System.Drawing.Point(20, 50);
            this.labelPwd.Name = "labelPwd";
            this.labelPwd.Size = new System.Drawing.Size(60, 20);
            this.labelPwd.Text = "Password:";
            this.labelPwd.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // textBoxUserID
            // 
            this.textBoxUserID.Location = new System.Drawing.Point(85, 19);
            this.textBoxUserID.MaxLength = 20;
            this.textBoxUserID.Name = "textBoxUserID";
            this.textBoxUserID.Size = new System.Drawing.Size(125, 21);
            this.textBoxUserID.TabIndex = 1;
            // 
            // labelUserID
            // 
            this.labelUserID.Location = new System.Drawing.Point(20, 20);
            this.labelUserID.Name = "labelUserID";
            this.labelUserID.Size = new System.Drawing.Size(60, 20);
            this.labelUserID.Text = "User ID:";
            this.labelUserID.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // labelUMH
            // 
            this.labelUMH.Font = new System.Drawing.Font("Tahoma", 9F, System.Drawing.FontStyle.Bold);
            this.labelUMH.ForeColor = System.Drawing.Color.Gray;
            this.labelUMH.Location = new System.Drawing.Point(10, 25);
            this.labelUMH.Name = "labelUMH";
            this.labelUMH.Size = new System.Drawing.Size(220, 20);
            this.labelUMH.Text = "Unified Maintenance Hub";
            // 
            // pictureBoxSteria
            // 
            this.pictureBoxSteria.Image = ((System.Drawing.Image)(resources.GetObject("pictureBoxSteria.Image")));
            this.pictureBoxSteria.Location = new System.Drawing.Point(130, 220);
            this.pictureBoxSteria.Name = "pictureBoxSteria";
            this.pictureBoxSteria.Size = new System.Drawing.Size(100, 40);
            this.pictureBoxSteria.SizeMode = System.Windows.Forms.PictureBoxSizeMode.StretchImage;
            this.pictureBoxSteria.Visible = false;
            // 
            // labelAck
            // 
            this.labelAck.Location = new System.Drawing.Point(25, 230);
            this.labelAck.Name = "labelAck";
            this.labelAck.Size = new System.Drawing.Size(100, 20);
            this.labelAck.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // PDALogin
            // 
            this.AutoScaleDimensions = new System.Drawing.SizeF(96F, 96F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Dpi;
            this.AutoScroll = true;
            this.ClientSize = new System.Drawing.Size(240, 268);
            this.ControlBox = false;
            this.Controls.Add(this.labelAck);
            this.Controls.Add(this.pictureBoxSteria);
            this.Controls.Add(this.labelUMH);
            this.Controls.Add(this.panel1);
            this.Controls.Add(this.labelInfo);
            this.Menu = this.mainMenu1;
            this.Name = "PDALogin";
            this.Text = "LogIn";
            this.panel1.ResumeLayout(false);
            this.ResumeLayout(false);

        }

        #endregion

        private System.Windows.Forms.Label labelInfo;
        private System.Windows.Forms.Panel panel1;
        private System.Windows.Forms.TextBox textBoxPwd;
        private System.Windows.Forms.Label labelPwd;
        private System.Windows.Forms.TextBox textBoxUserID;
        private System.Windows.Forms.Label labelUserID;
        private System.Windows.Forms.Button buttonSignIn;
        private System.Windows.Forms.Button buttonExit;
        private System.Windows.Forms.Label labelUMH;
        private System.Windows.Forms.PictureBox pictureBoxSteria;
        private System.Windows.Forms.Label labelAck;
    }
}