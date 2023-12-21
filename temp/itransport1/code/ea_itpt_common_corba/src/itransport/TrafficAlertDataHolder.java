package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TrafficAlertData
 * <li> <b>Repository Id</b> IDL:itransport/TrafficAlertData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TrafficAlertData {
  ...
};
 * </pre>
 */
public final class TrafficAlertDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TrafficAlertData value;

public TrafficAlertDataHolder () {
}

public TrafficAlertDataHolder (final itransport.TrafficAlertData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TrafficAlertDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TrafficAlertDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TrafficAlertDataHelper.type();
}
}
