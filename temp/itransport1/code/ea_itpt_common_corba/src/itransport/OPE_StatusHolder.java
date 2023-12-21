package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::OPE_Status
 * <li> <b>Repository Id</b> IDL:itransport/OPE_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct OPE_Status {
  ...
};
 * </pre>
 */
public final class OPE_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.OPE_Status value;

public OPE_StatusHolder () {
}

public OPE_StatusHolder (final itransport.OPE_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.OPE_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.OPE_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.OPE_StatusHelper.type();
}
}
