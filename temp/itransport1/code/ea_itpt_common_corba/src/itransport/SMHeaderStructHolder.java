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
public final class SMHeaderStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SMHeaderStruct value;

public SMHeaderStructHolder () {
}

public SMHeaderStructHolder (final itransport.SMHeaderStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SMHeaderStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SMHeaderStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SMHeaderStructHelper.type();
}
}
