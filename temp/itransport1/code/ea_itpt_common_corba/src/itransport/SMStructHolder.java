package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SMStruct
 * <li> <b>Repository Id</b> IDL:itransport/SMStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMStruct {
  ...
};
 * </pre>
 */
public final class SMStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SMStruct value;

public SMStructHolder () {
}

public SMStructHolder (final itransport.SMStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SMStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SMStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SMStructHelper.type();
}
}
