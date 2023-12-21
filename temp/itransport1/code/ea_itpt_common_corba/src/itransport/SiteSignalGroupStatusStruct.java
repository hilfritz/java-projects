package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteSignalGroupStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteSignalGroupStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteSignalGroupStatusStruct {
  ...
};
 * </pre>
 */
public final class SiteSignalGroupStatusStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short siteId;
  
  public int signalGroupData;
  
  public byte phaseDemands;

  public SiteSignalGroupStatusStruct () {
  }

  public SiteSignalGroupStatusStruct (final short siteId, 
                                      final int signalGroupData, 
                                      final byte phaseDemands) {
    this.siteId = siteId;
    this.signalGroupData = signalGroupData;
    this.phaseDemands = phaseDemands;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteSignalGroupStatusStruct {");
    _ret.append("\n");
    _ret.append("short siteId=");
    _ret.append(siteId);
    _ret.append(",\n");
    _ret.append("int signalGroupData=");
    _ret.append(signalGroupData);
    _ret.append(",\n");
    _ret.append("byte phaseDemands=");
    _ret.append(phaseDemands);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SiteSignalGroupStatusStruct) {
      final itransport.SiteSignalGroupStatusStruct obj = (itransport.SiteSignalGroupStatusStruct)o;
      boolean res = true;
      do {
        res = this.siteId == obj.siteId;
        if (!res) break;
        res = this.signalGroupData == obj.signalGroupData;
        if (!res) break;
        res = this.phaseDemands == obj.phaseDemands;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
