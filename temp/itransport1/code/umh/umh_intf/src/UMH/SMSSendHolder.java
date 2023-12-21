package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::SMSSend
 * <li> <b>Repository Id</b> IDL:UMH/SMSSend:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMSSend {
  ...
};
 * </pre>
 */
public final class SMSSendHolder implements org.omg.CORBA.portable.Streamable {
public UMH.SMSSend value;

public SMSSendHolder () {
}

public SMSSendHolder (final UMH.SMSSend _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.SMSSendHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.SMSSendHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.SMSSendHelper.type();
}
}
