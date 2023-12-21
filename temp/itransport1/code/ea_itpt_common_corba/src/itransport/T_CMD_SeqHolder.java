package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_CMD_Seq
 * <li> <b>Repository Id</b> IDL:itransport/T_CMD_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.T_CMD&gt T_CMD_Seq;
 * </pre>
 */
public final class T_CMD_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_CMD[] value;

public T_CMD_SeqHolder () {
}

public T_CMD_SeqHolder (final itransport.T_CMD[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_CMD_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_CMD_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_CMD_SeqHelper.type();
}
}
