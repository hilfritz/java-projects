package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Equip_AckStatus
 * <li> <b>Repository Id</b> IDL:itransport/Equip_AckStatus:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Equip_AckStatus {
  ...
};
 * </pre>
 */
public final class Equip_AckStatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Equip_AckStatus value;

public Equip_AckStatusHolder () {
}

public Equip_AckStatusHolder (final itransport.Equip_AckStatus _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Equip_AckStatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Equip_AckStatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Equip_AckStatusHelper.type();
}
}
