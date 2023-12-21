package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TMD_Status
 * <li> <b>Repository Id</b> IDL:itransport/TMD_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TMD_Status {
  ...
};
 * </pre>
 */
public final class TMD_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TMD_Status value;

public TMD_StatusHolder () {
}

public TMD_StatusHolder (final itransport.TMD_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TMD_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TMD_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TMD_StatusHelper.type();
}
}
