package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::BCP_Status
 * <li> <b>Repository Id</b> IDL:itransport/BCP_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct BCP_Status {
  ...
};
 * </pre>
 */
public final class BCP_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.BCP_Status value;

public BCP_StatusHolder () {
}

public BCP_StatusHolder (final itransport.BCP_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.BCP_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.BCP_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.BCP_StatusHelper.type();
}
}
