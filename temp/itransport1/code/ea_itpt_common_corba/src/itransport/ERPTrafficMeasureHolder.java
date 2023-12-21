package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/erp_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ERPTrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/ERPTrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ERPTrafficMeasure {
  ...
};
 * </pre>
 */
public final class ERPTrafficMeasureHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ERPTrafficMeasure value;

public ERPTrafficMeasureHolder () {
}

public ERPTrafficMeasureHolder (final itransport.ERPTrafficMeasure _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ERPTrafficMeasureHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ERPTrafficMeasureHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ERPTrafficMeasureHelper.type();
}
}
