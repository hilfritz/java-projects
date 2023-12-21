package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TTD_Status
 * <li> <b>Repository Id</b> IDL:itransport/TTD_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TTD_Status {
  ...
};
 * </pre>
 */
public final class TTD_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TTD_Status value;

public TTD_StatusHolder () {
}

public TTD_StatusHolder (final itransport.TTD_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TTD_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TTD_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TTD_StatusHelper.type();
}
}
