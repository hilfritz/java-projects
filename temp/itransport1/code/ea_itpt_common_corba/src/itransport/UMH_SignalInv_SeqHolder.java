package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_SignalInv_Seq
 * <li> <b>Repository Id</b> IDL:itransport/UMH_SignalInv_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.UMH_SignalInv&gt UMH_SignalInv_Seq;
 * </pre>
 */
public final class UMH_SignalInv_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UMH_SignalInv[] value;

public UMH_SignalInv_SeqHolder () {
}

public UMH_SignalInv_SeqHolder (final itransport.UMH_SignalInv[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UMH_SignalInv_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UMH_SignalInv_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UMH_SignalInv_SeqHelper.type();
}
}
