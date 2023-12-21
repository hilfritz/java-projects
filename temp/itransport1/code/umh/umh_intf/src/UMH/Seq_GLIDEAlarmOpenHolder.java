package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_GLIDEAlarmOpen
 * <li> <b>Repository Id</b> IDL:UMH/Seq_GLIDEAlarmOpen:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.GLIDEAlarmOpen&gt Seq_GLIDEAlarmOpen;
 * </pre>
 */
public final class Seq_GLIDEAlarmOpenHolder implements org.omg.CORBA.portable.Streamable {
public UMH.GenericAlarmOpen[] value;

public Seq_GLIDEAlarmOpenHolder () {
}

public Seq_GLIDEAlarmOpenHolder (final UMH.GenericAlarmOpen[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.Seq_GLIDEAlarmOpenHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.Seq_GLIDEAlarmOpenHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.Seq_GLIDEAlarmOpenHelper.type();
}
}
