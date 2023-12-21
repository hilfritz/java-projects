package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RemoteCtrlData_ST_Seq
 * <li> <b>Repository Id</b> IDL:itransport/RemoteCtrlData_ST_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.RemoteCtrlData_ST&gt RemoteCtrlData_ST_Seq;
 * </pre>
 */
public final class RemoteCtrlData_ST_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.RemoteCtrlData_ST[] value;

public RemoteCtrlData_ST_SeqHolder () {
}

public RemoteCtrlData_ST_SeqHolder (final itransport.RemoteCtrlData_ST[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RemoteCtrlData_ST_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RemoteCtrlData_ST_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RemoteCtrlData_ST_SeqHelper.type();
}
}
