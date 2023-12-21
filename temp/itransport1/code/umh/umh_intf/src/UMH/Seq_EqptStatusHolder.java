package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_EqptStatus
 * <li> <b>Repository Id</b> IDL:UMH/Seq_EqptStatus:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.EqptStatus&gt Seq_EqptStatus;
 * </pre>
 */
public final class Seq_EqptStatusHolder implements org.omg.CORBA.portable.Streamable {
public UMH.EqptStatus[] value;

public Seq_EqptStatusHolder () {
}

public Seq_EqptStatusHolder (final UMH.EqptStatus[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.Seq_EqptStatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.Seq_EqptStatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.Seq_EqptStatusHelper.type();
}
}
