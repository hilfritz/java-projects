package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::His_Equip_Status
 * <li> <b>Repository Id</b> IDL:itransport/His_Equip_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct His_Equip_Status {
  ...
};
 * </pre>
 */
public final class His_Equip_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.His_Equip_Status value;

public His_Equip_StatusHolder () {
}

public His_Equip_StatusHolder (final itransport.His_Equip_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.His_Equip_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.His_Equip_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.His_Equip_StatusHelper.type();
}
}
