package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SADSSeq
 * <li> <b>Repository Id</b> IDL:itransport/SADSSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SADSStruct&gt SADSSeq;
 * </pre>
 */
public final class SADSSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SADSStruct[] value;

public SADSSeqHolder () {
}

public SADSSeqHolder (final itransport.SADSStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SADSSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SADSSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SADSSeqHelper.type();
}
}
