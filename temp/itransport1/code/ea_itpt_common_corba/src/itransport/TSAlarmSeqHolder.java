package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/ts_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TSAlarmSeq
 * <li> <b>Repository Id</b> IDL:itransport/TSAlarmSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TS_Alarm&gt TSAlarmSeq;
 * </pre>
 */
public final class TSAlarmSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TS_Alarm[] value;

public TSAlarmSeqHolder () {
}

public TSAlarmSeqHolder (final itransport.TS_Alarm[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TSAlarmSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TSAlarmSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TSAlarmSeqHelper.type();
}
}
