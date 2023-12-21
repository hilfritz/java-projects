package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TravelTimeDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/TravelTimeDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TravelTimeData&gt TravelTimeDataSeq;
 * </pre>
 */
public final class TravelTimeDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TravelTimeData[] value;

public TravelTimeDataSeqHolder () {
}

public TravelTimeDataSeqHolder (final itransport.TravelTimeData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TravelTimeDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TravelTimeDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TravelTimeDataSeqHelper.type();
}
}
