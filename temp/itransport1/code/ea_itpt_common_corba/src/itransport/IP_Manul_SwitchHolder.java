package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IP_Manul_Switch
 * <li> <b>Repository Id</b> IDL:itransport/IP_Manul_Switch:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IP_Manul_Switch {
  ...
};
 * </pre>
 */
public final class IP_Manul_SwitchHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IP_Manul_Switch value;

public IP_Manul_SwitchHolder () {
}

public IP_Manul_SwitchHolder (final itransport.IP_Manul_Switch _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IP_Manul_SwitchHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IP_Manul_SwitchHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IP_Manul_SwitchHelper.type();
}
}
