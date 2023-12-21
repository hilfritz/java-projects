namespace PDA
{
    partial class PDAWO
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
            this.menuItemScan = new System.Windows.Forms.MenuItem();
            this.labelWOType = new System.Windows.Forms.Label();
            this.comboBoxWOType = new System.Windows.Forms.ComboBox();
            this.buttonSearch = new System.Windows.Forms.Button();
            this.labelWOID = new System.Windows.Forms.Label();
            this.textBoxEquipID = new System.Windows.Forms.TextBox();
            this.labelEquipID = new System.Windows.Forms.Label();
            this.panelSearch = new System.Windows.Forms.Panel();
            this.textBoxWOID = new System.Windows.Forms.TextBox();
            this.labelSearchInfo = new System.Windows.Forms.Label();
            this.dataGridList = new System.Windows.Forms.DataGrid();
            this.buttonBack = new System.Windows.Forms.Button();
            this.labelEquipType = new System.Windows.Forms.Label();
            this.buttonDelAll = new System.Windows.Forms.Button();
            this.buttonDelete = new System.Windows.Forms.Button();
            this.textBoxEquipType = new System.Windows.Forms.TextBox();
            this.panelSearch.SuspendLayout();
            this.SuspendLayout();
            // 
            // mainMenu1
            // 
            this.mainMenu1.MenuItems.Add(this.menuItemScan);
            // 
            // menuItemScan
            // 
            this.menuItemScan.Text = "Scan";
            this.menuItemScan.Click += new System.EventHandler(this.MenuItemScan_Click);
            // 
            // labelWOType
            // 
            this.labelWOType.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.labelWOType.Location = new System.Drawing.Point(5, 22);
            this.labelWOType.Name = "labelWOType";
            this.labelWOType.Size = new System.Drawing.Size(80, 15);
            this.labelWOType.Text = "WO Type:";
            this.labelWOType.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // comboBoxWOType
            // 
            this.comboBoxWOType.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.comboBoxWOType.Items.Add("CM");
            this.comboBoxWOType.Items.Add("PM");
            this.comboBoxWOType.Items.Add("USER INBOX");
            this.comboBoxWOType.Location = new System.Drawing.Point(90, 19);
            this.comboBoxWOType.Name = "comboBoxWOType";
            this.comboBoxWOType.Size = new System.Drawing.Size(140, 20);
            this.comboBoxWOType.TabIndex = 1;
            this.comboBoxWOType.SelectedIndexChanged += new System.EventHandler(this.ComboBoxWOType_SelectedIndexChanged);
            // 
            // buttonSearch
            // 
            this.buttonSearch.Location = new System.Drawing.Point(5, 245);
            this.buttonSearch.Name = "buttonSearch";
            this.buttonSearch.Size = new System.Drawing.Size(50, 20);
            this.buttonSearch.TabIndex = 41;
            this.buttonSearch.Text = "Search";
            this.buttonSearch.Click += new System.EventHandler(this.ButtonSearch_Click);
            // 
            // labelWOID
            // 
            this.labelWOID.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.labelWOID.Location = new System.Drawing.Point(5, 71);
            this.labelWOID.Name = "labelWOID";
            this.labelWOID.Size = new System.Drawing.Size(80, 15);
            this.labelWOID.Text = "WO ID:";
            this.labelWOID.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // textBoxEquipID
            // 
            this.textBoxEquipID.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.textBoxEquipID.Location = new System.Drawing.Point(90, 5);
            this.textBoxEquipID.MaxLength = 30;
            this.textBoxEquipID.Name = "textBoxEquipID";
            this.textBoxEquipID.Size = new System.Drawing.Size(140, 19);
            this.textBoxEquipID.TabIndex = 2;
            // 
            // labelEquipID
            // 
            this.labelEquipID.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.labelEquipID.Location = new System.Drawing.Point(5, 7);
            this.labelEquipID.Name = "labelEquipID";
            this.labelEquipID.Size = new System.Drawing.Size(80, 15);
            this.labelEquipID.Text = "Equipment ID:";
            this.labelEquipID.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // panelSearch
            // 
            this.panelSearch.Controls.Add(this.comboBoxWOType);
            this.panelSearch.Controls.Add(this.labelWOType);
            this.panelSearch.Controls.Add(this.textBoxWOID);
            this.panelSearch.Controls.Add(this.labelWOID);
            this.panelSearch.Controls.Add(this.labelSearchInfo);
            this.panelSearch.Location = new System.Drawing.Point(0, 30);
            this.panelSearch.Name = "panelSearch";
            this.panelSearch.Size = new System.Drawing.Size(240, 159);
            // 
            // textBoxWOID
            // 
            this.textBoxWOID.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.textBoxWOID.Location = new System.Drawing.Point(90, 69);
            this.textBoxWOID.MaxLength = 20;
            this.textBoxWOID.Name = "textBoxWOID";
            this.textBoxWOID.Size = new System.Drawing.Size(140, 19);
            this.textBoxWOID.TabIndex = 3;
            // 
            // labelSearchInfo
            // 
            this.labelSearchInfo.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.labelSearchInfo.Location = new System.Drawing.Point(5, 95);
            this.labelSearchInfo.Name = "labelSearchInfo";
            this.labelSearchInfo.Size = new System.Drawing.Size(230, 40);
            this.labelSearchInfo.Text = "Search...";
            this.labelSearchInfo.TextAlign = System.Drawing.ContentAlignment.TopCenter;
            // 
            // dataGridList
            // 
            this.dataGridList.BackgroundColor = System.Drawing.Color.FromArgb(((int)(((byte)(128)))), ((int)(((byte)(128)))), ((int)(((byte)(128)))));
            this.dataGridList.Location = new System.Drawing.Point(5, 40);
            this.dataGridList.Name = "dataGridList";
            this.dataGridList.Size = new System.Drawing.Size(230, 195);
            this.dataGridList.TabIndex = 10;
            this.dataGridList.Visible = false;
            // 
            // buttonBack
            // 
            this.buttonBack.Location = new System.Drawing.Point(185, 245);
            this.buttonBack.Name = "buttonBack";
            this.buttonBack.Size = new System.Drawing.Size(50, 20);
            this.buttonBack.TabIndex = 44;
            this.buttonBack.Text = "Logout";
            this.buttonBack.Click += new System.EventHandler(this.ButtonBack_Click);
            // 
            // labelEquipType
            // 
            this.labelEquipType.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.labelEquipType.Location = new System.Drawing.Point(10, 22);
            this.labelEquipType.Name = "labelEquipType";
            this.labelEquipType.Size = new System.Drawing.Size(90, 15);
            this.labelEquipType.Text = "Equipment Type:";
            this.labelEquipType.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // buttonDelAll
            // 
            this.buttonDelAll.Location = new System.Drawing.Point(115, 245);
            this.buttonDelAll.Name = "buttonDelAll";
            this.buttonDelAll.Size = new System.Drawing.Size(65, 20);
            this.buttonDelAll.TabIndex = 43;
            this.buttonDelAll.Text = "Delete All";
            this.buttonDelAll.Click += new System.EventHandler(this.ButtonDelAll_Click);
            // 
            // buttonDelete
            // 
            this.buttonDelete.Location = new System.Drawing.Point(60, 245);
            this.buttonDelete.Name = "buttonDelete";
            this.buttonDelete.Size = new System.Drawing.Size(50, 20);
            this.buttonDelete.TabIndex = 42;
            this.buttonDelete.Text = "Delete";
            this.buttonDelete.Click += new System.EventHandler(this.ButtonDelete_Click);
            // 
            // textBoxEquipType
            // 
            this.textBoxEquipType.BorderStyle = System.Windows.Forms.BorderStyle.None;
            this.textBoxEquipType.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.textBoxEquipType.Location = new System.Drawing.Point(105, 21);
            this.textBoxEquipType.Name = "textBoxEquipType";
            this.textBoxEquipType.ReadOnly = true;
            this.textBoxEquipType.Size = new System.Drawing.Size(130, 19);
            this.textBoxEquipType.TabIndex = 16;
            // 
            // PDAWO
            // 
            this.AutoScaleDimensions = new System.Drawing.SizeF(96F, 96F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Dpi;
            this.AutoScroll = true;
            this.ClientSize = new System.Drawing.Size(240, 268);
            this.ControlBox = false;
            this.Controls.Add(this.textBoxEquipType);
            this.Controls.Add(this.buttonDelete);
            this.Controls.Add(this.buttonDelAll);
            this.Controls.Add(this.labelEquipType);
            this.Controls.Add(this.labelEquipID);
            this.Controls.Add(this.textBoxEquipID);
            this.Controls.Add(this.buttonBack);
            this.Controls.Add(this.panelSearch);
            this.Controls.Add(this.buttonSearch);
            this.Controls.Add(this.dataGridList);
            this.Menu = this.mainMenu1;
            this.Name = "PDAWO";
            this.Text = "WO Selection";
            this.panelSearch.ResumeLayout(false);
            this.ResumeLayout(false);

        }

        #endregion

        private System.Windows.Forms.Label labelWOType;
        private System.Windows.Forms.ComboBox comboBoxWOType;
        private System.Windows.Forms.Button buttonSearch;
        private System.Windows.Forms.Label labelWOID;
        private System.Windows.Forms.TextBox textBoxEquipID;
        private System.Windows.Forms.Label labelEquipID;
        private System.Windows.Forms.Panel panelSearch;
        private System.Windows.Forms.Label labelSearchInfo;
        private System.Windows.Forms.TextBox textBoxWOID;
        private System.Windows.Forms.DataGrid dataGridList;
        private System.Windows.Forms.Button buttonBack;
        private System.Windows.Forms.Label labelEquipType;
        private System.Windows.Forms.Button buttonDelAll;
        private System.Windows.Forms.Button buttonDelete;
        private System.Windows.Forms.MenuItem menuItemScan;
        private System.Windows.Forms.TextBox textBoxEquipType;
    }
}

