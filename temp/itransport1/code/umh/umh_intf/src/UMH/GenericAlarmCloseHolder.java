package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::GenericAlarmClose
 * <li> <b>Repository Id</b> IDL:UMH/GenericAlarmClose:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GenericAlarmClose {
  ...
};
 * </pre>
 */
public final class GenericAlarmCloseHolder implements org.omg.CORBA.portable.Streamable {
public UMH.GenericAlarmClose value;

public GenericAlarmCloseHolder () {
}

public GenericAlarmCloseHolder (final UMH.GenericAlarmClose _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.GenericAlarmCloseHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.GenericAlarmCloseHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.GenericAlarmCloseHelper.type();
}
}
