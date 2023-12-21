package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/je1_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::JE1TrafficMeasureSeq
 * <li> <b>Repository Id</b> IDL:itransport/JE1TrafficMeasureSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.JE1TrafficMeasure&gt JE1TrafficMeasureSeq;
 * </pre>
 */
public final class JE1TrafficMeasureSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.JE1TrafficMeasure[] value;

public JE1TrafficMeasureSeqHolder () {
}

public JE1TrafficMeasureSeqHolder (final itransport.JE1TrafficMeasure[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.JE1TrafficMeasureSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.JE1TrafficMeasureSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.JE1TrafficMeasureSeqHelper.type();
}
}
