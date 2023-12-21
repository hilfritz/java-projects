package itransport.oim.intf.umh;

/**
 * <p>Title: UMH Interface - UCustomMemoryBuffer</p>
 * <p>Description: Customised memory buffers</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 3.2
 */

class UMemoryBufferInDupAlarmList extends UMemoryBuffer {
//    private static String _clName = "";
//    private static String _pkgName = "";

    public UMemoryBufferInDupAlarmList() {
        _clName = this.getClass().getName();
        _pkgName = this.getClass().getPackage().getName();
    }

    public itransport.oim.intf.umh.corba.DupAlarmWOList get() {
        return (itransport.oim.intf.umh.corba.DupAlarmWOList) super.getItem();
    }

    public itransport.oim.intf.umh.corba.DupAlarmWOList peek() {
        return (itransport.oim.intf.umh.corba.DupAlarmWOList) super.peekItem();
    }
}

class UMemoryBufferInWO extends UMemoryBuffer {
//    private static String _clName = "";
//    private static String _pkgName = "";

    public UMemoryBufferInWO() {
        _clName = this.getClass().getName();
        _pkgName = this.getClass().getPackage().getName();
    }

    public itransport.oim.intf.umh.corba.WO get() {
        return (itransport.oim.intf.umh.corba.WO) super.getItem();
    }

    public itransport.oim.intf.umh.corba.WO peek() {
        return (itransport.oim.intf.umh.corba.WO) super.peekItem();
    }
}

class UMemoryBufferInFTPRetry extends UMemoryBuffer {
//    private static String _clName = "";
//    private static String _pkgName = "";

    public UMemoryBufferInFTPRetry() {
        _clName = this.getClass().getName();
        _pkgName = this.getClass().getPackage().getName();
    }

    public itransport.oim.intf.umh.corba.FTPRetry get() {
        return (itransport.oim.intf.umh.corba.FTPRetry) super.getItem();
    }

    public itransport.oim.intf.umh.corba.FTPRetry peek() {
        return (itransport.oim.intf.umh.corba.FTPRetry) super.peekItem();
    }
}

class UMemoryBufferInSMS extends UMemoryBuffer {
//    private static String _clName = "";
//    private static String _pkgName = "";

    public UMemoryBufferInSMS() {
        _clName = this.getClass().getName();
        _pkgName = this.getClass().getPackage().getName();
    }

    public itransport.oim.intf.umh.corba.SMSSend get() {
        return (itransport.oim.intf.umh.corba.SMSSend) super.getItem();
    }

    public itransport.oim.intf.umh.corba.SMSSend peek() {
        return (itransport.oim.intf.umh.corba.SMSSend) super.peekItem();
    }
}

class UMemoryBufferOutGLAlarmOpen extends UMemoryBuffer {
//    private static String _clName = "";
//    private static String _pkgName = "";

    public UMemoryBufferOutGLAlarmOpen() {
        _clName = this.getClass().getName();
        _pkgName = this.getClass().getPackage().getName();
    }

    public itransport.oim.intf.umh.corba.GenericAlarmOpen get() {
        return (itransport.oim.intf.umh.corba.GenericAlarmOpen) super.getItem();
    }

    public itransport.oim.intf.umh.corba.GenericAlarmOpen peek() {
        return (itransport.oim.intf.umh.corba.GenericAlarmOpen) super.peekItem();
    }
}

class UMemoryBufferOutGLAlarmClose extends UMemoryBuffer {
//    private static String _clName = "";
//    private static String _pkgName = "";

    public UMemoryBufferOutGLAlarmClose() {
        _clName = this.getClass().getName();
        _pkgName = this.getClass().getPackage().getName();
    }

    public itransport.oim.intf.umh.corba.GenericAlarmClose get() {
        return (itransport.oim.intf.umh.corba.GenericAlarmClose) super.getItem();
    }

    public itransport.oim.intf.umh.corba.GenericAlarmClose peek() {
        return (itransport.oim.intf.umh.corba.GenericAlarmClose) super.peekItem();
    }
}

class UMemoryBufferOutEMAlarmOpen extends UMemoryBuffer {
//    private static String _clName = "";
//    private static String _pkgName = "";

    public UMemoryBufferOutEMAlarmOpen() {
        _clName = this.getClass().getName();
        _pkgName = this.getClass().getPackage().getName();
    }

    public itransport.oim.intf.umh.corba.GenericAlarmOpen get() {
        return (itransport.oim.intf.umh.corba.GenericAlarmOpen) super.getItem();
    }

    public itransport.oim.intf.umh.corba.GenericAlarmOpen peek() {
        return (itransport.oim.intf.umh.corba.GenericAlarmOpen) super.peekItem();
    }
}

class UMemoryBufferOutFTPDone extends UMemoryBuffer {
//    private static String _clName = "";
//    private static String _pkgName = "";

    public UMemoryBufferOutFTPDone() {
        _clName = this.getClass().getName();
        _pkgName = this.getClass().getPackage().getName();
    }

    public itransport.oim.intf.umh.corba.FTPDone get() {
        return (itransport.oim.intf.umh.corba.FTPDone) super.getItem();
    }

    public itransport.oim.intf.umh.corba.FTPDone peek() {
        return (itransport.oim.intf.umh.corba.FTPDone) super.peekItem();
    }
}

class UMemoryBufferOutSMS extends UMemoryBuffer {
//    private static String _clName = "";
//    private static String _pkgName = "";

    public UMemoryBufferOutSMS() {
        _clName = this.getClass().getName();
        _pkgName = this.getClass().getPackage().getName();
    }

    public itransport.oim.intf.umh.corba.SMSRecv get() {
        return (itransport.oim.intf.umh.corba.SMSRecv) super.getItem();
    }

    public itransport.oim.intf.umh.corba.SMSRecv peek() {
        return (itransport.oim.intf.umh.corba.SMSRecv) super.peekItem();
    }
}

class UMemoryBufferOutEqpStatus extends UMemoryBuffer {
//    private static String _clName = "";
//    private static String _pkgName = "";

    public UMemoryBufferOutEqpStatus() {
        _clName = this.getClass().getName();
        _pkgName = this.getClass().getPackage().getName();
    }

    public itransport.oim.intf.umh.corba.EqptStatus get() {
        return (itransport.oim.intf.umh.corba.EqptStatus) super.getItem();
    }

    public itransport.oim.intf.umh.corba.EqptStatus peek() {
        return (itransport.oim.intf.umh.corba.EqptStatus) super.peekItem();
    }
}