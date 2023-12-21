package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structSystemInfo
 * <li> <b>Repository Id</b> IDL:itransport/structSystemInfo:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structSystemInfo {
  ...
};
 * </pre>
 */
public final class structSystemInfoHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structSystemInfo value;

public structSystemInfoHolder () {
}

public structSystemInfoHolder (final itransport.structSystemInfo _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structSystemInfoHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structSystemInfoHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structSystemInfoHelper.type();
}
}
