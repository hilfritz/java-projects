package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SMLaneDataStruct
 * <li> <b>Repository Id</b> IDL:itransport/SMLaneDataStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMLaneDataStruct {
  ...
};
 * </pre>
 */
public final class SMLaneDataStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public byte ds;
  
  public short volume;

  public SMLaneDataStruct () {
  }

  public SMLaneDataStruct (final byte ds, 
                           final short volume) {
    this.ds = ds;
    this.volume = volume;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SMLaneDataStruct {");
    _ret.append("\n");
    _ret.append("byte ds=");
    _ret.append(ds);
    _ret.append(",\n");
    _ret.append("short volume=");
    _ret.append(volume);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SMLaneDataStruct) {
      final itransport.SMLaneDataStruct obj = (itransport.SMLaneDataStruct)o;
      boolean res = true;
      do {
        res = this.ds == obj.ds;
        if (!res) break;
          res = this.volume == obj.volume;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
