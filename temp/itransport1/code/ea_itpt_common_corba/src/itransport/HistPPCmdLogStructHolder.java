package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistPPCmdLogStruct
 * <li> <b>Repository Id</b> IDL:itransport/HistPPCmdLogStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HistPPCmdLogStruct {
  ...
};
 * </pre>
 */
public final class HistPPCmdLogStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HistPPCmdLogStruct value;

public HistPPCmdLogStructHolder () {
}

public HistPPCmdLogStructHolder (final itransport.HistPPCmdLogStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HistPPCmdLogStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HistPPCmdLogStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HistPPCmdLogStructHelper.type();
}
}
