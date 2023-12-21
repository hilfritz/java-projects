package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LineTextDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/LineTextDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.LineTextData&gt LineTextDataSeq;
 * </pre>
 */
public final class LineTextDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.LineTextData[] value;

public LineTextDataSeqHolder () {
}

public LineTextDataSeqHolder (final itransport.LineTextData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LineTextDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LineTextDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LineTextDataSeqHelper.type();
}
}
