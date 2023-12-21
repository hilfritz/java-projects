package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/ts_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TSTrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/TSTrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TSTrafficMeasure {
  ...
};
 * </pre>
 */
public final class TSTrafficMeasureHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TSTrafficMeasure value;

public TSTrafficMeasureHolder () {
}

public TSTrafficMeasureHolder (final itransport.TSTrafficMeasure _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TSTrafficMeasureHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TSTrafficMeasureHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TSTrafficMeasureHelper.type();
}
}
