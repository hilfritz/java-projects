package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RegionStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/RegionStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.RegionStruct&gt RegionStructSeq;
 * </pre>
 */
public final class RegionStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.RegionStruct[] value;

public RegionStructSeqHolder () {
}

public RegionStructSeqHolder (final itransport.RegionStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RegionStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RegionStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RegionStructSeqHelper.type();
}
}
