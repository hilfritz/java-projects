package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TrafficAlertDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/TrafficAlertDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TrafficAlertData&gt TrafficAlertDataSeq;
 * </pre>
 */
public final class TrafficAlertDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TrafficAlertData[] value;

public TrafficAlertDataSeqHolder () {
}

public TrafficAlertDataSeqHolder (final itransport.TrafficAlertData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TrafficAlertDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TrafficAlertDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TrafficAlertDataSeqHelper.type();
}
}
