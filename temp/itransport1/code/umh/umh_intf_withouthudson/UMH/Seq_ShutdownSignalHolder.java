package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_ShutdownSignal
 * <li> <b>Repository Id</b> IDL:UMH/Seq_ShutdownSignal:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.ShutdownSignal&gt Seq_ShutdownSignal;
 * </pre>
 */
public final class Seq_ShutdownSignalHolder implements org.omg.CORBA.portable.Streamable {
public UMH.ShutdownSignal[] value;

public Seq_ShutdownSignalHolder () {
}

public Seq_ShutdownSignalHolder (final UMH.ShutdownSignal[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.Seq_ShutdownSignalHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.Seq_ShutdownSignalHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.Seq_ShutdownSignalHelper.type();
}
}
