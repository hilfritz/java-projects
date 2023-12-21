package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GEN_Status
 * <li> <b>Repository Id</b> IDL:itransport/GEN_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GEN_Status {
  ...
};
 * </pre>
 */
public final class GEN_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.GEN_Status value;

public GEN_StatusHolder () {
}

public GEN_StatusHolder (final itransport.GEN_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.GEN_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.GEN_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.GEN_StatusHelper.type();
}
}
