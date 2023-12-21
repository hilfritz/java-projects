package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::WordSeq
 * <li> <b>Repository Id</b> IDL:itransport/WordSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltunsigned short&gt WordSeq;
 * </pre>
 */
public final class WordSeqHolder implements org.omg.CORBA.portable.Streamable {
public short[] value;

public WordSeqHolder () {
}

public WordSeqHolder (final short[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.WordSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.WordSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.WordSeqHelper.type();
}
}
