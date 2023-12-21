package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::FusedLinkSpeed
 * <li> <b>Repository Id</b> IDL:itransport/ea/FusedLinkSpeed:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FusedLinkSpeed {
  ...
};
 * </pre>
 */
public final class FusedLinkSpeed implements org.omg.CORBA.portable.IDLEntity {
  
  public int linkID;
  
  public float fusedSpeed;
  
  public long timeStamp;

  public FusedLinkSpeed () {
  }

  public FusedLinkSpeed (final int linkID, 
                         final float fusedSpeed, 
                         final long timeStamp) {
    this.linkID = linkID;
    this.fusedSpeed = fusedSpeed;
    this.timeStamp = timeStamp;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ea.FusedLinkSpeed {");
    _ret.append("\n");
    _ret.append("int linkID=");
    _ret.append(linkID);
    _ret.append(",\n");
    _ret.append("float fusedSpeed=");
    _ret.append(fusedSpeed);
    _ret.append(",\n");
    _ret.append("long timeStamp=");
    _ret.append(timeStamp);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.ea.FusedLinkSpeed) {
      final itransport.ea.FusedLinkSpeed obj = (itransport.ea.FusedLinkSpeed)o;
      boolean res = true;
      do {
        res = this.linkID == obj.linkID;
        if (!res) break;
        res = this.fusedSpeed == obj.fusedSpeed;
        if (!res) break;
        res = this.timeStamp == obj.timeStamp;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
