package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GreenWindowReqStruct
 * <li> <b>Repository Id</b> IDL:itransport/GreenWindowReqStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GreenWindowReqStruct {
  ...
};
 * </pre>
 */
public final class GreenWindowReqStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.GreenWindowReqStruct value;

public GreenWindowReqStructHolder () {
}

public GreenWindowReqStructHolder (final itransport.GreenWindowReqStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.GreenWindowReqStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.GreenWindowReqStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.GreenWindowReqStructHelper.type();
}
}
