package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/ts_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TSTrafficMeasureSeq
 * <li> <b>Repository Id</b> IDL:itransport/TSTrafficMeasureSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TSTrafficMeasure&gt TSTrafficMeasureSeq;
 * </pre>
 */
public final class TSTrafficMeasureSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TSTrafficMeasure[] value;

public TSTrafficMeasureSeqHolder () {
}

public TSTrafficMeasureSeqHolder (final itransport.TSTrafficMeasure[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TSTrafficMeasureSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TSTrafficMeasureSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TSTrafficMeasureSeqHelper.type();
}
}
