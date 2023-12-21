package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::FTPDone
 * <li> <b>Repository Id</b> IDL:UMH/FTPDone:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FTPDone {
  ...
};
 * </pre>
 */
public final class FTPDoneHolder implements org.omg.CORBA.portable.Streamable {
public UMH.FTPDone value;

public FTPDoneHolder () {
}

public FTPDoneHolder (final UMH.FTPDone _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.FTPDoneHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.FTPDoneHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.FTPDoneHelper.type();
}
}
