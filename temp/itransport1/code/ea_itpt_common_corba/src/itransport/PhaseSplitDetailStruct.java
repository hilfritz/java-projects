package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PhaseSplitDetailStruct
 * <li> <b>Repository Id</b> IDL:itransport/PhaseSplitDetailStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PhaseSplitDetailStruct {
  ...
};
 * </pre>
 */
public final class PhaseSplitDetailStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public char phaseId;
  
  public short splitVal;
  
  public byte features;
  
  public char nextPhase;

  public PhaseSplitDetailStruct () {
  }

  public PhaseSplitDetailStruct (final char phaseId, 
                                 final short splitVal, 
                                 final byte features, 
                                 final char nextPhase) {
    this.phaseId = phaseId;
    this.splitVal = splitVal;
    this.features = features;
    this.nextPhase = nextPhase;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.PhaseSplitDetailStruct {");
    _ret.append("\n");
    _ret.append("char phaseId=");
    _ret.append('\'' + phaseId + '\'');
    _ret.append(",\n");
    _ret.append("short splitVal=");
    _ret.append(splitVal);
    _ret.append(",\n");
    _ret.append("byte features=");
    _ret.append(features);
    _ret.append(",\n");
    _ret.append("char nextPhase=");
    _ret.append('\'' + nextPhase + '\'');
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.PhaseSplitDetailStruct) {
      final itransport.PhaseSplitDetailStruct obj = (itransport.PhaseSplitDetailStruct)o;
      boolean res = true;
      do {
        res = this.phaseId == obj.phaseId;
        if (!res) break;
        res = this.splitVal == obj.splitVal;
        if (!res) break;
        res = this.features == obj.features;
        if (!res) break;
        res = this.nextPhase == obj.nextPhase;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
