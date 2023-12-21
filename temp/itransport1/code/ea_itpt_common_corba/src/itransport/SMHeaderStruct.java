package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SMHeaderStruct
 * <li> <b>Repository Id</b> IDL:itransport/SMHeaderStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMHeaderStruct {
  ...
};
 * </pre>
 */
public final class SMHeaderStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public byte ssNo;
  
  public byte ds;
  
  public short nomCL;
  
  public short actCL;
  
  public short rl;
  
  public short repSA;
  
  public byte byte1;
  
  public byte byte3;
  
  public byte byte4;
  
  public byte byte5;
  
  public byte byte6;
  
  public byte byte7;
  
  public byte byte8;
  
  public byte byte9;
  
  public byte byte10;

  public SMHeaderStruct () {
  }

  public SMHeaderStruct (final byte ssNo, 
                         final byte ds, 
                         final short nomCL, 
                         final short actCL, 
                         final short rl, 
                         final short repSA, 
                         final byte byte1, 
                         final byte byte3, 
                         final byte byte4, 
                         final byte byte5, 
                         final byte byte6, 
                         final byte byte7, 
                         final byte byte8, 
                         final byte byte9, 
                         final byte byte10) {
    this.ssNo = ssNo;
    this.ds = ds;
    this.nomCL = nomCL;
    this.actCL = actCL;
    this.rl = rl;
    this.repSA = repSA;
    this.byte1 = byte1;
    this.byte3 = byte3;
    this.byte4 = byte4;
    this.byte5 = byte5;
    this.byte6 = byte6;
    this.byte7 = byte7;
    this.byte8 = byte8;
    this.byte9 = byte9;
    this.byte10 = byte10;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SMHeaderStruct {");
    _ret.append("\n");
    _ret.append("byte ssNo=");
    _ret.append(ssNo);
    _ret.append(",\n");
    _ret.append("byte ds=");
    _ret.append(ds);
    _ret.append(",\n");
    _ret.append("short nomCL=");
    _ret.append(nomCL);
    _ret.append(",\n");
    _ret.append("short actCL=");
    _ret.append(actCL);
    _ret.append(",\n");
    _ret.append("short rl=");
    _ret.append(rl);
    _ret.append(",\n");
    _ret.append("short repSA=");
    _ret.append(repSA);
    _ret.append(",\n");
    _ret.append("byte byte1=");
    _ret.append(byte1);
    _ret.append(",\n");
    _ret.append("byte byte3=");
    _ret.append(byte3);
    _ret.append(",\n");
    _ret.append("byte byte4=");
    _ret.append(byte4);
    _ret.append(",\n");
    _ret.append("byte byte5=");
    _ret.append(byte5);
    _ret.append(",\n");
    _ret.append("byte byte6=");
    _ret.append(byte6);
    _ret.append(",\n");
    _ret.append("byte byte7=");
    _ret.append(byte7);
    _ret.append(",\n");
    _ret.append("byte byte8=");
    _ret.append(byte8);
    _ret.append(",\n");
    _ret.append("byte byte9=");
    _ret.append(byte9);
    _ret.append(",\n");
    _ret.append("byte byte10=");
    _ret.append(byte10);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SMHeaderStruct) {
      final itransport.SMHeaderStruct obj = (itransport.SMHeaderStruct)o;
      boolean res = true;
      do {
        res = this.ssNo == obj.ssNo;
        if (!res) break;
        res = this.ds == obj.ds;
        if (!res) break;
          res = this.nomCL == obj.nomCL;
        if (!res) break;
          res = this.actCL == obj.actCL;
        if (!res) break;
          res = this.rl == obj.rl;
        if (!res) break;
          res = this.repSA == obj.repSA;
        if (!res) break;
        res = this.byte1 == obj.byte1;
        if (!res) break;
        res = this.byte3 == obj.byte3;
        if (!res) break;
        res = this.byte4 == obj.byte4;
        if (!res) break;
        res = this.byte5 == obj.byte5;
        if (!res) break;
        res = this.byte6 == obj.byte6;
        if (!res) break;
        res = this.byte7 == obj.byte7;
        if (!res) break;
        res = this.byte8 == obj.byte8;
        if (!res) break;
        res = this.byte9 == obj.byte9;
        if (!res) break;
        res = this.byte10 == obj.byte10;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
