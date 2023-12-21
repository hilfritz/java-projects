package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EMASEqtStatusStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/EMASEqtStatusStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EMASEqtStatusStruct&gt EMASEqtStatusStructSeq;
 * </pre>
 */
public final class EMASEqtStatusStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EMASEqtStatusStruct[] value;

public EMASEqtStatusStructSeqHolder () {
}

public EMASEqtStatusStructSeqHolder (final itransport.EMASEqtStatusStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EMASEqtStatusStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EMASEqtStatusStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EMASEqtStatusStructSeqHelper.type();
}
}
