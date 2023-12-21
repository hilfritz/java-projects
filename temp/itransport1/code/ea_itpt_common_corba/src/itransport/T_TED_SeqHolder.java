package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_TED_Seq
 * <li> <b>Repository Id</b> IDL:itransport/T_TED_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.T_TED&gt T_TED_Seq;
 * </pre>
 */
public final class T_TED_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_TED[] value;

public T_TED_SeqHolder () {
}

public T_TED_SeqHolder (final itransport.T_TED[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_TED_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_TED_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_TED_SeqHelper.type();
}
}
