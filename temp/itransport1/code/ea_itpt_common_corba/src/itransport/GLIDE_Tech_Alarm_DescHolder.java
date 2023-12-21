package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GLIDE_Tech_Alarm_Desc
 * <li> <b>Repository Id</b> IDL:itransport/GLIDE_Tech_Alarm_Desc:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GLIDE_Tech_Alarm_Desc {
  ...
};
 * </pre>
 */
public final class GLIDE_Tech_Alarm_DescHolder implements org.omg.CORBA.portable.Streamable {
public itransport.GLIDE_Tech_Alarm_Desc value;

public GLIDE_Tech_Alarm_DescHolder () {
}

public GLIDE_Tech_Alarm_DescHolder (final itransport.GLIDE_Tech_Alarm_Desc _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.GLIDE_Tech_Alarm_DescHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.GLIDE_Tech_Alarm_DescHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.GLIDE_Tech_Alarm_DescHelper.type();
}
}
