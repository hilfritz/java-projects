package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::GlideAlarmList
 * <li> <b>Repository Id</b> IDL:itransport/GlideAlarmList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structGlideAlarm&gt GlideAlarmList;
 * </pre>
 */
public final class GlideAlarmListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structGlideAlarm[] value;

public GlideAlarmListHolder () {
}

public GlideAlarmListHolder (final itransport.structGlideAlarm[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.GlideAlarmListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.GlideAlarmListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.GlideAlarmListHelper.type();
}
}
