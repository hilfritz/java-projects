package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EATrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/ea/EATrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EATrafficMeasure {
  ...
};
 * </pre>
 */
public final class EATrafficMeasureHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.EATrafficMeasure value;

public EATrafficMeasureHolder () {
}

public EATrafficMeasureHolder (final itransport.ea.EATrafficMeasure _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.EATrafficMeasureHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.EATrafficMeasureHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.EATrafficMeasureHelper.type();
}
}
