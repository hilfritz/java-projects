package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::DetectorCountSeq
 * <li> <b>Repository Id</b> IDL:itransport/DetectorCountSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.DetectorCountStruct&gt DetectorCountSeq;
 * </pre>
 */
public final class DetectorCountSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.DetectorCountStruct[] value;

public DetectorCountSeqHolder () {
}

public DetectorCountSeqHolder (final itransport.DetectorCountStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.DetectorCountSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.DetectorCountSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.DetectorCountSeqHelper.type();
}
}
