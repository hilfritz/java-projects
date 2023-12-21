package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HVM_Status
 * <li> <b>Repository Id</b> IDL:itransport/HVM_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HVM_Status {
  ...
};
 * </pre>
 */
public final class HVM_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HVM_Status value;

public HVM_StatusHolder () {
}

public HVM_StatusHolder (final itransport.HVM_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HVM_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HVM_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HVM_StatusHelper.type();
}
}
