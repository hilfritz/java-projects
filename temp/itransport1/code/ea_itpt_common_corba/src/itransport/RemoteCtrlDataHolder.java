package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RemoteCtrlData
 * <li> <b>Repository Id</b> IDL:itransport/RemoteCtrlData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RemoteCtrlData {
  ...
};
 * </pre>
 */
public final class RemoteCtrlDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.RemoteCtrlData value;

public RemoteCtrlDataHolder () {
}

public RemoteCtrlDataHolder (final itransport.RemoteCtrlData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RemoteCtrlDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RemoteCtrlDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RemoteCtrlDataHelper.type();
}
}
