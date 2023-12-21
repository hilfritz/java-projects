package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::AP_Struct
 * <li> <b>Repository Id</b> IDL:itransport/AP_Struct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct AP_Struct {
  ...
};
 * </pre>
 */
public final class AP_StructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.AP_Struct value;

public AP_StructHolder () {
}

public AP_StructHolder (final itransport.AP_Struct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.AP_StructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.AP_StructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.AP_StructHelper.type();
}
}
