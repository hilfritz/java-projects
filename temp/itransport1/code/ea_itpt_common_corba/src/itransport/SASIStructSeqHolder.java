package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SASIStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SASIStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SASIStruct&gt SASIStructSeq;
 * </pre>
 */
public final class SASIStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SASIStruct[] value;

public SASIStructSeqHolder () {
}

public SASIStructSeqHolder (final itransport.SASIStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SASIStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SASIStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SASIStructSeqHelper.type();
}
}
