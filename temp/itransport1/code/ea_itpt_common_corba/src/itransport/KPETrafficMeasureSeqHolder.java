package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_kpe_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::KPETrafficMeasureSeq
 * <li> <b>Repository Id</b> IDL:itransport/KPETrafficMeasureSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.KPETrafficMeasure&gt KPETrafficMeasureSeq;
 * </pre>
 */
public final class KPETrafficMeasureSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.KPETrafficMeasure[] value;

public KPETrafficMeasureSeqHolder () {
}

public KPETrafficMeasureSeqHolder (final itransport.KPETrafficMeasure[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.KPETrafficMeasureSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.KPETrafficMeasureSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.KPETrafficMeasureSeqHelper.type();
}
}
