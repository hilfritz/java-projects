package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GlideSiteStruct
 * <li> <b>Repository Id</b> IDL:itransport/GlideSiteStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GlideSiteStruct {
  ...
};
 * </pre>
 */
public final class GlideSiteStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.GlideSiteStruct value;

public GlideSiteStructHolder () {
}

public GlideSiteStructHolder (final itransport.GlideSiteStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.GlideSiteStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.GlideSiteStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.GlideSiteStructHelper.type();
}
}
