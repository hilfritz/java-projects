// <copyright file="SocketPacket.cs" company="Steria Asia">
// Copyright (C) 2010 Steria Asia Pte. Ltd. All rights reserved
// </copyright>

namespace PDA
{
    using System;
    using System.Collections.Generic;
    using System.Net.Sockets;
    using System.Text;

    /// <summary>
    /// Form the socket and its buffer byte array
    /// </summary>
    public class SocketPacket
    {
        public Socket ClientSocket;
        public byte[] DataBuffer = new byte[1024];
    }
}
