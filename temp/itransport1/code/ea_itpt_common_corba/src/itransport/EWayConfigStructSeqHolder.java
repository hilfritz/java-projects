package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EWayConfigStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/EWayConfigStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EWayConfigStruct&gt EWayConfigStructSeq;
 * </pre>
 */
public final class EWayConfigStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EWayConfigStruct[] value;

public EWayConfigStructSeqHolder () {
}

public EWayConfigStructSeqHolder (final itransport.EWayConfigStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EWayConfigStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EWayConfigStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EWayConfigStructSeqHelper.type();
}
}
