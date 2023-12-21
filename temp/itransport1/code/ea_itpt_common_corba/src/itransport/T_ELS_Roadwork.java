package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_Roadwork
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_Roadwork:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_Roadwork {
  ...
};
 * </pre>
 */
public final class T_ELS_Roadwork implements org.omg.CORBA.portable.IDLEntity {
  
  public int ELSID;
  
  public java.lang.String Permit;
  
  public java.lang.String Contractor;
  
  public java.lang.String Supervisor;
  
  public java.lang.String Handphone;
  
  public int RoadworkType;
  
  public java.lang.String MaintComment;
  
  public java.lang.String RepairComment;
  
  public java.lang.String TypeOther;

  public T_ELS_Roadwork () {
    Permit = "";
    Contractor = "";
    Supervisor = "";
    Handphone = "";
    MaintComment = "";
    RepairComment = "";
    TypeOther = "";
  }

  public T_ELS_Roadwork (final int ELSID, 
                         final java.lang.String Permit, 
                         final java.lang.String Contractor, 
                         final java.lang.String Supervisor, 
                         final java.lang.String Handphone, 
                         final int RoadworkType, 
                         final java.lang.String MaintComment, 
                         final java.lang.String RepairComment, 
                         final java.lang.String TypeOther) {
    this.ELSID = ELSID;
    this.Permit = Permit;
    this.Contractor = Contractor;
    this.Supervisor = Supervisor;
    this.Handphone = Handphone;
    this.RoadworkType = RoadworkType;
    this.MaintComment = MaintComment;
    this.RepairComment = RepairComment;
    this.TypeOther = TypeOther;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_ELS_Roadwork {");
    _ret.append("\n");
    _ret.append("int ELSID=");
    _ret.append(ELSID);
    _ret.append(",\n");
    _ret.append("java.lang.String Permit=");
    _ret.append(Permit != null?'\"' + Permit + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Contractor=");
    _ret.append(Contractor != null?'\"' + Contractor + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Supervisor=");
    _ret.append(Supervisor != null?'\"' + Supervisor + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Handphone=");
    _ret.append(Handphone != null?'\"' + Handphone + '\"':null);
    _ret.append(",\n");
    _ret.append("int RoadworkType=");
    _ret.append(RoadworkType);
    _ret.append(",\n");
    _ret.append("java.lang.String MaintComment=");
    _ret.append(MaintComment != null?'\"' + MaintComment + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String RepairComment=");
    _ret.append(RepairComment != null?'\"' + RepairComment + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String TypeOther=");
    _ret.append(TypeOther != null?'\"' + TypeOther + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.T_ELS_Roadwork) {
      final itransport.T_ELS_Roadwork obj = (itransport.T_ELS_Roadwork)o;
      boolean res = true;
      do {
        res = this.ELSID == obj.ELSID;
        if (!res) break;
        res = this.Permit == obj.Permit ||
         (this.Permit != null && obj.Permit != null && this.Permit.equals(obj.Permit));
        if (!res) break;
        res = this.Contractor == obj.Contractor ||
         (this.Contractor != null && obj.Contractor != null && this.Contractor.equals(obj.Contractor));
        if (!res) break;
        res = this.Supervisor == obj.Supervisor ||
         (this.Supervisor != null && obj.Supervisor != null && this.Supervisor.equals(obj.Supervisor));
        if (!res) break;
        res = this.Handphone == obj.Handphone ||
         (this.Handphone != null && obj.Handphone != null && this.Handphone.equals(obj.Handphone));
        if (!res) break;
        res = this.RoadworkType == obj.RoadworkType;
        if (!res) break;
        res = this.MaintComment == obj.MaintComment ||
         (this.MaintComment != null && obj.MaintComment != null && this.MaintComment.equals(obj.MaintComment));
        if (!res) break;
        res = this.RepairComment == obj.RepairComment ||
         (this.RepairComment != null && obj.RepairComment != null && this.RepairComment.equals(obj.RepairComment));
        if (!res) break;
        res = this.TypeOther == obj.TypeOther ||
         (this.TypeOther != null && obj.TypeOther != null && this.TypeOther.equals(obj.TypeOther));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
