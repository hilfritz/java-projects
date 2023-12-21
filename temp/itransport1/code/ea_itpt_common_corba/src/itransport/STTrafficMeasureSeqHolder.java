package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::STTrafficMeasureSeq
 * <li> <b>Repository Id</b> IDL:itransport/STTrafficMeasureSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.STTrafficMeasure&gt STTrafficMeasureSeq;
 * </pre>
 */
public final class STTrafficMeasureSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.STTrafficMeasure[] value;

public STTrafficMeasureSeqHolder () {
}

public STTrafficMeasureSeqHolder (final itransport.STTrafficMeasure[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.STTrafficMeasureSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.STTrafficMeasureSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.STTrafficMeasureSeqHelper.type();
}
}
