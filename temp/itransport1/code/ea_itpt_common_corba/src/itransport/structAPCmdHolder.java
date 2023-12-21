package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::structAPCmd
 * <li> <b>Repository Id</b> IDL:itransport/structAPCmd:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structAPCmd {
  ...
};
 * </pre>
 */
public final class structAPCmdHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structAPCmd value;

public structAPCmdHolder () {
}

public structAPCmdHolder (final itransport.structAPCmd _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structAPCmdHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structAPCmdHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structAPCmdHelper.type();
}
}
