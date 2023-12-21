package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::System_Status
 * <li> <b>Repository Id</b> IDL:itransport/System_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct System_Status {
  ...
};
 * </pre>
 */
public final class System_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.System_Status value;

public System_StatusHolder () {
}

public System_StatusHolder (final itransport.System_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.System_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.System_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.System_StatusHelper.type();
}
}
