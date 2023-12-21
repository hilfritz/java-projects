package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistIRCommentsStruct
 * <li> <b>Repository Id</b> IDL:itransport/HistIRCommentsStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HistIRCommentsStruct {
  ...
};
 * </pre>
 */
public final class HistIRCommentsStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HistIRCommentsStruct value;

public HistIRCommentsStructHolder () {
}

public HistIRCommentsStructHolder (final itransport.HistIRCommentsStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HistIRCommentsStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HistIRCommentsStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HistIRCommentsStructHelper.type();
}
}
