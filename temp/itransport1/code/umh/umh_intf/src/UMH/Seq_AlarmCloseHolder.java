package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_AlarmClose
 * <li> <b>Repository Id</b> IDL:UMH/Seq_AlarmClose:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.AlarmClose&gt Seq_AlarmClose;
 * </pre>
 */
public final class Seq_AlarmCloseHolder implements org.omg.CORBA.portable.Streamable {
public UMH.GenericAlarmClose[] value;

public Seq_AlarmCloseHolder () {
}

public Seq_AlarmCloseHolder (final UMH.GenericAlarmClose[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.Seq_AlarmCloseHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.Seq_AlarmCloseHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.Seq_AlarmCloseHelper.type();
}
}
