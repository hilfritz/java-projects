package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LinkPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/LinkPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LinkPlanStruct {
  ...
};
 * </pre>
 */
public final class LinkPlanStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short PlanNo;
  
  public short lcl;
  
  public short hcl;
  
  public short siteId;
  
  public char phaseId;

  public LinkPlanStruct () {
  }

  public LinkPlanStruct (final short PlanNo, 
                         final short lcl, 
                         final short hcl, 
                         final short siteId, 
                         final char phaseId) {
    this.PlanNo = PlanNo;
    this.lcl = lcl;
    this.hcl = hcl;
    this.siteId = siteId;
    this.phaseId = phaseId;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.LinkPlanStruct {");
    _ret.append("\n");
    _ret.append("short PlanNo=");
    _ret.append(PlanNo);
    _ret.append(",\n");
    _ret.append("short lcl=");
    _ret.append(lcl);
    _ret.append(",\n");
    _ret.append("short hcl=");
    _ret.append(hcl);
    _ret.append(",\n");
    _ret.append("short siteId=");
    _ret.append(siteId);
    _ret.append(",\n");
    _ret.append("char phaseId=");
    _ret.append('\'' + phaseId + '\'');
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.LinkPlanStruct) {
      final itransport.LinkPlanStruct obj = (itransport.LinkPlanStruct)o;
      boolean res = true;
      do {
        res = this.PlanNo == obj.PlanNo;
        if (!res) break;
        res = this.lcl == obj.lcl;
        if (!res) break;
        res = this.hcl == obj.hcl;
        if (!res) break;
        res = this.siteId == obj.siteId;
        if (!res) break;
        res = this.phaseId == obj.phaseId;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
