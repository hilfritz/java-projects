package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::PGSInfoData
 * <li> <b>Repository Id</b> IDL:itransport/ea/PGSInfoData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PGSInfoData {
  ...
};
 * </pre>
 */
public final class PGSInfoData implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String cmsID;
  
  public int linkId;
  
  public java.lang.String area;
  
  public java.lang.String locationDesc;
  
  public int capacity;
  
  public int avaiLots;
  
  public long detTime;

  public PGSInfoData () {
    cmsID = "";
    area = "";
    locationDesc = "";
  }

  public PGSInfoData (final java.lang.String cmsID, 
                      final int linkId, 
                      final java.lang.String area, 
                      final java.lang.String locationDesc, 
                      final int capacity, 
                      final int avaiLots, 
                      final long detTime) {
    this.cmsID = cmsID;
    this.linkId = linkId;
    this.area = area;
    this.locationDesc = locationDesc;
    this.capacity = capacity;
    this.avaiLots = avaiLots;
    this.detTime = detTime;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ea.PGSInfoData {");
    _ret.append("\n");
    _ret.append("java.lang.String cmsID=");
    _ret.append(cmsID != null?'\"' + cmsID + '\"':null);
    _ret.append(",\n");
    _ret.append("int linkId=");
    _ret.append(linkId);
    _ret.append(",\n");
    _ret.append("java.lang.String area=");
    _ret.append(area != null?'\"' + area + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String locationDesc=");
    _ret.append(locationDesc != null?'\"' + locationDesc + '\"':null);
    _ret.append(",\n");
    _ret.append("int capacity=");
    _ret.append(capacity);
    _ret.append(",\n");
    _ret.append("int avaiLots=");
    _ret.append(avaiLots);
    _ret.append(",\n");
    _ret.append("long detTime=");
    _ret.append(detTime);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.ea.PGSInfoData) {
      final itransport.ea.PGSInfoData obj = (itransport.ea.PGSInfoData)o;
      boolean res = true;
      do {
        res = this.cmsID == obj.cmsID ||
         (this.cmsID != null && obj.cmsID != null && this.cmsID.equals(obj.cmsID));
        if (!res) break;
        res = this.linkId == obj.linkId;
        if (!res) break;
        res = this.area == obj.area ||
         (this.area != null && obj.area != null && this.area.equals(obj.area));
        if (!res) break;
        res = this.locationDesc == obj.locationDesc ||
         (this.locationDesc != null && obj.locationDesc != null && this.locationDesc.equals(obj.locationDesc));
        if (!res) break;
        res = this.capacity == obj.capacity;
        if (!res) break;
        res = this.avaiLots == obj.avaiLots;
        if (!res) break;
        res = this.detTime == obj.detTime;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
