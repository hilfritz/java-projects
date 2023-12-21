package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TrafficMeasureDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/TrafficMeasureDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TrafficMeasureData&gt TrafficMeasureDataSeq;
 * </pre>
 */
public final class TrafficMeasureDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TrafficMeasureData[] value;

public TrafficMeasureDataSeqHolder () {
}

public TrafficMeasureDataSeqHolder (final itransport.TrafficMeasureData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TrafficMeasureDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TrafficMeasureDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TrafficMeasureDataSeqHelper.type();
}
}
