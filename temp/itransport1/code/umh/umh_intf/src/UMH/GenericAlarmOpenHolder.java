package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::GenericAlarmOpen
 * <li> <b>Repository Id</b> IDL:UMH/GenericAlarmOpen:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GenericAlarmOpen {
  ...
};
 * </pre>
 */
public final class GenericAlarmOpenHolder implements org.omg.CORBA.portable.Streamable {
public UMH.GenericAlarmOpen value;

public GenericAlarmOpenHolder () {
}

public GenericAlarmOpenHolder (final UMH.GenericAlarmOpen _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.GenericAlarmOpenHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.GenericAlarmOpenHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.GenericAlarmOpenHelper.type();
}
}
