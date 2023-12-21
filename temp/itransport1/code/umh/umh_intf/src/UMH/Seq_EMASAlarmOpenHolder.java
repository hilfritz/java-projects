package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_EMASAlarmOpen
 * <li> <b>Repository Id</b> IDL:UMH/Seq_EMASAlarmOpen:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.EMASAlarmOpen&gt Seq_EMASAlarmOpen;
 * </pre>
 */
public final class Seq_EMASAlarmOpenHolder implements org.omg.CORBA.portable.Streamable {
public UMH.GenericAlarmOpen[] value;

public Seq_EMASAlarmOpenHolder () {
}

public Seq_EMASAlarmOpenHolder (final UMH.GenericAlarmOpen[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.Seq_EMASAlarmOpenHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.Seq_EMASAlarmOpenHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.Seq_EMASAlarmOpenHelper.type();
}
}
