package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_SMSSend
 * <li> <b>Repository Id</b> IDL:UMH/Seq_SMSSend:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.SMSSend&gt Seq_SMSSend;
 * </pre>
 */
public final class Seq_SMSSendHolder implements org.omg.CORBA.portable.Streamable {
public UMH.SMSSend[] value;

public Seq_SMSSendHolder () {
}

public Seq_SMSSendHolder (final UMH.SMSSend[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.Seq_SMSSendHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.Seq_SMSSendHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.Seq_SMSSendHelper.type();
}
}
