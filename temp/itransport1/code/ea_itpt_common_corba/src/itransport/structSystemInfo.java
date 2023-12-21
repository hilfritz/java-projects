package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structSystemInfo
 * <li> <b>Repository Id</b> IDL:itransport/structSystemInfo:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structSystemInfo {
  ...
};
 * </pre>
 */
public final class structSystemInfo implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String hostName;
  
  public java.lang.String ipAddress;
  
  public float cpuUsage;
  
  public float totalSpace;
  
  public float spaceUsed;
  
  public java.lang.String networkStatus;
  
  public java.lang.String appStatus;

  public structSystemInfo () {
    hostName = "";
    ipAddress = "";
    networkStatus = "";
    appStatus = "";
  }

  public structSystemInfo (final java.lang.String hostName, 
                           final java.lang.String ipAddress, 
                           final float cpuUsage, 
                           final float totalSpace, 
                           final float spaceUsed, 
                           final java.lang.String networkStatus, 
                           final java.lang.String appStatus) {
    this.hostName = hostName;
    this.ipAddress = ipAddress;
    this.cpuUsage = cpuUsage;
    this.totalSpace = totalSpace;
    this.spaceUsed = spaceUsed;
    this.networkStatus = networkStatus;
    this.appStatus = appStatus;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structSystemInfo {");
    _ret.append("\n");
    _ret.append("java.lang.String hostName=");
    _ret.append(hostName != null?'\"' + hostName + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ipAddress=");
    _ret.append(ipAddress != null?'\"' + ipAddress + '\"':null);
    _ret.append(",\n");
    _ret.append("float cpuUsage=");
    _ret.append(cpuUsage);
    _ret.append(",\n");
    _ret.append("float totalSpace=");
    _ret.append(totalSpace);
    _ret.append(",\n");
    _ret.append("float spaceUsed=");
    _ret.append(spaceUsed);
    _ret.append(",\n");
    _ret.append("java.lang.String networkStatus=");
    _ret.append(networkStatus != null?'\"' + networkStatus + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String appStatus=");
    _ret.append(appStatus != null?'\"' + appStatus + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structSystemInfo) {
      final itransport.structSystemInfo obj = (itransport.structSystemInfo)o;
      boolean res = true;
      do {
        res = this.hostName == obj.hostName ||
         (this.hostName != null && obj.hostName != null && this.hostName.equals(obj.hostName));
        if (!res) break;
        res = this.ipAddress == obj.ipAddress ||
         (this.ipAddress != null && obj.ipAddress != null && this.ipAddress.equals(obj.ipAddress));
        if (!res) break;
        res = this.cpuUsage == obj.cpuUsage;
        if (!res) break;
        res = this.totalSpace == obj.totalSpace;
        if (!res) break;
        res = this.spaceUsed == obj.spaceUsed;
        if (!res) break;
        res = this.networkStatus == obj.networkStatus ||
         (this.networkStatus != null && obj.networkStatus != null && this.networkStatus.equals(obj.networkStatus));
        if (!res) break;
        res = this.appStatus == obj.appStatus ||
         (this.appStatus != null && obj.appStatus != null && this.appStatus.equals(obj.appStatus));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
