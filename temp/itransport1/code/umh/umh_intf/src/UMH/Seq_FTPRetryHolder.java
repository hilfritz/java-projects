package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_FTPRetry
 * <li> <b>Repository Id</b> IDL:UMH/Seq_FTPRetry:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.FTPRetry&gt Seq_FTPRetry;
 * </pre>
 */
public final class Seq_FTPRetryHolder implements org.omg.CORBA.portable.Streamable {
public UMH.FTPRetry[] value;

public Seq_FTPRetryHolder () {
}

public Seq_FTPRetryHolder (final UMH.FTPRetry[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.Seq_FTPRetryHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.Seq_FTPRetryHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.Seq_FTPRetryHelper.type();
}
}
