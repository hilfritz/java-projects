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
public final class TestDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TestData value;

public TestDataHolder () {
}

public TestDataHolder (final itransport.TestData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TestDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TestDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TestDataHelper.type();
}
}
