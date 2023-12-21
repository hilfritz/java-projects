package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ZoneStruct
 * <li> <b>Repository Id</b> IDL:itransport/ZoneStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ZoneStruct {
  ...
};
 * </pre>
 */
public final class ZoneStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ZoneStruct value;

public ZoneStructHolder () {
}

public ZoneStructHolder (final itransport.ZoneStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ZoneStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ZoneStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ZoneStructHelper.type();
}
}
