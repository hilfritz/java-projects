package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_kpe_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::KPETrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/KPETrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct KPETrafficMeasure {
  ...
};
 * </pre>
 */
public final class KPETrafficMeasureHolder implements org.omg.CORBA.portable.Streamable {
public itransport.KPETrafficMeasure value;

public KPETrafficMeasureHolder () {
}

public KPETrafficMeasureHolder (final itransport.KPETrafficMeasure _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.KPETrafficMeasureHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.KPETrafficMeasureHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.KPETrafficMeasureHelper.type();
}
}
