package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::DupAlarmWOList
 * <li> <b>Repository Id</b> IDL:UMH/DupAlarmWOList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DupAlarmWOList {
  ...
};
 * </pre>
 */
public final class DupAlarmWOListHolder implements org.omg.CORBA.portable.Streamable {
public UMH.DupAlarmWOList value;

public DupAlarmWOListHolder () {
}

public DupAlarmWOListHolder (final UMH.DupAlarmWOList _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.DupAlarmWOListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.DupAlarmWOListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.DupAlarmWOListHelper.type();
}
}
