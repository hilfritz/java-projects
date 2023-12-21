package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UPV_Status
 * <li> <b>Repository Id</b> IDL:itransport/UPV_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UPV_Status {
  ...
};
 * </pre>
 */
public final class UPV_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UPV_Status value;

public UPV_StatusHolder () {
}

public UPV_StatusHolder (final itransport.UPV_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UPV_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UPV_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UPV_StatusHelper.type();
}
}
