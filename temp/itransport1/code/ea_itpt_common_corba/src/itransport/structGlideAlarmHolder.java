package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structGlideAlarm
 * <li> <b>Repository Id</b> IDL:itransport/structGlideAlarm:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structGlideAlarm {
  ...
};
 * </pre>
 */
public final class structGlideAlarmHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structGlideAlarm value;

public structGlideAlarmHolder () {
}

public structGlideAlarmHolder (final itransport.structGlideAlarm _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structGlideAlarmHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structGlideAlarmHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structGlideAlarmHelper.type();
}
}
