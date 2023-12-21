package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ANYSeq
 * <li> <b>Repository Id</b> IDL:itransport/ANYSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltany&gt ANYSeq;
 * </pre>
 */
public final class ANYSeqHolder implements org.omg.CORBA.portable.Streamable {
public org.omg.CORBA.Any[] value;

public ANYSeqHolder () {
}

public ANYSeqHolder (final org.omg.CORBA.Any[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ANYSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ANYSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ANYSeqHelper.type();
}
}
