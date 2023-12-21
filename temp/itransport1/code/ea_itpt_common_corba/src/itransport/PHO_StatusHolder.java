package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PHO_Status
 * <li> <b>Repository Id</b> IDL:itransport/PHO_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PHO_Status {
  ...
};
 * </pre>
 */
public final class PHO_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PHO_Status value;

public PHO_StatusHolder () {
}

public PHO_StatusHolder (final itransport.PHO_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PHO_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PHO_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PHO_StatusHelper.type();
}
}
