package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::shortSeq
 * <li> <b>Repository Id</b> IDL:itransport/shortSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltshort&gt shortSeq;
 * </pre>
 */
public final class shortSeqHolder implements org.omg.CORBA.portable.Streamable {
public short[] value;

public shortSeqHolder () {
}

public shortSeqHolder (final short[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.shortSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.shortSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.shortSeqHelper.type();
}
}
