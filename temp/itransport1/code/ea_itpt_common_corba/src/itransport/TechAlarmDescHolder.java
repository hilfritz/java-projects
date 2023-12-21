package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TechAlarmDesc
 * <li> <b>Repository Id</b> IDL:itransport/TechAlarmDesc:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TechAlarmDesc {
  ...
};
 * </pre>
 */
public final class TechAlarmDescHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TechAlarmDesc value;

public TechAlarmDescHolder () {
}

public TechAlarmDescHolder (final itransport.TechAlarmDesc _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TechAlarmDescHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TechAlarmDescHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TechAlarmDescHelper.type();
}
}
