package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_DupAlarmWOList
 * <li> <b>Repository Id</b> IDL:UMH/Seq_DupAlarmWOList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.DupAlarmWOList&gt Seq_DupAlarmWOList;
 * </pre>
 */
public final class Seq_DupAlarmWOListHolder implements org.omg.CORBA.portable.Streamable {
public UMH.DupAlarmWOList[] value;

public Seq_DupAlarmWOListHolder () {
}

public Seq_DupAlarmWOListHolder (final UMH.DupAlarmWOList[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.Seq_DupAlarmWOListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.Seq_DupAlarmWOListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.Seq_DupAlarmWOListHelper.type();
}
}
