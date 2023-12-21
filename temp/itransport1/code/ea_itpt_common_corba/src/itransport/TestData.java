package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TestData
 * <li> <b>Repository Id</b> IDL:itransport/TestData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TestData {
  ...
};
 * </pre>
 */
public final class TestData implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String name;
  
  public float salary;

  public TestData () {
    name = "";
  }

  public TestData (final java.lang.String name, 
                   final float salary) {
    this.name = name;
    this.salary = salary;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TestData {");
    _ret.append("\n");
    _ret.append("java.lang.String name=");
    _ret.append(name != null?'\"' + name + '\"':null);
    _ret.append(",\n");
    _ret.append("float salary=");
    _ret.append(salary);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.TestData) {
      final itransport.TestData obj = (itransport.TestData)o;
      boolean res = true;
      do {
        res = this.name == obj.name ||
         (this.name != null && obj.name != null && this.name.equals(obj.name));
        if (!res) break;
        res = this.salary == obj.salary;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
