package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::DetectorCountStruct
 * <li> <b>Repository Id</b> IDL:itransport/DetectorCountStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DetectorCountStruct {
  ...
};
 * </pre>
 */
public final class DetectorCountStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.DetectorCountStruct value;

public DetectorCountStructHolder () {
}

public DetectorCountStructHolder (final itransport.DetectorCountStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.DetectorCountStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.DetectorCountStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.DetectorCountStructHelper.type();
}
}
