package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_TID_Seq
 * <li> <b>Repository Id</b> IDL:itransport/T_TID_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.T_TID&gt T_TID_Seq;
 * </pre>
 */
public final class T_TID_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_TID[] value;

public T_TID_SeqHolder () {
}

public T_TID_SeqHolder (final itransport.T_TID[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_TID_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_TID_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_TID_SeqHelper.type();
}
}
