package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_SVMS_Seq
 * <li> <b>Repository Id</b> IDL:itransport/T_SVMS_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.T_SVMS&gt T_SVMS_Seq;
 * </pre>
 */
public final class T_SVMS_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_SVMS[] value;

public T_SVMS_SeqHolder () {
}

public T_SVMS_SeqHolder (final itransport.T_SVMS[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_SVMS_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_SVMS_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_SVMS_SeqHelper.type();
}
}
