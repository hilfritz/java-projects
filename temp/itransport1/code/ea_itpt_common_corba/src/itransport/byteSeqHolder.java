package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::byteSeq
 * <li> <b>Repository Id</b> IDL:itransport/byteSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltoctet&gt byteSeq;
 * </pre>
 */
public final class byteSeqHolder implements org.omg.CORBA.portable.Streamable {
public byte[] value;

public byteSeqHolder () {
}

public byteSeqHolder (final byte[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.byteSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.byteSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.byteSeqHelper.type();
}
}
