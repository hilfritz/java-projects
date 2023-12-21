package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ZoneIwUserInfoStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/ZoneIwUserInfoStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ZoneIwUserInfoStruct&gt ZoneIwUserInfoStructSeq;
 * </pre>
 */
public final class ZoneIwUserInfoStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ZoneIwUserInfoStruct[] value;

public ZoneIwUserInfoStructSeqHolder () {
}

public ZoneIwUserInfoStructSeqHolder (final itransport.ZoneIwUserInfoStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ZoneIwUserInfoStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ZoneIwUserInfoStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ZoneIwUserInfoStructSeqHelper.type();
}
}
