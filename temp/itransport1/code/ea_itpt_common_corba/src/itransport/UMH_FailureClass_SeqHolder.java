package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_FailureClass_Seq
 * <li> <b>Repository Id</b> IDL:itransport/UMH_FailureClass_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.UMH_FailureClass&gt UMH_FailureClass_Seq;
 * </pre>
 */
public final class UMH_FailureClass_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UMH_FailureClass[] value;

public UMH_FailureClass_SeqHolder () {
}

public UMH_FailureClass_SeqHolder (final itransport.UMH_FailureClass[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UMH_FailureClass_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UMH_FailureClass_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UMH_FailureClass_SeqHelper.type();
}
}
