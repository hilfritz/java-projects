package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LMO_Status
 * <li> <b>Repository Id</b> IDL:itransport/LMO_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LMO_Status {
  ...
};
 * </pre>
 */
public final class LMO_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.LMO_Status value;

public LMO_StatusHolder () {
}

public LMO_StatusHolder (final itransport.LMO_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LMO_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LMO_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LMO_StatusHelper.type();
}
}
