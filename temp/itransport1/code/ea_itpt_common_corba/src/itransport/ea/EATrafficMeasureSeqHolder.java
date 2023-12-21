package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EATrafficMeasureSeq
 * <li> <b>Repository Id</b> IDL:itransport/ea/EATrafficMeasureSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ea.EATrafficMeasure&gt EATrafficMeasureSeq;
 * </pre>
 */
public final class EATrafficMeasureSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.EATrafficMeasure[] value;

public EATrafficMeasureSeqHolder () {
}

public EATrafficMeasureSeqHolder (final itransport.ea.EATrafficMeasure[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.EATrafficMeasureSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.EATrafficMeasureSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.EATrafficMeasureSeqHelper.type();
}
}
