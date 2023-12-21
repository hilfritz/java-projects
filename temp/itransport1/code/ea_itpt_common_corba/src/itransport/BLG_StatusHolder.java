package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::BLG_Status
 * <li> <b>Repository Id</b> IDL:itransport/BLG_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct BLG_Status {
  ...
};
 * </pre>
 */
public final class BLG_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.BLG_Status value;

public BLG_StatusHolder () {
}

public BLG_StatusHolder (final itransport.BLG_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.BLG_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.BLG_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.BLG_StatusHelper.type();
}
}
