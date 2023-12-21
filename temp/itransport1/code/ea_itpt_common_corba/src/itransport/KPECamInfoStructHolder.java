package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::KPECamInfoStruct
 * <li> <b>Repository Id</b> IDL:itransport/KPECamInfoStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct KPECamInfoStruct {
  ...
};
 * </pre>
 */
public final class KPECamInfoStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.KPECamInfoStruct value;

public KPECamInfoStructHolder () {
}

public KPECamInfoStructHolder (final itransport.KPECamInfoStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.KPECamInfoStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.KPECamInfoStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.KPECamInfoStructHelper.type();
}
}
