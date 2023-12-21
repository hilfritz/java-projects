package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EPU_Status
 * <li> <b>Repository Id</b> IDL:itransport/EPU_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EPU_Status {
  ...
};
 * </pre>
 */
public final class EPU_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EPU_Status value;

public EPU_StatusHolder () {
}

public EPU_StatusHolder (final itransport.EPU_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EPU_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EPU_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EPU_StatusHelper.type();
}
}
