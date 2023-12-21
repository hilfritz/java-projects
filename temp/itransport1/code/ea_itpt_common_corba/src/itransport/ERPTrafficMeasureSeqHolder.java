package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/erp_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ERPTrafficMeasureSeq
 * <li> <b>Repository Id</b> IDL:itransport/ERPTrafficMeasureSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ERPTrafficMeasure&gt ERPTrafficMeasureSeq;
 * </pre>
 */
public final class ERPTrafficMeasureSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ERPTrafficMeasure[] value;

public ERPTrafficMeasureSeqHolder () {
}

public ERPTrafficMeasureSeqHolder (final itransport.ERPTrafficMeasure[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ERPTrafficMeasureSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ERPTrafficMeasureSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ERPTrafficMeasureSeqHelper.type();
}
}
