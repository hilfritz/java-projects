package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::CMSInfo
 * <li> <b>Repository Id</b> IDL:itransport/ea/CMSInfo:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct CMSInfo {
  ...
};
 * </pre>
 */
public final class CMSInfo implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String cmsID;
  
  public int capacity;
  
  public int avaiLots;
  
  public long detTime;

  public CMSInfo () {
    cmsID = "";
  }

  public CMSInfo (final java.lang.String cmsID, 
                  final int capacity, 
                  final int avaiLots, 
                  final long detTime) {
    this.cmsID = cmsID;
    this.capacity = capacity;
    this.avaiLots = avaiLots;
    this.detTime = detTime;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ea.CMSInfo {");
    _ret.append("\n");
    _ret.append("java.lang.String cmsID=");
    _ret.append(cmsID != null?'\"' + cmsID + '\"':null);
    _ret.append(",\n");
    _ret.append("int capacity=");
    _ret.append(capacity);
    _ret.append(",\n");
    _ret.append("int avaiLots=");
    _ret.append(avaiLots);
    _ret.append(",\n");
    _ret.append("long detTime=");
    _ret.append(detTime);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.ea.CMSInfo) {
      final itransport.ea.CMSInfo obj = (itransport.ea.CMSInfo)o;
      boolean res = true;
      do {
        res = this.cmsID == obj.cmsID ||
         (this.cmsID != null && obj.cmsID != null && this.cmsID.equals(obj.cmsID));
        if (!res) break;
        res = this.capacity == obj.capacity;
        if (!res) break;
        res = this.avaiLots == obj.avaiLots;
        if (!res) break;
        res = this.detTime == obj.detTime;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
