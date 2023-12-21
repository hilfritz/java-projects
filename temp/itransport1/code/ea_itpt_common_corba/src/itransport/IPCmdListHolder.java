package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::IPCmdList
 * <li> <b>Repository Id</b> IDL:itransport/IPCmdList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structIPCmd&gt IPCmdList;
 * </pre>
 */
public final class IPCmdListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structIPCmd[] value;

public IPCmdListHolder () {
}

public IPCmdListHolder (final itransport.structIPCmd[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IPCmdListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IPCmdListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IPCmdListHelper.type();
}
}
