package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_BVMS_Seq
 * <li> <b>Repository Id</b> IDL:itransport/T_BVMS_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.T_BVMS&gt T_BVMS_Seq;
 * </pre>
 */
public final class T_BVMS_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_BVMS[] value;

public T_BVMS_SeqHolder () {
}

public T_BVMS_SeqHolder (final itransport.T_BVMS[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_BVMS_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_BVMS_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_BVMS_SeqHelper.type();
}
}
