package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::DimLvl
 * <li> <b>Repository Id</b> IDL:itransport/DimLvl:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DimLvl {
  ...
};
 * </pre>
 */
public final class DimLvl implements org.omg.CORBA.portable.IDLEntity {
  
  public short dimLevel;
  
  public byte dimMode;

  public DimLvl () {
  }

  public DimLvl (final short dimLevel, 
                 final byte dimMode) {
    this.dimLevel = dimLevel;
    this.dimMode = dimMode;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.DimLvl {");
    _ret.append("\n");
    _ret.append("short dimLevel=");
    _ret.append(dimLevel);
    _ret.append(",\n");
    _ret.append("byte dimMode=");
    _ret.append(dimMode);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.DimLvl) {
      final itransport.DimLvl obj = (itransport.DimLvl)o;
      boolean res = true;
      do {
        res = this.dimLevel == obj.dimLevel;
        if (!res) break;
        res = this.dimMode == obj.dimMode;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
