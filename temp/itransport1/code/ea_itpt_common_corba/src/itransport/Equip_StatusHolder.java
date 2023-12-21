package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Equip_Status
 * <li> <b>Repository Id</b> IDL:itransport/Equip_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Equip_Status {
  ...
};
 * </pre>
 */
public final class Equip_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Equip_Status value;

public Equip_StatusHolder () {
}

public Equip_StatusHolder (final itransport.Equip_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Equip_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Equip_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Equip_StatusHelper.type();
}
}
