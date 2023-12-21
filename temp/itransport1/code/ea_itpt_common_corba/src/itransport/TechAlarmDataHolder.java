package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TechAlarmData
 * <li> <b>Repository Id</b> IDL:itransport/TechAlarmData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TechAlarmData {
  ...
};
 * </pre>
 */
public final class TechAlarmDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TechAlarmData value;

public TechAlarmDataHolder () {
}

public TechAlarmDataHolder (final itransport.TechAlarmData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TechAlarmDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TechAlarmDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TechAlarmDataHelper.type();
}
}
