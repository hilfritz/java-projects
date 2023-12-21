package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistIrCmdLogStruct
 * <li> <b>Repository Id</b> IDL:itransport/HistIrCmdLogStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HistIrCmdLogStruct {
  ...
};
 * </pre>
 */
public final class HistIrCmdLogStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HistIrCmdLogStruct value;

public HistIrCmdLogStructHolder () {
}

public HistIrCmdLogStructHolder (final itransport.HistIrCmdLogStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HistIrCmdLogStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HistIrCmdLogStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HistIrCmdLogStructHelper.type();
}
}
