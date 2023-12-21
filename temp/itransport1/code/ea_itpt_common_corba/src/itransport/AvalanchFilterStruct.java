package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::AvalanchFilterStruct
 * <li> <b>Repository Id</b> IDL:itransport/AvalanchFilterStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct AvalanchFilterStruct {
  ...
};
 * </pre>
 */
public final class AvalanchFilterStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short ventilation;
  
  public short doorAndStaircase;
  
  public short aircon;
  
  public short lighting;
  
  public short drainage;
  
  public short power;
  
  public short communication;
  
  public short fire;

  public AvalanchFilterStruct () {
  }

  public AvalanchFilterStruct (final short ventilation, 
                               final short doorAndStaircase, 
                               final short aircon, 
                               final short lighting, 
                               final short drainage, 
                               final short power, 
                               final short communication, 
                               final short fire) {
    this.ventilation = ventilation;
    this.doorAndStaircase = doorAndStaircase;
    this.aircon = aircon;
    this.lighting = lighting;
    this.drainage = drainage;
    this.power = power;
    this.communication = communication;
    this.fire = fire;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.AvalanchFilterStruct {");
    _ret.append("\n");
    _ret.append("short ventilation=");
    _ret.append(ventilation);
    _ret.append(",\n");
    _ret.append("short doorAndStaircase=");
    _ret.append(doorAndStaircase);
    _ret.append(",\n");
    _ret.append("short aircon=");
    _ret.append(aircon);
    _ret.append(",\n");
    _ret.append("short lighting=");
    _ret.append(lighting);
    _ret.append(",\n");
    _ret.append("short drainage=");
    _ret.append(drainage);
    _ret.append(",\n");
    _ret.append("short power=");
    _ret.append(power);
    _ret.append(",\n");
    _ret.append("short communication=");
    _ret.append(communication);
    _ret.append(",\n");
    _ret.append("short fire=");
    _ret.append(fire);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.AvalanchFilterStruct) {
      final itransport.AvalanchFilterStruct obj = (itransport.AvalanchFilterStruct)o;
      boolean res = true;
      do {
        res = this.ventilation == obj.ventilation;
        if (!res) break;
        res = this.doorAndStaircase == obj.doorAndStaircase;
        if (!res) break;
        res = this.aircon == obj.aircon;
        if (!res) break;
        res = this.lighting == obj.lighting;
        if (!res) break;
        res = this.drainage == obj.drainage;
        if (!res) break;
        res = this.power == obj.power;
        if (!res) break;
        res = this.communication == obj.communication;
        if (!res) break;
        res = this.fire == obj.fire;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
