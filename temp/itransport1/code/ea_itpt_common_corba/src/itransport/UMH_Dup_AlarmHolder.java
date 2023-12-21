package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_Dup_Alarm
 * <li> <b>Repository Id</b> IDL:itransport/UMH_Dup_Alarm:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_Dup_Alarm {
  ...
};
 * </pre>
 */
public final class UMH_Dup_AlarmHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UMH_Dup_Alarm value;

public UMH_Dup_AlarmHolder () {
}

public UMH_Dup_AlarmHolder (final itransport.UMH_Dup_Alarm _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UMH_Dup_AlarmHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UMH_Dup_AlarmHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UMH_Dup_AlarmHelper.type();
}
}
