package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EATravelTimeData
 * <li> <b>Repository Id</b> IDL:itransport/ea/EATravelTimeData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EATravelTimeData {
  ...
};
 * </pre>
 */
public final class EATravelTimeData implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String origin;
  
  public int originLinkId;
  
  public java.lang.String destination;
  
  public int destLinkId;
  
  public int travelTime;

  public EATravelTimeData () {
    origin = "";
    destination = "";
  }

  public EATravelTimeData (final java.lang.String origin, 
                           final int originLinkId, 
                           final java.lang.String destination, 
                           final int destLinkId, 
                           final int travelTime) {
    this.origin = origin;
    this.originLinkId = originLinkId;
    this.destination = destination;
    this.destLinkId = destLinkId;
    this.travelTime = travelTime;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ea.EATravelTimeData {");
    _ret.append("\n");
    _ret.append("java.lang.String origin=");
    _ret.append(origin != null?'\"' + origin + '\"':null);
    _ret.append(",\n");
    _ret.append("int originLinkId=");
    _ret.append(originLinkId);
    _ret.append(",\n");
    _ret.append("java.lang.String destination=");
    _ret.append(destination != null?'\"' + destination + '\"':null);
    _ret.append(",\n");
    _ret.append("int destLinkId=");
    _ret.append(destLinkId);
    _ret.append(",\n");
    _ret.append("int travelTime=");
    _ret.append(travelTime);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.ea.EATravelTimeData) {
      final itransport.ea.EATravelTimeData obj = (itransport.ea.EATravelTimeData)o;
      boolean res = true;
      do {
        res = this.origin == obj.origin ||
         (this.origin != null && obj.origin != null && this.origin.equals(obj.origin));
        if (!res) break;
        res = this.originLinkId == obj.originLinkId;
        if (!res) break;
        res = this.destination == obj.destination ||
         (this.destination != null && obj.destination != null && this.destination.equals(obj.destination));
        if (!res) break;
        res = this.destLinkId == obj.destLinkId;
        if (!res) break;
        res = this.travelTime == obj.travelTime;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
