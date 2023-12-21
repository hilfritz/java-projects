package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EMASTrafficMeasureSeq
 * <li> <b>Repository Id</b> IDL:itransport/EMASTrafficMeasureSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EMASTrafficMeasure&gt EMASTrafficMeasureSeq;
 * </pre>
 */
public final class EMASTrafficMeasureSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EMASTrafficMeasure[] value;

public EMASTrafficMeasureSeqHolder () {
}

public EMASTrafficMeasureSeqHolder (final itransport.EMASTrafficMeasure[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EMASTrafficMeasureSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EMASTrafficMeasureSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EMASTrafficMeasureSeqHelper.type();
}
}
