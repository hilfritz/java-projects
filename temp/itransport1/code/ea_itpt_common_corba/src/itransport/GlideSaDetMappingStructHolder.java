package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GlideSaDetMappingStruct
 * <li> <b>Repository Id</b> IDL:itransport/GlideSaDetMappingStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GlideSaDetMappingStruct {
  ...
};
 * </pre>
 */
public final class GlideSaDetMappingStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.GlideSaDetMappingStruct value;

public GlideSaDetMappingStructHolder () {
}

public GlideSaDetMappingStructHolder (final itransport.GlideSaDetMappingStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.GlideSaDetMappingStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.GlideSaDetMappingStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.GlideSaDetMappingStructHelper.type();
}
}
