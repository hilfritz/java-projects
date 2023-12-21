package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RTAttributeInfoStruct
 * <li> <b>Repository Id</b> IDL:itransport/RTAttributeInfoStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RTAttributeInfoStruct {
  ...
};
 * </pre>
 */
public final class RTAttributeInfoStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.RTAttributeInfoStruct value;

public RTAttributeInfoStructHolder () {
}

public RTAttributeInfoStructHolder (final itransport.RTAttributeInfoStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RTAttributeInfoStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RTAttributeInfoStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RTAttributeInfoStructHelper.type();
}
}
