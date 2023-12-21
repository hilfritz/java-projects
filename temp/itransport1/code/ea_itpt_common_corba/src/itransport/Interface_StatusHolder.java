package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Interface_Status
 * <li> <b>Repository Id</b> IDL:itransport/Interface_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Interface_Status {
  ...
};
 * </pre>
 */
public final class Interface_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Interface_Status value;

public Interface_StatusHolder () {
}

public Interface_StatusHolder (final itransport.Interface_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Interface_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Interface_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Interface_StatusHelper.type();
}
}
