package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::ShutdownSignal
 * <li> <b>Repository Id</b> IDL:UMH/ShutdownSignal:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ShutdownSignal {
  ...
};
 * </pre>
 */
public final class ShutdownSignalHolder implements org.omg.CORBA.portable.Streamable {
public UMH.ShutdownSignal value;

public ShutdownSignalHolder () {
}

public ShutdownSignalHolder (final UMH.ShutdownSignal _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.ShutdownSignalHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.ShutdownSignalHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.ShutdownSignalHelper.type();
}
}
