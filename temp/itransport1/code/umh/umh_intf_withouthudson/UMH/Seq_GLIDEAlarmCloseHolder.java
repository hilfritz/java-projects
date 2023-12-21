package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_GLIDEAlarmClose
 * <li> <b>Repository Id</b> IDL:UMH/Seq_GLIDEAlarmClose:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.GLIDEAlarmClose&gt Seq_GLIDEAlarmClose;
 * </pre>
 */
public final class Seq_GLIDEAlarmCloseHolder implements org.omg.CORBA.portable.Streamable {
public UMH.GenericAlarmClose[] value;

public Seq_GLIDEAlarmCloseHolder () {
}

public Seq_GLIDEAlarmCloseHolder (final UMH.GenericAlarmClose[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.Seq_GLIDEAlarmCloseHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.Seq_GLIDEAlarmCloseHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.Seq_GLIDEAlarmCloseHelper.type();
}
}
