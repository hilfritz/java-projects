package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::CLP_Status
 * <li> <b>Repository Id</b> IDL:itransport/CLP_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct CLP_Status {
  ...
};
 * </pre>
 */
public final class CLP_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.CLP_Status value;

public CLP_StatusHolder () {
}

public CLP_StatusHolder (final itransport.CLP_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.CLP_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.CLP_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.CLP_StatusHelper.type();
}
}
