package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_WO_Priority_Seq
 * <li> <b>Repository Id</b> IDL:itransport/UMH_WO_Priority_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.UMH_WO_Priority&gt UMH_WO_Priority_Seq;
 * </pre>
 */
public final class UMH_WO_Priority_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UMH_WO_Priority[] value;

public UMH_WO_Priority_SeqHolder () {
}

public UMH_WO_Priority_SeqHolder (final itransport.UMH_WO_Priority[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UMH_WO_Priority_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UMH_WO_Priority_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UMH_WO_Priority_SeqHelper.type();
}
}
