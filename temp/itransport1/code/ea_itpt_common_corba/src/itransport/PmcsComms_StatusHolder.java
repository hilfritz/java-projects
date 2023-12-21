package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PmcsComms_Status
 * <li> <b>Repository Id</b> IDL:itransport/PmcsComms_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PmcsComms_Status {
  ...
};
 * </pre>
 */
public final class PmcsComms_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PmcsComms_Status value;

public PmcsComms_StatusHolder () {
}

public PmcsComms_StatusHolder (final itransport.PmcsComms_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PmcsComms_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PmcsComms_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PmcsComms_StatusHelper.type();
}
}
