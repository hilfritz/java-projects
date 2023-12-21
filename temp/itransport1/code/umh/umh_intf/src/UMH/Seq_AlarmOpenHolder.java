package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_AlarmOpen
 * <li> <b>Repository Id</b> IDL:UMH/Seq_AlarmOpen:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.AlarmOpen&gt Seq_AlarmOpen;
 * </pre>
 */
public final class Seq_AlarmOpenHolder implements org.omg.CORBA.portable.Streamable {
public UMH.GenericAlarmOpen[] value;

public Seq_AlarmOpenHolder () {
}

public Seq_AlarmOpenHolder (final UMH.GenericAlarmOpen[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.Seq_AlarmOpenHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.Seq_AlarmOpenHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.Seq_AlarmOpenHelper.type();
}
}
