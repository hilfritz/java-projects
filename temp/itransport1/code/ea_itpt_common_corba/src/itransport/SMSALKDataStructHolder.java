package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SMSALKDataStruct
 * <li> <b>Repository Id</b> IDL:itransport/SMSALKDataStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMSALKDataStruct {
  ...
};
 * </pre>
 */
public final class SMSALKDataStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SMSALKDataStruct value;

public SMSALKDataStructHolder () {
}

public SMSALKDataStructHolder (final itransport.SMSALKDataStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SMSALKDataStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SMSALKDataStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SMSALKDataStructHelper.type();
}
}
