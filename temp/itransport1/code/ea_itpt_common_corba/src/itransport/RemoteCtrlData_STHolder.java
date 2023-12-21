package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RemoteCtrlData_ST
 * <li> <b>Repository Id</b> IDL:itransport/RemoteCtrlData_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RemoteCtrlData_ST {
  ...
};
 * </pre>
 */
public final class RemoteCtrlData_STHolder implements org.omg.CORBA.portable.Streamable {
public itransport.RemoteCtrlData_ST value;

public RemoteCtrlData_STHolder () {
}

public RemoteCtrlData_STHolder (final itransport.RemoteCtrlData_ST _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RemoteCtrlData_STHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RemoteCtrlData_STHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RemoteCtrlData_STHelper.type();
}
}
