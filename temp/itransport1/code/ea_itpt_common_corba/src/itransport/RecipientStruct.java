package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RecipientStruct
 * <li> <b>Repository Id</b> IDL:itransport/RecipientStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RecipientStruct {
  ...
};
 * </pre>
 */
public final class RecipientStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String NAME;
  
  public java.lang.String SALUTATION;
  
  public java.lang.String ORGANIZATION;
  
  public java.lang.String PGR_NO;
  
  public java.lang.String FAX_NO;
  
  public java.lang.String PHONE_NO;
  
  public java.lang.String HANDPHONE;
  
  public java.lang.String DESIGNATION;

  public RecipientStruct () {
    NAME = "";
    SALUTATION = "";
    ORGANIZATION = "";
    PGR_NO = "";
    FAX_NO = "";
    PHONE_NO = "";
    HANDPHONE = "";
    DESIGNATION = "";
  }

  public RecipientStruct (final java.lang.String NAME, 
                          final java.lang.String SALUTATION, 
                          final java.lang.String ORGANIZATION, 
                          final java.lang.String PGR_NO, 
                          final java.lang.String FAX_NO, 
                          final java.lang.String PHONE_NO, 
                          final java.lang.String HANDPHONE, 
                          final java.lang.String DESIGNATION) {
    this.NAME = NAME;
    this.SALUTATION = SALUTATION;
    this.ORGANIZATION = ORGANIZATION;
    this.PGR_NO = PGR_NO;
    this.FAX_NO = FAX_NO;
    this.PHONE_NO = PHONE_NO;
    this.HANDPHONE = HANDPHONE;
    this.DESIGNATION = DESIGNATION;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.RecipientStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String NAME=");
    _ret.append(NAME != null?'\"' + NAME + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String SALUTATION=");
    _ret.append(SALUTATION != null?'\"' + SALUTATION + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ORGANIZATION=");
    _ret.append(ORGANIZATION != null?'\"' + ORGANIZATION + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String PGR_NO=");
    _ret.append(PGR_NO != null?'\"' + PGR_NO + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String FAX_NO=");
    _ret.append(FAX_NO != null?'\"' + FAX_NO + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String PHONE_NO=");
    _ret.append(PHONE_NO != null?'\"' + PHONE_NO + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String HANDPHONE=");
    _ret.append(HANDPHONE != null?'\"' + HANDPHONE + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DESIGNATION=");
    _ret.append(DESIGNATION != null?'\"' + DESIGNATION + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.RecipientStruct) {
      final itransport.RecipientStruct obj = (itransport.RecipientStruct)o;
      boolean res = true;
      do {
        res = this.NAME == obj.NAME ||
         (this.NAME != null && obj.NAME != null && this.NAME.equals(obj.NAME));
        if (!res) break;
        res = this.SALUTATION == obj.SALUTATION ||
         (this.SALUTATION != null && obj.SALUTATION != null && this.SALUTATION.equals(obj.SALUTATION));
        if (!res) break;
        res = this.ORGANIZATION == obj.ORGANIZATION ||
         (this.ORGANIZATION != null && obj.ORGANIZATION != null && this.ORGANIZATION.equals(obj.ORGANIZATION));
        if (!res) break;
        res = this.PGR_NO == obj.PGR_NO ||
         (this.PGR_NO != null && obj.PGR_NO != null && this.PGR_NO.equals(obj.PGR_NO));
        if (!res) break;
        res = this.FAX_NO == obj.FAX_NO ||
         (this.FAX_NO != null && obj.FAX_NO != null && this.FAX_NO.equals(obj.FAX_NO));
        if (!res) break;
        res = this.PHONE_NO == obj.PHONE_NO ||
         (this.PHONE_NO != null && obj.PHONE_NO != null && this.PHONE_NO.equals(obj.PHONE_NO));
        if (!res) break;
        res = this.HANDPHONE == obj.HANDPHONE ||
         (this.HANDPHONE != null && obj.HANDPHONE != null && this.HANDPHONE.equals(obj.HANDPHONE));
        if (!res) break;
        res = this.DESIGNATION == obj.DESIGNATION ||
         (this.DESIGNATION != null && obj.DESIGNATION != null && this.DESIGNATION.equals(obj.DESIGNATION));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
