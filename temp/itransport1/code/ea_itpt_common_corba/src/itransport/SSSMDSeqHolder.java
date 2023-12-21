package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SSSMDSeq
 * <li> <b>Repository Id</b> IDL:itransport/SSSMDSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SSSMDStruct&gt SSSMDSeq;
 * </pre>
 */
public final class SSSMDSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SSSMDStruct[] value;

public SSSMDSeqHolder () {
}

public SSSMDSeqHolder (final itransport.SSSMDStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SSSMDSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SSSMDSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SSSMDSeqHelper.type();
}
}
