package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::BRE_Status
 * <li> <b>Repository Id</b> IDL:itransport/BRE_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct BRE_Status {
  ...
};
 * </pre>
 */
public final class BRE_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.BRE_Status value;

public BRE_StatusHolder () {
}

public BRE_StatusHolder (final itransport.BRE_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.BRE_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.BRE_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.BRE_StatusHelper.type();
}
}
