package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_FTPDone
 * <li> <b>Repository Id</b> IDL:UMH/Seq_FTPDone:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.FTPDone&gt Seq_FTPDone;
 * </pre>
 */
public final class Seq_FTPDoneHolder implements org.omg.CORBA.portable.Streamable {
public UMH.FTPDone[] value;

public Seq_FTPDoneHolder () {
}

public Seq_FTPDoneHolder (final UMH.FTPDone[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.Seq_FTPDoneHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.Seq_FTPDoneHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.Seq_FTPDoneHelper.type();
}
}
