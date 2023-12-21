package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PPCmdStruct
 * <li> <b>Repository Id</b> IDL:itransport/PPCmdStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PPCmdStruct {
  ...
};
 * </pre>
 */
public final class PPCmdStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PPCmdStruct value;

public PPCmdStructHolder () {
}

public PPCmdStructHolder (final itransport.PPCmdStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PPCmdStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PPCmdStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PPCmdStructHelper.type();
}
}
