package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structIPCmd
 * <li> <b>Repository Id</b> IDL:itransport/structIPCmd:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structIPCmd {
  ...
};
 * </pre>
 */
public final class structIPCmdHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structIPCmd value;

public structIPCmdHolder () {
}

public structIPCmdHolder (final itransport.structIPCmd _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structIPCmdHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structIPCmdHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structIPCmdHelper.type();
}
}
