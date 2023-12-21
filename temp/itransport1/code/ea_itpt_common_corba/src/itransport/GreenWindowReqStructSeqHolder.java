package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GreenWindowReqStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/GreenWindowReqStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.GreenWindowReqStruct&gt GreenWindowReqStructSeq;
 * </pre>
 */
public final class GreenWindowReqStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.GreenWindowReqStruct[] value;

public GreenWindowReqStructSeqHolder () {
}

public GreenWindowReqStructSeqHolder (final itransport.GreenWindowReqStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.GreenWindowReqStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.GreenWindowReqStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.GreenWindowReqStructSeqHelper.type();
}
}
