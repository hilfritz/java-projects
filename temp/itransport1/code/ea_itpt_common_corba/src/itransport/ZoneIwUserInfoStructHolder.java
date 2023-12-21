package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ZoneIwUserInfoStruct
 * <li> <b>Repository Id</b> IDL:itransport/ZoneIwUserInfoStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ZoneIwUserInfoStruct {
  ...
};
 * </pre>
 */
public final class ZoneIwUserInfoStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ZoneIwUserInfoStruct value;

public ZoneIwUserInfoStructHolder () {
}

public ZoneIwUserInfoStructHolder (final itransport.ZoneIwUserInfoStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ZoneIwUserInfoStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ZoneIwUserInfoStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ZoneIwUserInfoStructHelper.type();
}
}
