package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_SMSRecv
 * <li> <b>Repository Id</b> IDL:UMH/Seq_SMSRecv:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.SMSRecv&gt Seq_SMSRecv;
 * </pre>
 */
public final class Seq_SMSRecvHolder implements org.omg.CORBA.portable.Streamable {
public UMH.SMSRecv[] value;

public Seq_SMSRecvHolder () {
}

public Seq_SMSRecvHolder (final UMH.SMSRecv[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.Seq_SMSRecvHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.Seq_SMSRecvHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.Seq_SMSRecvHelper.type();
}
}
