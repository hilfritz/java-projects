package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FusedLinkSpeedData
 * <li> <b>Repository Id</b> IDL:itransport/FusedLinkSpeedData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FusedLinkSpeedData {
  ...
};
 * </pre>
 */
public final class FusedLinkSpeedData implements org.omg.CORBA.portable.IDLEntity {
  
  public int linkID;
  
  public float fusedSpeed;
  
  public long timeStamp;

  public FusedLinkSpeedData () {
  }

  public FusedLinkSpeedData (final int linkID, 
                             final float fusedSpeed, 
                             final long timeStamp) {
    this.linkID = linkID;
    this.fusedSpeed = fusedSpeed;
    this.timeStamp = timeStamp;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.FusedLinkSpeedData {");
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

    if (o instanceof itransport.FusedLinkSpeedData) {
      final itransport.FusedLinkSpeedData obj = (itransport.FusedLinkSpeedData)o;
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
