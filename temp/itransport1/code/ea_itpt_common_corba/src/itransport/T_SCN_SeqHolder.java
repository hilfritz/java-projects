package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_SCN_Seq
 * <li> <b>Repository Id</b> IDL:itransport/T_SCN_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.T_SCN&gt T_SCN_Seq;
 * </pre>
 */
public final class T_SCN_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_SCN[] value;

public T_SCN_SeqHolder () {
}

public T_SCN_SeqHolder (final itransport.T_SCN[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_SCN_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_SCN_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_SCN_SeqHelper.type();
}
}
