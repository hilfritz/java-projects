package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LUS_Status
 * <li> <b>Repository Id</b> IDL:itransport/LUS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LUS_Status {
  ...
};
 * </pre>
 */
public final class LUS_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.LUS_Status value;

public LUS_StatusHolder () {
}

public LUS_StatusHolder (final itransport.LUS_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LUS_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LUS_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LUS_StatusHelper.type();
}
}
