package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_kpe_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::KPEEqtStatusSeq
 * <li> <b>Repository Id</b> IDL:itransport/KPEEqtStatusSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.KPEEqtStatus&gt KPEEqtStatusSeq;
 * </pre>
 */
public final class KPEEqtStatusSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.KPEEqtStatus[] value;

public KPEEqtStatusSeqHolder () {
}

public KPEEqtStatusSeqHolder (final itransport.KPEEqtStatus[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.KPEEqtStatusSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.KPEEqtStatusSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.KPEEqtStatusSeqHelper.type();
}
}
