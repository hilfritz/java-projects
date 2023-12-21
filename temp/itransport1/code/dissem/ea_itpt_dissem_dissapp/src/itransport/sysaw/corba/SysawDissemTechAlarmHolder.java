package itransport.sysaw.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147.new/itpt_main/itpt_common_corba/idl/sysaw_tim.idl"
 * <li> <b>IDL Name</b>      ::itransport::sysaw::corba::SysawDissemTechAlarm
 * <li> <b>Repository Id</b> IDL:itransport/sysaw/corba/SysawDissemTechAlarm:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SysawDissemTechAlarm {
  ...
};
 * </pre>
 */
public final class SysawDissemTechAlarmHolder implements org.omg.CORBA.portable.Streamable {
public itransport.sysaw.corba.SysawDissemTechAlarm value;

public SysawDissemTechAlarmHolder () {
}

public SysawDissemTechAlarmHolder (final itransport.sysaw.corba.SysawDissemTechAlarm _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.sysaw.corba.SysawDissemTechAlarmHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.sysaw.corba.SysawDissemTechAlarmHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.sysaw.corba.SysawDissemTechAlarmHelper.type();
}
}
