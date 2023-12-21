package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ZoneStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/ZoneStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ZoneStruct&gt ZoneStructSeq;
 * </pre>
 */
public final class ZoneStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ZoneStruct[] value;

public ZoneStructSeqHolder () {
}

public ZoneStructSeqHolder (final itransport.ZoneStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ZoneStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ZoneStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ZoneStructSeqHelper.type();
}
}
