package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/RP147/Code/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structPubCCTVInfo
 * <li> <b>Repository Id</b> IDL:itransport/structPubCCTVInfo:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structPubCCTVInfo {
  ...
};
 * </pre>
 */
public final class structPubCCTVInfo implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String ID;
  
  public java.lang.String RD_NAME;
  
  public float PUB_X;
  
  public float PUB_Y;
  
  public float ITPT_X;
  
  public float ITPT_Y;
  
  public float DIST;
  
  public float LAT;
  
  public float LON;
  
  public java.lang.String URL_SOURCE;
  
  public java.lang.String URL_BIG;
  
  public java.lang.String URL_SMALL;
  
  public long PUB_DATE;
  
  public long RETRIEVAL_DATE;

  public structPubCCTVInfo () {
    ID = "";
    RD_NAME = "";
    URL_SOURCE = "";
    URL_BIG = "";
    URL_SMALL = "";
  }

  public structPubCCTVInfo (final java.lang.String ID, 
                            final java.lang.String RD_NAME, 
                            final float PUB_X, 
                            final float PUB_Y, 
                            final float ITPT_X, 
                            final float ITPT_Y, 
                            final float DIST, 
                            final float LAT, 
                            final float LON, 
                            final java.lang.String URL_SOURCE, 
                            final java.lang.String URL_BIG, 
                            final java.lang.String URL_SMALL, 
                            final long PUB_DATE, 
                            final long RETRIEVAL_DATE) {
    this.ID = ID;
    this.RD_NAME = RD_NAME;
    this.PUB_X = PUB_X;
    this.PUB_Y = PUB_Y;
    this.ITPT_X = ITPT_X;
    this.ITPT_Y = ITPT_Y;
    this.DIST = DIST;
    this.LAT = LAT;
    this.LON = LON;
    this.URL_SOURCE = URL_SOURCE;
    this.URL_BIG = URL_BIG;
    this.URL_SMALL = URL_SMALL;
    this.PUB_DATE = PUB_DATE;
    this.RETRIEVAL_DATE = RETRIEVAL_DATE;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structPubCCTVInfo {");
    _ret.append("\n");
    _ret.append("java.lang.String ID=");
    _ret.append(ID != null?'\"' + ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String RD_NAME=");
    _ret.append(RD_NAME != null?'\"' + RD_NAME + '\"':null);
    _ret.append(",\n");
    _ret.append("float PUB_X=");
    _ret.append(PUB_X);
    _ret.append(",\n");
    _ret.append("float PUB_Y=");
    _ret.append(PUB_Y);
    _ret.append(",\n");
    _ret.append("float ITPT_X=");
    _ret.append(ITPT_X);
    _ret.append(",\n");
    _ret.append("float ITPT_Y=");
    _ret.append(ITPT_Y);
    _ret.append(",\n");
    _ret.append("float DIST=");
    _ret.append(DIST);
    _ret.append(",\n");
    _ret.append("float LAT=");
    _ret.append(LAT);
    _ret.append(",\n");
    _ret.append("float LON=");
    _ret.append(LON);
    _ret.append(",\n");
    _ret.append("java.lang.String URL_SOURCE=");
    _ret.append(URL_SOURCE != null?'\"' + URL_SOURCE + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String URL_BIG=");
    _ret.append(URL_BIG != null?'\"' + URL_BIG + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String URL_SMALL=");
    _ret.append(URL_SMALL != null?'\"' + URL_SMALL + '\"':null);
    _ret.append(",\n");
    _ret.append("long PUB_DATE=");
    _ret.append(PUB_DATE);
    _ret.append(",\n");
    _ret.append("long RETRIEVAL_DATE=");
    _ret.append(RETRIEVAL_DATE);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structPubCCTVInfo) {
      final itransport.structPubCCTVInfo obj = (itransport.structPubCCTVInfo)o;
      boolean res = true;
      do {
        res = this.ID == obj.ID ||
         (this.ID != null && obj.ID != null && this.ID.equals(obj.ID));
        if (!res) break;
        res = this.RD_NAME == obj.RD_NAME ||
         (this.RD_NAME != null && obj.RD_NAME != null && this.RD_NAME.equals(obj.RD_NAME));
        if (!res) break;
        res = this.PUB_X == obj.PUB_X;
        if (!res) break;
        res = this.PUB_Y == obj.PUB_Y;
        if (!res) break;
        res = this.ITPT_X == obj.ITPT_X;
        if (!res) break;
        res = this.ITPT_Y == obj.ITPT_Y;
        if (!res) break;
        res = this.DIST == obj.DIST;
        if (!res) break;
        res = this.LAT == obj.LAT;
        if (!res) break;
        res = this.LON == obj.LON;
        if (!res) break;
        res = this.URL_SOURCE == obj.URL_SOURCE ||
         (this.URL_SOURCE != null && obj.URL_SOURCE != null && this.URL_SOURCE.equals(obj.URL_SOURCE));
        if (!res) break;
        res = this.URL_BIG == obj.URL_BIG ||
         (this.URL_BIG != null && obj.URL_BIG != null && this.URL_BIG.equals(obj.URL_BIG));
        if (!res) break;
        res = this.URL_SMALL == obj.URL_SMALL ||
         (this.URL_SMALL != null && obj.URL_SMALL != null && this.URL_SMALL.equals(obj.URL_SMALL));
        if (!res) break;
        res = this.PUB_DATE == obj.PUB_DATE;
        if (!res) break;
        res = this.RETRIEVAL_DATE == obj.RETRIEVAL_DATE;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
