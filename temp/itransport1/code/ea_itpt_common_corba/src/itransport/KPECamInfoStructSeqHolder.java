package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::KPECamInfoStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/KPECamInfoStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.KPECamInfoStruct&gt KPECamInfoStructSeq;
 * </pre>
 */
public final class KPECamInfoStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.KPECamInfoStruct[] value;

public KPECamInfoStructSeqHolder () {
}

public KPECamInfoStructSeqHolder (final itransport.KPECamInfoStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.KPECamInfoStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.KPECamInfoStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.KPECamInfoStructSeqHelper.type();
}
}
