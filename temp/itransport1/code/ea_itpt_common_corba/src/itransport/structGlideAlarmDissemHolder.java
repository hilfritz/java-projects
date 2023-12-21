package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structGlideAlarmDissem
 * <li> <b>Repository Id</b> IDL:itransport/structGlideAlarmDissem:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structGlideAlarmDissem {
  ...
};
 * </pre>
 */
public final class structGlideAlarmDissemHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structGlideAlarmDissem value;

public structGlideAlarmDissemHolder () {
}

public structGlideAlarmDissemHolder (final itransport.structGlideAlarmDissem _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structGlideAlarmDissemHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structGlideAlarmDissemHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structGlideAlarmDissemHelper.type();
}
}
