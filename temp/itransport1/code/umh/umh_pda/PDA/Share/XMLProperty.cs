// <copyright file="XMLProperty.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace Share
{
    using System;
    using System.Collections.Generic;
    using System.IO;
    using System.Text;
    using System.Xml;

    public class XMLProperty
    {
        private string fileName;
        private string tagName;
        private XmlDocument xmlDoc;
        private FileStream fs;
        private XmlNodeList xmlNodeList;

        public XMLProperty(string filename, string tagname)
        {
            try
            {
                FileInfo file = new FileInfo(filename);
                DirectoryInfo directory = file.Directory;
                if (!directory.Exists)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("Share:XMLProperty:XMLProperty:{0} is not found.", directory.ToString()));
                    Directory.CreateDirectory(directory.ToString());
                }

                if (!file.Exists)
                {
                    XmlDocument doc = new XmlDocument();
                    XmlNode wosNode;
                    if (tagname.EndsWith("s"))
                    {
                        wosNode = doc.CreateElement(tagname + "es");
                    }
                    else
                    {
                        wosNode = doc.CreateElement(tagname + "s");
                    }

                    doc.AppendChild(wosNode);
                    doc.Save(file.FullName);
                }

                this.fileName = filename;
                this.tagName = tagname;
                this.fs = new FileStream(this.fileName, FileMode.Open, FileAccess.Read, FileShare.ReadWrite);
                this.xmlDoc = new XmlDocument();
                this.xmlDoc.Load(this.fs);
                this.xmlNodeList = this.xmlDoc.GetElementsByTagName(this.tagName);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "Share:XMLProperty:XMLProperty:" + ex.Message);
            }
        }

        public XmlNodeList XMLNodeList
        {
            get { return this.xmlNodeList; }
        }

        public void ReloadXMLProperty()
        {
            try
            {
                FileInfo file = new FileInfo(this.fileName);
                DirectoryInfo directory = file.Directory;
                if (!directory.Exists)
                {
                    Shared.PDALogger(Shared.LOGLEVEL.INFO, string.Format("Share:XMLProperty:ReloadXMLProperty:{0} is not found.", directory.ToString()));
                    Directory.CreateDirectory(directory.ToString());
                }

                if (!file.Exists)
                {
                    XmlDocument doc = new XmlDocument();
                    XmlNode wosNode;
                    if (this.tagName.EndsWith("s"))
                    {
                        wosNode = doc.CreateElement(this.tagName + "es");
                    }
                    else
                    {
                        wosNode = doc.CreateElement(this.tagName + "s");
                    }
                    doc.AppendChild(wosNode);
                    doc.Save(file.FullName);
                }

                this.fs = new FileStream(this.fileName, FileMode.Open, FileAccess.Read, FileShare.ReadWrite);
                this.xmlDoc = new XmlDocument();
                this.xmlDoc.Load(this.fs);
                this.xmlNodeList = this.xmlDoc.GetElementsByTagName(this.tagName);
                Shared.PDALogger(Shared.LOGLEVEL.DEBUG, string.Format("Share:XMLProperty:ReloadXMLProperty:{0} XMLProperty is reloaded.", this.fileName));
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "Share:XMLProperty:ReloadXMLProperty:" + ex.Message);
            }
        }

        public XmlNode GetNode(int i)
        {
            if (this.xmlNodeList.Count > i)
            {
                return this.xmlNodeList[i];
            }
            else return null;
        }

        public XmlNodeList GetRow(string rowname)
        {
            foreach (XmlNode xmlnode in this.xmlNodeList)
            {
                if (xmlnode.Attributes[0].InnerText.ToLower().Equals(rowname.ToLower()))
                {
                    return xmlnode.ChildNodes;
                }
            }

            return null;
        }

        public string GetColValue(XmlNodeList nodelist, string colname)
        {
            foreach (XmlNode xmlnode in nodelist)
            {
                if (xmlnode.Name.ToLower().Equals(colname.ToLower()))
                {
                    return xmlnode.InnerText;
                }
            }

            return null;
        }

        public string GetValue(string rowname, string colname)
        {
            XmlNodeList list = this.GetRow(rowname);
            if (list != null)
            {
                string result = this.GetColValue(list, colname);
                if (result != null) return result;
                else return this.GetColValue(list, "Default");
            }
            else return null;
        }

        public string GetColValue(XmlNodeList nodelist, string colname, string defaultValue)
        {
            foreach (XmlNode xmlnode in nodelist)
            {
                if (xmlnode.Name.ToLower().Equals(colname.ToLower()))
                {
                    return xmlnode.InnerText;
                }
            }

            return defaultValue;
        }

        public string GetValue(string rowname, string colname, string defaultValue)
        {
            if (this.GetRow(rowname) != null)
                return this.GetColValue(this.GetRow(rowname), colname, defaultValue);
            else
                return defaultValue;
        }

        public string[] GetColValues(XmlNodeList nodelist, string[] colnames)
        {
            string[] value = new string[colnames.Length];
            for (int i = 0; i < colnames.Length; i++)
            {
                value[i] = this.GetColValue(nodelist, colnames[i]);
            }

            return value;
        }
    }
}
