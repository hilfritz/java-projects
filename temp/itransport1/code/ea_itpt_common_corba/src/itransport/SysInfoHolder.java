package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "sysaw_tim.idl"
 * <li> <b>IDL Name</b>      ::itransport::SysInfo
 * <li> <b>Repository Id</b> IDL:itransport/SysInfo:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SysInfo {
  ...
};
 * </pre>
 */
public final class SysInfoHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SysInfo value;

public SysInfoHolder () {
}

public SysInfoHolder (final itransport.SysInfo _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SysInfoHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SysInfoHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SysInfoHelper.type();
}
}
