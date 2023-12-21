package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PPCmdData
 * <li> <b>Repository Id</b> IDL:itransport/PPCmdData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PPCmdData {
  ...
};
 * </pre>
 */
public final class PPCmdDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PPCmdData value;

public PPCmdDataHolder () {
}

public PPCmdDataHolder (final itransport.PPCmdData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PPCmdDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PPCmdDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PPCmdDataHelper.type();
}
}
