package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::CMSInfo
 * <li> <b>Repository Id</b> IDL:itransport/ea/CMSInfo:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct CMSInfo {
  ...
};
 * </pre>
 */
public final class CMSInfoHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.CMSInfo value;

public CMSInfoHolder () {
}

public CMSInfoHolder (final itransport.ea.CMSInfo _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.CMSInfoHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.CMSInfoHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.CMSInfoHelper.type();
}
}
