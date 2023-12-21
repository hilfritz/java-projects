// <copyright file="DES.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA
{
    using System;
    using System.Collections.Generic;
    using System.IO;
    using System.Security.Cryptography;
    using System.Text;
    using Share;

    /// <summary>
    /// DES Encryption
    /// </summary>
    public class DES
    {
        /// <summary>
        /// Encrypt the string using DES
        /// </summary>
        /// <param name="originalString">original string</param>
        /// <returns>encryted string</returns>
        public static string Encrypt(string originalString)
        {
            try
            {
                byte[] bytes = ASCIIEncoding.ASCII.GetBytes("Zerocool");
                byte[] ivbytes = ASCIIEncoding.ASCII.GetBytes("whatthat");

                if (String.IsNullOrEmpty(originalString))
                {
                    throw new ArgumentNullException("The string which needs to be encrypted can not be null.");
                }

                DESCryptoServiceProvider cryptoProvider = new DESCryptoServiceProvider();
                MemoryStream memoryStream = new MemoryStream();
                CryptoStream cryptoStream = new CryptoStream(memoryStream, cryptoProvider.CreateEncryptor(bytes, ivbytes), CryptoStreamMode.Write);
                StreamWriter writer = new StreamWriter(cryptoStream);
                writer.Write(originalString);
                writer.Flush();
                cryptoStream.FlushFinalBlock();
                writer.Flush();
                return Convert.ToBase64String(memoryStream.GetBuffer(), 0, (int)memoryStream.Length);
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:DES:Encrypt:" + ex.Message);
                return string.Empty;
            }
        }

        /// <summary>
        /// Decrypt the string using DES
        /// </summary>
        /// <param name="encryptedString">encrypted string</param>
        /// <returns>plain string</returns>
        public static string Decrypt(string encryptedString)
        {
            try
            {
                byte[] bytes = ASCIIEncoding.ASCII.GetBytes("Zerocool");
                byte[] ivbytes = ASCIIEncoding.ASCII.GetBytes("whatthat");

                if (String.IsNullOrEmpty(encryptedString))
                {
                    throw new ArgumentNullException("The string which needs to be decrypted can not be null.");
                }

                DESCryptoServiceProvider cryptoProvider = new DESCryptoServiceProvider();
                MemoryStream memoryStream = new MemoryStream(Convert.FromBase64String(encryptedString));
                CryptoStream cryptoStream = new CryptoStream(memoryStream, cryptoProvider.CreateDecryptor(bytes, ivbytes), CryptoStreamMode.Read);
                StreamReader reader = new StreamReader(cryptoStream);
                return reader.ReadToEnd();
            }
            catch (Exception ex)
            {
                Shared.PDALogger(Shared.LOGLEVEL.ERROR, "PDA:DES:Decrypt:" + ex.Message);
                return string.Empty;
            }
        }
    }
}
