package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SIDetStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SIDetStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SIDetStruct&gt SIDetStructSeq;
 * </pre>
 */
public final class SIDetStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SIDetStruct[] value;

public SIDetStructSeqHolder () {
}

public SIDetStructSeqHolder (final itransport.SIDetStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SIDetStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SIDetStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SIDetStructSeqHelper.type();
}
}
