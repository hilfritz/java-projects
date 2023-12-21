namespace PDA
{
    partial class PDATaskPM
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
            this.tabControlTask = new System.Windows.Forms.TabControl();
            this.PMPage1 = new System.Windows.Forms.TabPage();
            this.textBox12 = new System.Windows.Forms.TextBox();
            this.label12 = new System.Windows.Forms.Label();
            this.textBox18 = new System.Windows.Forms.TextBox();
            this.label18 = new System.Windows.Forms.Label();
            this.textBox17 = new System.Windows.Forms.TextBox();
            this.textBox16 = new System.Windows.Forms.TextBox();
            this.textBox15 = new System.Windows.Forms.TextBox();
            this.label17 = new System.Windows.Forms.Label();
            this.label16 = new System.Windows.Forms.Label();
            this.label15 = new System.Windows.Forms.Label();
            this.textBox14 = new System.Windows.Forms.TextBox();
            this.label14 = new System.Windows.Forms.Label();
            this.textBox13 = new System.Windows.Forms.TextBox();
            this.label13 = new System.Windows.Forms.Label();
            this.textBox11 = new System.Windows.Forms.TextBox();
            this.label11 = new System.Windows.Forms.Label();
            this.PMPage2 = new System.Windows.Forms.TabPage();
            this.comboBox21 = new System.Windows.Forms.ComboBox();
            this.label21 = new System.Windows.Forms.Label();
            this.textBoxRemarks = new System.Windows.Forms.TextBox();
            this.checkBoxDefect = new System.Windows.Forms.CheckBox();
            this.labelRemarks = new System.Windows.Forms.Label();
            this.buttonSave = new System.Windows.Forms.Button();
            this.buttonClose = new System.Windows.Forms.Button();
            this.buttonSend = new System.Windows.Forms.Button();
            this.buttonBack = new System.Windows.Forms.Button();
            this.tabControlTask.SuspendLayout();
            this.PMPage1.SuspendLayout();
            this.PMPage2.SuspendLayout();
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
            // tabControlTask
            // 
            this.tabControlTask.Controls.Add(this.PMPage1);
            this.tabControlTask.Controls.Add(this.PMPage2);
            this.tabControlTask.Location = new System.Drawing.Point(0, 0);
            this.tabControlTask.Name = "tabControlTask";
            this.tabControlTask.SelectedIndex = 0;
            this.tabControlTask.Size = new System.Drawing.Size(240, 235);
            this.tabControlTask.TabIndex = 0;
            // 
            // PMPage1
            // 
            this.PMPage1.Controls.Add(this.textBox12);
            this.PMPage1.Controls.Add(this.label12);
            this.PMPage1.Controls.Add(this.textBox18);
            this.PMPage1.Controls.Add(this.label18);
            this.PMPage1.Controls.Add(this.textBox17);
            this.PMPage1.Controls.Add(this.textBox16);
            this.PMPage1.Controls.Add(this.textBox15);
            this.PMPage1.Controls.Add(this.label17);
            this.PMPage1.Controls.Add(this.label16);
            this.PMPage1.Controls.Add(this.label15);
            this.PMPage1.Controls.Add(this.textBox14);
            this.PMPage1.Controls.Add(this.label14);
            this.PMPage1.Controls.Add(this.textBox13);
            this.PMPage1.Controls.Add(this.label13);
            this.PMPage1.Controls.Add(this.textBox11);
            this.PMPage1.Controls.Add(this.label11);
            this.PMPage1.Location = new System.Drawing.Point(0, 0);
            this.PMPage1.Name = "PMPage1";
            this.PMPage1.Size = new System.Drawing.Size(240, 212);
            this.PMPage1.Text = "Page1";
            // 
            // textBox12
            // 
            this.textBox12.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.textBox12.Location = new System.Drawing.Point(95, 29);
            this.textBox12.MaxLength = 20;
            this.textBox12.Name = "textBox12";
            this.textBox12.ReadOnly = true;
            this.textBox12.Size = new System.Drawing.Size(140, 19);
            this.textBox12.TabIndex = 82;
            this.textBox12.GotFocus += new System.EventHandler(this.ActivateFields);
            // 
            // label12
            // 
            this.label12.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.label12.Location = new System.Drawing.Point(5, 31);
            this.label12.Name = "label12";
            this.label12.Size = new System.Drawing.Size(90, 15);
            this.label12.Text = "Task WO ID:";
            this.label12.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // textBox18
            // 
            this.textBox18.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.textBox18.Location = new System.Drawing.Point(125, 187);
            this.textBox18.MaxLength = 50;
            this.textBox18.Name = "textBox18";
            this.textBox18.Size = new System.Drawing.Size(110, 19);
            this.textBox18.TabIndex = 2;
            this.textBox18.GotFocus += new System.EventHandler(this.ActivateFields);
            // 
            // label18
            // 
            this.label18.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.label18.Location = new System.Drawing.Point(5, 189);
            this.label18.Name = "label18";
            this.label18.Size = new System.Drawing.Size(120, 15);
            this.label18.Text = "Contractor Name:";
            this.label18.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // textBox17
            // 
            this.textBox17.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.textBox17.Location = new System.Drawing.Point(125, 161);
            this.textBox17.MaxLength = 30;
            this.textBox17.Name = "textBox17";
            this.textBox17.Size = new System.Drawing.Size(110, 19);
            this.textBox17.TabIndex = 1;
            this.textBox17.GotFocus += new System.EventHandler(this.ActivateFields);
            this.textBox17.LostFocus += new System.EventHandler(this.TextBox17_LostFocus);
            // 
            // textBox16
            // 
            this.textBox16.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.textBox16.Location = new System.Drawing.Point(125, 131);
            this.textBox16.MaxLength = 30;
            this.textBox16.Name = "textBox16";
            this.textBox16.ReadOnly = true;
            this.textBox16.Size = new System.Drawing.Size(110, 19);
            this.textBox16.TabIndex = 86;
            this.textBox16.GotFocus += new System.EventHandler(this.ActivateFields);
            // 
            // textBox15
            // 
            this.textBox15.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.textBox15.Location = new System.Drawing.Point(95, 101);
            this.textBox15.MaxLength = 30;
            this.textBox15.Name = "textBox15";
            this.textBox15.ReadOnly = true;
            this.textBox15.Size = new System.Drawing.Size(140, 19);
            this.textBox15.TabIndex = 85;
            this.textBox15.GotFocus += new System.EventHandler(this.ActivateFields);
            // 
            // label17
            // 
            this.label17.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.label17.Location = new System.Drawing.Point(5, 155);
            this.label17.Name = "label17";
            this.label17.Size = new System.Drawing.Size(120, 25);
            this.label17.Text = "Actual Service \nCompletion Date/Time:";
            this.label17.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // label16
            // 
            this.label16.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.label16.Location = new System.Drawing.Point(5, 125);
            this.label16.Name = "label16";
            this.label16.Size = new System.Drawing.Size(120, 25);
            this.label16.Text = "Actual Service \nStart Date/Time:";
            this.label16.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // label15
            // 
            this.label15.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.label15.Location = new System.Drawing.Point(5, 103);
            this.label15.Name = "label15";
            this.label15.Size = new System.Drawing.Size(90, 15);
            this.label15.Text = "Equipment Type:";
            this.label15.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // textBox14
            // 
            this.textBox14.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.textBox14.Location = new System.Drawing.Point(95, 77);
            this.textBox14.MaxLength = 30;
            this.textBox14.Name = "textBox14";
            this.textBox14.ReadOnly = true;
            this.textBox14.Size = new System.Drawing.Size(140, 19);
            this.textBox14.TabIndex = 84;
            this.textBox14.GotFocus += new System.EventHandler(this.ActivateFields);
            // 
            // label14
            // 
            this.label14.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.label14.Location = new System.Drawing.Point(5, 79);
            this.label14.Name = "label14";
            this.label14.Size = new System.Drawing.Size(90, 15);
            this.label14.Text = "Location:";
            this.label14.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // textBox13
            // 
            this.textBox13.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.textBox13.Location = new System.Drawing.Point(95, 53);
            this.textBox13.MaxLength = 30;
            this.textBox13.Name = "textBox13";
            this.textBox13.ReadOnly = true;
            this.textBox13.Size = new System.Drawing.Size(140, 19);
            this.textBox13.TabIndex = 83;
            this.textBox13.GotFocus += new System.EventHandler(this.ActivateFields);
            // 
            // label13
            // 
            this.label13.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.label13.Location = new System.Drawing.Point(5, 55);
            this.label13.Name = "label13";
            this.label13.Size = new System.Drawing.Size(90, 15);
            this.label13.Text = "Equipment ID:";
            this.label13.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // textBox11
            // 
            this.textBox11.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.textBox11.Location = new System.Drawing.Point(95, 5);
            this.textBox11.MaxLength = 20;
            this.textBox11.Name = "textBox11";
            this.textBox11.ReadOnly = true;
            this.textBox11.Size = new System.Drawing.Size(140, 19);
            this.textBox11.TabIndex = 81;
            this.textBox11.GotFocus += new System.EventHandler(this.ActivateFields);
            // 
            // label11
            // 
            this.label11.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.label11.Location = new System.Drawing.Point(5, 7);
            this.label11.Name = "label11";
            this.label11.Size = new System.Drawing.Size(90, 15);
            this.label11.Text = "PM WO Num:";
            this.label11.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // PMPage2
            // 
            this.PMPage2.Controls.Add(this.comboBox21);
            this.PMPage2.Controls.Add(this.label21);
            this.PMPage2.Controls.Add(this.textBoxRemarks);
            this.PMPage2.Controls.Add(this.checkBoxDefect);
            this.PMPage2.Controls.Add(this.labelRemarks);
            this.PMPage2.Location = new System.Drawing.Point(0, 0);
            this.PMPage2.Name = "PMPage2";
            this.PMPage2.Size = new System.Drawing.Size(240, 212);
            this.PMPage2.Text = "Page2";
            // 
            // comboBox21
            // 
            this.comboBox21.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.comboBox21.Location = new System.Drawing.Point(85, 34);
            this.comboBox21.Name = "comboBox21";
            this.comboBox21.Size = new System.Drawing.Size(140, 20);
            this.comboBox21.TabIndex = 61;
            this.comboBox21.GotFocus += new System.EventHandler(this.ComboBox21_GotFocus);
            // 
            // label21
            // 
            this.label21.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.label21.Location = new System.Drawing.Point(15, 37);
            this.label21.Name = "label21";
            this.label21.Size = new System.Drawing.Size(70, 15);
            this.label21.Text = "Failure Class:";
            // 
            // textBoxRemarks
            // 
            this.textBoxRemarks.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.textBoxRemarks.Location = new System.Drawing.Point(15, 60);
            this.textBoxRemarks.MaxLength = 256;
            this.textBoxRemarks.Multiline = true;
            this.textBoxRemarks.Name = "textBoxRemarks";
            this.textBoxRemarks.Size = new System.Drawing.Size(210, 130);
            this.textBoxRemarks.TabIndex = 4;
            this.textBoxRemarks.GotFocus += new System.EventHandler(this.ActivateFields);
            // 
            // checkBoxDefect
            // 
            this.checkBoxDefect.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.checkBoxDefect.Location = new System.Drawing.Point(125, 11);
            this.checkBoxDefect.Name = "checkBoxDefect";
            this.checkBoxDefect.Size = new System.Drawing.Size(100, 20);
            this.checkBoxDefect.TabIndex = 3;
            this.checkBoxDefect.Text = "Defect found";
            this.checkBoxDefect.CheckStateChanged += new System.EventHandler(this.CheckBoxDefect_CheckStateChanged);
            // 
            // labelRemarks
            // 
            this.labelRemarks.Font = new System.Drawing.Font("Tahoma", 8F, System.Drawing.FontStyle.Regular);
            this.labelRemarks.Location = new System.Drawing.Point(15, 14);
            this.labelRemarks.Name = "labelRemarks";
            this.labelRemarks.Size = new System.Drawing.Size(100, 15);
            this.labelRemarks.Text = "PM Remarks:";
            // 
            // buttonSave
            // 
            this.buttonSave.Location = new System.Drawing.Point(60, 245);
            this.buttonSave.Name = "buttonSave";
            this.buttonSave.Size = new System.Drawing.Size(50, 20);
            this.buttonSave.TabIndex = 42;
            this.buttonSave.Text = "Save";
            this.buttonSave.Click += new System.EventHandler(this.ButtonSave_Click);
            // 
            // buttonClose
            // 
            this.buttonClose.Location = new System.Drawing.Point(115, 245);
            this.buttonClose.Name = "buttonClose";
            this.buttonClose.Size = new System.Drawing.Size(50, 20);
            this.buttonClose.TabIndex = 43;
            this.buttonClose.Text = "Close";
            this.buttonClose.Click += new System.EventHandler(this.ButtonClose_Click);
            // 
            // buttonSend
            // 
            this.buttonSend.Location = new System.Drawing.Point(5, 245);
            this.buttonSend.Name = "buttonSend";
            this.buttonSend.Size = new System.Drawing.Size(50, 20);
            this.buttonSend.TabIndex = 41;
            this.buttonSend.Text = "Send";
            this.buttonSend.Click += new System.EventHandler(this.ButtonSend_Click);
            // 
            // buttonBack
            // 
            this.buttonBack.Location = new System.Drawing.Point(185, 245);
            this.buttonBack.Name = "buttonBack";
            this.buttonBack.Size = new System.Drawing.Size(50, 20);
            this.buttonBack.TabIndex = 44;
            this.buttonBack.Text = "Back";
            this.buttonBack.Click += new System.EventHandler(this.ButtonBack_Click);
            // 
            // PDATaskPM
            // 
            this.AutoScaleDimensions = new System.Drawing.SizeF(96F, 96F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Dpi;
            this.AutoScroll = true;
            this.ClientSize = new System.Drawing.Size(240, 268);
            this.ControlBox = false;
            this.Controls.Add(this.buttonBack);
            this.Controls.Add(this.buttonSend);
            this.Controls.Add(this.buttonClose);
            this.Controls.Add(this.buttonSave);
            this.Controls.Add(this.tabControlTask);
            this.Menu = this.mainMenu1;
            this.Name = "PDATaskPM";
            this.Text = "PM WO Details";
            this.tabControlTask.ResumeLayout(false);
            this.PMPage1.ResumeLayout(false);
            this.PMPage2.ResumeLayout(false);
            this.ResumeLayout(false);

        }

        #endregion

        private System.Windows.Forms.TabControl tabControlTask;
        private System.Windows.Forms.TabPage PMPage1;
        private System.Windows.Forms.TabPage PMPage2;
        private System.Windows.Forms.Button buttonSave;
        private System.Windows.Forms.Button buttonClose;
        private System.Windows.Forms.Button buttonSend;
        private System.Windows.Forms.Label label11;
        private System.Windows.Forms.TextBox textBox13;
        private System.Windows.Forms.Label label13;
        private System.Windows.Forms.TextBox textBox11;
        private System.Windows.Forms.Label label14;
        private System.Windows.Forms.Label label17;
        private System.Windows.Forms.Label label16;
        private System.Windows.Forms.Label label15;
        private System.Windows.Forms.TextBox textBox14;
        private System.Windows.Forms.TextBox textBox17;
        private System.Windows.Forms.TextBox textBox16;
        private System.Windows.Forms.TextBox textBox15;
        private System.Windows.Forms.TextBox textBox18;
        private System.Windows.Forms.Label label18;
        private System.Windows.Forms.CheckBox checkBoxDefect;
        private System.Windows.Forms.Label labelRemarks;
        private System.Windows.Forms.TextBox textBoxRemarks;
        private System.Windows.Forms.Label label21;
        private System.Windows.Forms.ComboBox comboBox21;
        private System.Windows.Forms.TextBox textBox12;
        private System.Windows.Forms.Label label12;
        private System.Windows.Forms.Button buttonBack;
        private System.Windows.Forms.MenuItem menuItemScan;
    }
}