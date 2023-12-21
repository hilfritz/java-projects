package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RegionStruct
 * <li> <b>Repository Id</b> IDL:itransport/RegionStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RegionStruct {
  ...
};
 * </pre>
 */
public final class RegionStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.RegionStruct value;

public RegionStructHolder () {
}

public RegionStructHolder (final itransport.RegionStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RegionStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RegionStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RegionStructHelper.type();
}
}
