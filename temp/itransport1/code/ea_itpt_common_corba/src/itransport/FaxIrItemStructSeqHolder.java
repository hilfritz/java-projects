package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FaxIrItemStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/FaxIrItemStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.FaxIrItemStruct&gt FaxIrItemStructSeq;
 * </pre>
 */
public final class FaxIrItemStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.FaxIrItemStruct[] value;

public FaxIrItemStructSeqHolder () {
}

public FaxIrItemStructSeqHolder (final itransport.FaxIrItemStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.FaxIrItemStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.FaxIrItemStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.FaxIrItemStructSeqHelper.type();
}
}
