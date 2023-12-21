package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Eway_Config_VMS_Lib
 * <li> <b>Repository Id</b> IDL:itransport/Eway_Config_VMS_Lib:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Eway_Config_VMS_Lib {
  ...
};
 * </pre>
 */
public final class Eway_Config_VMS_LibHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Eway_Config_VMS_Lib value;

public Eway_Config_VMS_LibHolder () {
}

public Eway_Config_VMS_LibHolder (final itransport.Eway_Config_VMS_Lib _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Eway_Config_VMS_LibHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Eway_Config_VMS_LibHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Eway_Config_VMS_LibHelper.type();
}
}
