package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::SMSRecv
 * <li> <b>Repository Id</b> IDL:UMH/SMSRecv:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMSRecv {
  ...
};
 * </pre>
 */
public final class SMSRecvHolder implements org.omg.CORBA.portable.Streamable {
public UMH.SMSRecv value;

public SMSRecvHolder () {
}

public SMSRecvHolder (final UMH.SMSRecv _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.SMSRecvHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.SMSRecvHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.SMSRecvHelper.type();
}
}
