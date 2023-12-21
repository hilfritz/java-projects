package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteFullStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteFullStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteFullStatusStruct {
  ...
};
 * </pre>
 */
public final class SiteFullStatusStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short siteId;
  
  public short siteSts;
  
  public int almFlags;
  
  public int detAlmFlags;
  
  public short phaseData;
  
  public short phaseTimes;
  
  public short phaseSts;
  
  public byte planNos;
  
  public byte specialFacilities;
  
  public byte locks;
  
  public short xsfFlags;
  
  public short mssFlags;
  
  public short rsfFlags;
  
  public byte zFlags;
  
  public int signalGroupData;
  
  public byte phaseDemands;

  public SiteFullStatusStruct () {
  }

  public SiteFullStatusStruct (final short siteId, 
                               final short siteSts, 
                               final int almFlags, 
                               final int detAlmFlags, 
                               final short phaseData, 
                               final short phaseTimes, 
                               final short phaseSts, 
                               final byte planNos, 
                               final byte specialFacilities, 
                               final byte locks, 
                               final short xsfFlags, 
                               final short mssFlags, 
                               final short rsfFlags, 
                               final byte zFlags, 
                               final int signalGroupData, 
                               final byte phaseDemands) {
    this.siteId = siteId;
    this.siteSts = siteSts;
    this.almFlags = almFlags;
    this.detAlmFlags = detAlmFlags;
    this.phaseData = phaseData;
    this.phaseTimes = phaseTimes;
    this.phaseSts = phaseSts;
    this.planNos = planNos;
    this.specialFacilities = specialFacilities;
    this.locks = locks;
    this.xsfFlags = xsfFlags;
    this.mssFlags = mssFlags;
    this.rsfFlags = rsfFlags;
    this.zFlags = zFlags;
    this.signalGroupData = signalGroupData;
    this.phaseDemands = phaseDemands;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteFullStatusStruct {");
    _ret.append("\n");
    _ret.append("short siteId=");
    _ret.append(siteId);
    _ret.append(",\n");
    _ret.append("short siteSts=");
    _ret.append(siteSts);
    _ret.append(",\n");
    _ret.append("int almFlags=");
    _ret.append(almFlags);
    _ret.append(",\n");
    _ret.append("int detAlmFlags=");
    _ret.append(detAlmFlags);
    _ret.append(",\n");
    _ret.append("short phaseData=");
    _ret.append(phaseData);
    _ret.append(",\n");
    _ret.append("short phaseTimes=");
    _ret.append(phaseTimes);
    _ret.append(",\n");
    _ret.append("short phaseSts=");
    _ret.append(phaseSts);
    _ret.append(",\n");
    _ret.append("byte planNos=");
    _ret.append(planNos);
    _ret.append(",\n");
    _ret.append("byte specialFacilities=");
    _ret.append(specialFacilities);
    _ret.append(",\n");
    _ret.append("byte locks=");
    _ret.append(locks);
    _ret.append(",\n");
    _ret.append("short xsfFlags=");
    _ret.append(xsfFlags);
    _ret.append(",\n");
    _ret.append("short mssFlags=");
    _ret.append(mssFlags);
    _ret.append(",\n");
    _ret.append("short rsfFlags=");
    _ret.append(rsfFlags);
    _ret.append(",\n");
    _ret.append("byte zFlags=");
    _ret.append(zFlags);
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

    if (o instanceof itransport.SiteFullStatusStruct) {
      final itransport.SiteFullStatusStruct obj = (itransport.SiteFullStatusStruct)o;
      boolean res = true;
      do {
        res = this.siteId == obj.siteId;
        if (!res) break;
        res = this.siteSts == obj.siteSts;
        if (!res) break;
        res = this.almFlags == obj.almFlags;
        if (!res) break;
        res = this.detAlmFlags == obj.detAlmFlags;
        if (!res) break;
        res = this.phaseData == obj.phaseData;
        if (!res) break;
        res = this.phaseTimes == obj.phaseTimes;
        if (!res) break;
        res = this.phaseSts == obj.phaseSts;
        if (!res) break;
        res = this.planNos == obj.planNos;
        if (!res) break;
        res = this.specialFacilities == obj.specialFacilities;
        if (!res) break;
        res = this.locks == obj.locks;
        if (!res) break;
        res = this.xsfFlags == obj.xsfFlags;
        if (!res) break;
        res = this.mssFlags == obj.mssFlags;
        if (!res) break;
        res = this.rsfFlags == obj.rsfFlags;
        if (!res) break;
        res = this.zFlags == obj.zFlags;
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
