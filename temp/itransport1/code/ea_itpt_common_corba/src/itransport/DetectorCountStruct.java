package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::DetectorCountStruct
 * <li> <b>Repository Id</b> IDL:itransport/DetectorCountStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DetectorCountStruct {
  ...
};
 * </pre>
 */
public final class DetectorCountStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public byte detId;
  
  public short detCount;

  public DetectorCountStruct () {
  }

  public DetectorCountStruct (final byte detId, 
                              final short detCount) {
    this.detId = detId;
    this.detCount = detCount;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.DetectorCountStruct {");
    _ret.append("\n");
    _ret.append("byte detId=");
    _ret.append(detId);
    _ret.append(",\n");
    _ret.append("short detCount=");
    _ret.append(detCount);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.DetectorCountStruct) {
      final itransport.DetectorCountStruct obj = (itransport.DetectorCountStruct)o;
      boolean res = true;
      do {
        res = this.detId == obj.detId;
        if (!res) break;
        res = this.detCount == obj.detCount;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
