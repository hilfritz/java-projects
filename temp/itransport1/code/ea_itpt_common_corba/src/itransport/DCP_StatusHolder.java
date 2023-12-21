package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::DCP_Status
 * <li> <b>Repository Id</b> IDL:itransport/DCP_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DCP_Status {
  ...
};
 * </pre>
 */
public final class DCP_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.DCP_Status value;

public DCP_StatusHolder () {
}

public DCP_StatusHolder (final itransport.DCP_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.DCP_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.DCP_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.DCP_StatusHelper.type();
}
}
