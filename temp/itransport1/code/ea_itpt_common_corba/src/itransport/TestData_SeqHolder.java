package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TestData_Seq
 * <li> <b>Repository Id</b> IDL:itransport/TestData_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TestData&gt TestData_Seq;
 * </pre>
 */
public final class TestData_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TestData[] value;

public TestData_SeqHolder () {
}

public TestData_SeqHolder (final itransport.TestData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TestData_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TestData_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TestData_SeqHelper.type();
}
}
