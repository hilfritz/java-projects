package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PTZ_Status
 * <li> <b>Repository Id</b> IDL:itransport/PTZ_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PTZ_Status {
  ...
};
 * </pre>
 */
public final class PTZ_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PTZ_Status value;

public PTZ_StatusHolder () {
}

public PTZ_StatusHolder (final itransport.PTZ_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PTZ_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PTZ_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PTZ_StatusHelper.type();
}
}
