package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::STTrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/STTrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct STTrafficMeasure {
  ...
};
 * </pre>
 */
public final class STTrafficMeasureHolder implements org.omg.CORBA.portable.Streamable {
public itransport.STTrafficMeasure value;

public STTrafficMeasureHolder () {
}

public STTrafficMeasureHolder (final itransport.STTrafficMeasure _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.STTrafficMeasureHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.STTrafficMeasureHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.STTrafficMeasureHelper.type();
}
}
