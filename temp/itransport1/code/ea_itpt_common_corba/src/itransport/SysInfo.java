package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "sysaw_tim.idl"
 * <li> <b>IDL Name</b>      ::itransport::SysInfo
 * <li> <b>Repository Id</b> IDL:itransport/SysInfo:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SysInfo {
  ...
};
 * </pre>
 */
public final class SysInfo implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String serverName;
  
  public java.lang.String serverIP;
  
  public float cpuUsage;
  
  public long physicalMemoryTotal;
  
  public long physicalMemoryInUse;
  
  public long virtualMemoryTotal;
  
  public long virtualMemoryInUse;
  
  public long localDiskSpaceTotal;
  
  public long localDiskSpaceInUse;
  
  public long sanDiskSpaceTotal;
  
  public long sanDiskSpaceInUse;
  
  public boolean applicationStatus;

  public SysInfo () {
    serverName = "";
    serverIP = "";
  }

  public SysInfo (final java.lang.String serverName, 
                  final java.lang.String serverIP, 
                  final float cpuUsage, 
                  final long physicalMemoryTotal, 
                  final long physicalMemoryInUse, 
                  final long virtualMemoryTotal, 
                  final long virtualMemoryInUse, 
                  final long localDiskSpaceTotal, 
                  final long localDiskSpaceInUse, 
                  final long sanDiskSpaceTotal, 
                  final long sanDiskSpaceInUse, 
                  final boolean applicationStatus) {
    this.serverName = serverName;
    this.serverIP = serverIP;
    this.cpuUsage = cpuUsage;
    this.physicalMemoryTotal = physicalMemoryTotal;
    this.physicalMemoryInUse = physicalMemoryInUse;
    this.virtualMemoryTotal = virtualMemoryTotal;
    this.virtualMemoryInUse = virtualMemoryInUse;
    this.localDiskSpaceTotal = localDiskSpaceTotal;
    this.localDiskSpaceInUse = localDiskSpaceInUse;
    this.sanDiskSpaceTotal = sanDiskSpaceTotal;
    this.sanDiskSpaceInUse = sanDiskSpaceInUse;
    this.applicationStatus = applicationStatus;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SysInfo {");
    _ret.append("\n");
    _ret.append("java.lang.String serverName=");
    _ret.append(serverName != null?'\"' + serverName + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String serverIP=");
    _ret.append(serverIP != null?'\"' + serverIP + '\"':null);
    _ret.append(",\n");
    _ret.append("float cpuUsage=");
    _ret.append(cpuUsage);
    _ret.append(",\n");
    _ret.append("long physicalMemoryTotal=");
    _ret.append(physicalMemoryTotal);
    _ret.append(",\n");
    _ret.append("long physicalMemoryInUse=");
    _ret.append(physicalMemoryInUse);
    _ret.append(",\n");
    _ret.append("long virtualMemoryTotal=");
    _ret.append(virtualMemoryTotal);
    _ret.append(",\n");
    _ret.append("long virtualMemoryInUse=");
    _ret.append(virtualMemoryInUse);
    _ret.append(",\n");
    _ret.append("long localDiskSpaceTotal=");
    _ret.append(localDiskSpaceTotal);
    _ret.append(",\n");
    _ret.append("long localDiskSpaceInUse=");
    _ret.append(localDiskSpaceInUse);
    _ret.append(",\n");
    _ret.append("long sanDiskSpaceTotal=");
    _ret.append(sanDiskSpaceTotal);
    _ret.append(",\n");
    _ret.append("long sanDiskSpaceInUse=");
    _ret.append(sanDiskSpaceInUse);
    _ret.append(",\n");
    _ret.append("boolean applicationStatus=");
    _ret.append(applicationStatus);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SysInfo) {
      final itransport.SysInfo obj = (itransport.SysInfo)o;
      boolean res = true;
      do {
        res = this.serverName == obj.serverName ||
         (this.serverName != null && obj.serverName != null && this.serverName.equals(obj.serverName));
        if (!res) break;
        res = this.serverIP == obj.serverIP ||
         (this.serverIP != null && obj.serverIP != null && this.serverIP.equals(obj.serverIP));
        if (!res) break;
        res = this.cpuUsage == obj.cpuUsage;
        if (!res) break;
        res = this.physicalMemoryTotal == obj.physicalMemoryTotal;
        if (!res) break;
        res = this.physicalMemoryInUse == obj.physicalMemoryInUse;
        if (!res) break;
        res = this.virtualMemoryTotal == obj.virtualMemoryTotal;
        if (!res) break;
        res = this.virtualMemoryInUse == obj.virtualMemoryInUse;
        if (!res) break;
        res = this.localDiskSpaceTotal == obj.localDiskSpaceTotal;
        if (!res) break;
        res = this.localDiskSpaceInUse == obj.localDiskSpaceInUse;
        if (!res) break;
        res = this.sanDiskSpaceTotal == obj.sanDiskSpaceTotal;
        if (!res) break;
        res = this.sanDiskSpaceInUse == obj.sanDiskSpaceInUse;
        if (!res) break;
        res = this.applicationStatus == obj.applicationStatus;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
