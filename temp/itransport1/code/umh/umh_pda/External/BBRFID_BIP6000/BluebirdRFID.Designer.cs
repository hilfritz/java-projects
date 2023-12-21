namespace BluebirdRFID
{
    partial class BluebirdRFID
    {
        /// <summary>
        /// 필수 디자이너 변수입니다.
        /// </summary>
        private System.ComponentModel.IContainer components = null;
        private System.Windows.Forms.MainMenu mainMenu1;

        /// <summary>
        /// 사용 중인 모든 리소스를 정리합니다.
        /// </summary>
        /// <param name="disposing">관리되는 리소스를 삭제해야 하면 true이고, 그렇지 않으면 false입니다.</param>
        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows Form 디자이너에서 생성한 코드

        /// <summary>
        /// 디자이너 지원에 필요한 메서드입니다.
        /// 이 메서드의 내용을 코드 편집기로 수정하지 마십시오.
        /// </summary>
        private void InitializeComponent()
        {
            this.mainMenu1 = new System.Windows.Forms.MainMenu();
            this.m_btnOpen = new System.Windows.Forms.Button();
            this.m_btnClose = new System.Windows.Forms.Button();
            this.m_btnExit = new System.Windows.Forms.Button();
            this.m_cmbCardlist = new System.Windows.Forms.ComboBox();
            this.m_cmbCommandlist = new System.Windows.Forms.ComboBox();
            this.m_btnExecute = new System.Windows.Forms.Button();
            this.m_tbxBoard = new System.Windows.Forms.TextBox();
            this.textBoxEquipID = new System.Windows.Forms.TextBox();
            this.SuspendLayout();
            // 
            // m_btnOpen
            // 
            this.m_btnOpen.Location = new System.Drawing.Point(4, 4);
            this.m_btnOpen.Name = "m_btnOpen";
            this.m_btnOpen.Size = new System.Drawing.Size(72, 20);
            this.m_btnOpen.TabIndex = 0;
            this.m_btnOpen.Text = "Open";
            this.m_btnOpen.Click += new System.EventHandler(this.m_btnOpen_Click);
            // 
            // m_btnClose
            // 
            this.m_btnClose.Location = new System.Drawing.Point(82, 4);
            this.m_btnClose.Name = "m_btnClose";
            this.m_btnClose.Size = new System.Drawing.Size(72, 20);
            this.m_btnClose.TabIndex = 0;
            this.m_btnClose.Text = "Close";
            this.m_btnClose.Click += new System.EventHandler(this.m_btnClose_Click);
            // 
            // m_btnExit
            // 
            this.m_btnExit.Location = new System.Drawing.Point(160, 4);
            this.m_btnExit.Name = "m_btnExit";
            this.m_btnExit.Size = new System.Drawing.Size(72, 20);
            this.m_btnExit.TabIndex = 0;
            this.m_btnExit.Text = "Exit";
            this.m_btnExit.Click += new System.EventHandler(this.m_btnExit_Click);
            // 
            // m_cmbCardlist
            // 
            this.m_cmbCardlist.Location = new System.Drawing.Point(4, 31);
            this.m_cmbCardlist.Name = "m_cmbCardlist";
            this.m_cmbCardlist.Size = new System.Drawing.Size(150, 22);
            this.m_cmbCardlist.TabIndex = 1;
            this.m_cmbCardlist.SelectedIndexChanged += new System.EventHandler(this.m_cmbCardlist_SelectedIndexChanged);
            // 
            // m_cmbCommandlist
            // 
            this.m_cmbCommandlist.Location = new System.Drawing.Point(4, 59);
            this.m_cmbCommandlist.Name = "m_cmbCommandlist";
            this.m_cmbCommandlist.Size = new System.Drawing.Size(150, 22);
            this.m_cmbCommandlist.TabIndex = 1;
            // 
            // m_btnExecute
            // 
            this.m_btnExecute.Location = new System.Drawing.Point(160, 31);
            this.m_btnExecute.Name = "m_btnExecute";
            this.m_btnExecute.Size = new System.Drawing.Size(72, 78);
            this.m_btnExecute.TabIndex = 0;
            this.m_btnExecute.Text = "Execute";
            this.m_btnExecute.Click += new System.EventHandler(this.m_btnExecute_Click);
            // 
            // m_tbxBoard
            // 
            this.m_tbxBoard.Location = new System.Drawing.Point(4, 115);
            this.m_tbxBoard.Multiline = true;
            this.m_tbxBoard.Name = "m_tbxBoard";
            this.m_tbxBoard.ScrollBars = System.Windows.Forms.ScrollBars.Vertical;
            this.m_tbxBoard.Size = new System.Drawing.Size(228, 150);
            this.m_tbxBoard.TabIndex = 2;
            // 
            // textBoxEquipID
            // 
            this.textBoxEquipID.Location = new System.Drawing.Point(4, 88);
            this.textBoxEquipID.Name = "textBoxEquipID";
            this.textBoxEquipID.Size = new System.Drawing.Size(150, 21);
            this.textBoxEquipID.TabIndex = 3;
            // 
            // BluebirdRFID
            // 
            this.AutoScaleDimensions = new System.Drawing.SizeF(96F, 96F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Dpi;
            this.AutoScroll = true;
            this.ClientSize = new System.Drawing.Size(240, 268);
            this.Controls.Add(this.textBoxEquipID);
            this.Controls.Add(this.m_tbxBoard);
            this.Controls.Add(this.m_cmbCommandlist);
            this.Controls.Add(this.m_cmbCardlist);
            this.Controls.Add(this.m_btnExecute);
            this.Controls.Add(this.m_btnExit);
            this.Controls.Add(this.m_btnClose);
            this.Controls.Add(this.m_btnOpen);
            this.Menu = this.mainMenu1;
            this.Name = "BluebirdRFID";
            this.Text = "Form1";
            this.ResumeLayout(false);

        }

        #endregion

        private System.Windows.Forms.Button m_btnOpen;
        private System.Windows.Forms.Button m_btnClose;
        private System.Windows.Forms.Button m_btnExit;
        private System.Windows.Forms.ComboBox m_cmbCardlist;
        private System.Windows.Forms.ComboBox m_cmbCommandlist;
        private System.Windows.Forms.Button m_btnExecute;
        private System.Windows.Forms.TextBox m_tbxBoard;
        public System.Windows.Forms.TextBox textBoxEquipID;
    }
}

