package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutCoordinatesStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutCoordinatesStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutCoordinatesStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutCoordinatesStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short scale;
  
  public short centreX;
  
  public short centreY;
  
  public short sg1X;
  
  public short sg1Y;
  
  public short sg2X;
  
  public short sg2Y;
  
  public int coordX;
  
  public int coordY;

  public SiteLayoutCoordinatesStruct () {
  }

  public SiteLayoutCoordinatesStruct (final short scale, 
                                      final short centreX, 
                                      final short centreY, 
                                      final short sg1X, 
                                      final short sg1Y, 
                                      final short sg2X, 
                                      final short sg2Y, 
                                      final int coordX, 
                                      final int coordY) {
    this.scale = scale;
    this.centreX = centreX;
    this.centreY = centreY;
    this.sg1X = sg1X;
    this.sg1Y = sg1Y;
    this.sg2X = sg2X;
    this.sg2Y = sg2Y;
    this.coordX = coordX;
    this.coordY = coordY;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteLayoutCoordinatesStruct {");
    _ret.append("\n");
    _ret.append("short scale=");
    _ret.append(scale);
    _ret.append(",\n");
    _ret.append("short centreX=");
    _ret.append(centreX);
    _ret.append(",\n");
    _ret.append("short centreY=");
    _ret.append(centreY);
    _ret.append(",\n");
    _ret.append("short sg1X=");
    _ret.append(sg1X);
    _ret.append(",\n");
    _ret.append("short sg1Y=");
    _ret.append(sg1Y);
    _ret.append(",\n");
    _ret.append("short sg2X=");
    _ret.append(sg2X);
    _ret.append(",\n");
    _ret.append("short sg2Y=");
    _ret.append(sg2Y);
    _ret.append(",\n");
    _ret.append("int coordX=");
    _ret.append(coordX);
    _ret.append(",\n");
    _ret.append("int coordY=");
    _ret.append(coordY);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SiteLayoutCoordinatesStruct) {
      final itransport.SiteLayoutCoordinatesStruct obj = (itransport.SiteLayoutCoordinatesStruct)o;
      boolean res = true;
      do {
        res = this.scale == obj.scale;
        if (!res) break;
        res = this.centreX == obj.centreX;
        if (!res) break;
        res = this.centreY == obj.centreY;
        if (!res) break;
        res = this.sg1X == obj.sg1X;
        if (!res) break;
        res = this.sg1Y == obj.sg1Y;
        if (!res) break;
        res = this.sg2X == obj.sg2X;
        if (!res) break;
        res = this.sg2Y == obj.sg2Y;
        if (!res) break;
        res = this.coordX == obj.coordX;
        if (!res) break;
        res = this.coordY == obj.coordY;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
