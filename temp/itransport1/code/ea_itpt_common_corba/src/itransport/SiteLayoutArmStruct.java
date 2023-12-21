package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutArmStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutArmStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutArmStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutArmStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short armNo;
  
  public short streetIdx;
  
  public short angle;
  
  public short offset;
  
  public short laneConfig;
  
  public short pedType;
  
  public char medianType;
  
  public char _break;
  
  public short side1;
  
  public short side2;
  
  public short entry;
  
  public short exit;
  
  public short exitArm;
  
  public short slipPed;
  
  public short pedPos;
  
  public short laneArrows;
  
  public short nextSite;

  public SiteLayoutArmStruct () {
  }

  public SiteLayoutArmStruct (final short armNo, 
                              final short streetIdx, 
                              final short angle, 
                              final short offset, 
                              final short laneConfig, 
                              final short pedType, 
                              final char medianType, 
                              final char _break, 
                              final short side1, 
                              final short side2, 
                              final short entry, 
                              final short exit, 
                              final short exitArm, 
                              final short slipPed, 
                              final short pedPos, 
                              final short laneArrows, 
                              final short nextSite) {
    this.armNo = armNo;
    this.streetIdx = streetIdx;
    this.angle = angle;
    this.offset = offset;
    this.laneConfig = laneConfig;
    this.pedType = pedType;
    this.medianType = medianType;
    this._break = _break;
    this.side1 = side1;
    this.side2 = side2;
    this.entry = entry;
    this.exit = exit;
    this.exitArm = exitArm;
    this.slipPed = slipPed;
    this.pedPos = pedPos;
    this.laneArrows = laneArrows;
    this.nextSite = nextSite;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteLayoutArmStruct {");
    _ret.append("\n");
    _ret.append("short armNo=");
    _ret.append(armNo);
    _ret.append(",\n");
    _ret.append("short streetIdx=");
    _ret.append(streetIdx);
    _ret.append(",\n");
    _ret.append("short angle=");
    _ret.append(angle);
    _ret.append(",\n");
    _ret.append("short offset=");
    _ret.append(offset);
    _ret.append(",\n");
    _ret.append("short laneConfig=");
    _ret.append(laneConfig);
    _ret.append(",\n");
    _ret.append("short pedType=");
    _ret.append(pedType);
    _ret.append(",\n");
    _ret.append("char medianType=");
    _ret.append('\'' + medianType + '\'');
    _ret.append(",\n");
    _ret.append("char _break=");
    _ret.append('\'' + _break + '\'');
    _ret.append(",\n");
    _ret.append("short side1=");
    _ret.append(side1);
    _ret.append(",\n");
    _ret.append("short side2=");
    _ret.append(side2);
    _ret.append(",\n");
    _ret.append("short entry=");
    _ret.append(entry);
    _ret.append(",\n");
    _ret.append("short exit=");
    _ret.append(exit);
    _ret.append(",\n");
    _ret.append("short exitArm=");
    _ret.append(exitArm);
    _ret.append(",\n");
    _ret.append("short slipPed=");
    _ret.append(slipPed);
    _ret.append(",\n");
    _ret.append("short pedPos=");
    _ret.append(pedPos);
    _ret.append(",\n");
    _ret.append("short laneArrows=");
    _ret.append(laneArrows);
    _ret.append(",\n");
    _ret.append("short nextSite=");
    _ret.append(nextSite);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SiteLayoutArmStruct) {
      final itransport.SiteLayoutArmStruct obj = (itransport.SiteLayoutArmStruct)o;
      boolean res = true;
      do {
        res = this.armNo == obj.armNo;
        if (!res) break;
        res = this.streetIdx == obj.streetIdx;
        if (!res) break;
        res = this.angle == obj.angle;
        if (!res) break;
        res = this.offset == obj.offset;
        if (!res) break;
        res = this.laneConfig == obj.laneConfig;
        if (!res) break;
        res = this.pedType == obj.pedType;
        if (!res) break;
        res = this.medianType == obj.medianType;
        if (!res) break;
        res = this._break == obj._break;
        if (!res) break;
        res = this.side1 == obj.side1;
        if (!res) break;
        res = this.side2 == obj.side2;
        if (!res) break;
        res = this.entry == obj.entry;
        if (!res) break;
        res = this.exit == obj.exit;
        if (!res) break;
        res = this.exitArm == obj.exitArm;
        if (!res) break;
        res = this.slipPed == obj.slipPed;
        if (!res) break;
        res = this.pedPos == obj.pedPos;
        if (!res) break;
        res = this.laneArrows == obj.laneArrows;
        if (!res) break;
        res = this.nextSite == obj.nextSite;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
