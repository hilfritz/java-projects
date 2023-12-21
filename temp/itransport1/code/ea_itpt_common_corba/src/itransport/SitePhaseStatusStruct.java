package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SitePhaseStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SitePhaseStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SitePhaseStatusStruct {
  ...
};
 * </pre>
 */
public final class SitePhaseStatusStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short siteId;
  
  public short phaseData;
  
  public short phaseTimes;
  
  public short phaseSts;

  public SitePhaseStatusStruct () {
  }

  public SitePhaseStatusStruct (final short siteId, 
                                final short phaseData, 
                                final short phaseTimes, 
                                final short phaseSts) {
    this.siteId = siteId;
    this.phaseData = phaseData;
    this.phaseTimes = phaseTimes;
    this.phaseSts = phaseSts;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SitePhaseStatusStruct {");
    _ret.append("\n");
    _ret.append("short siteId=");
    _ret.append(siteId);
    _ret.append(",\n");
    _ret.append("short phaseData=");
    _ret.append(phaseData);
    _ret.append(",\n");
    _ret.append("short phaseTimes=");
    _ret.append(phaseTimes);
    _ret.append(",\n");
    _ret.append("short phaseSts=");
    _ret.append(phaseSts);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SitePhaseStatusStruct) {
      final itransport.SitePhaseStatusStruct obj = (itransport.SitePhaseStatusStruct)o;
      boolean res = true;
      do {
          res = this.siteId == obj.siteId;
        if (!res) break;
          res = this.phaseData == obj.phaseData;
        if (!res) break;
          res = this.phaseTimes == obj.phaseTimes;
        if (!res) break;
          res = this.phaseSts == obj.phaseSts;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
