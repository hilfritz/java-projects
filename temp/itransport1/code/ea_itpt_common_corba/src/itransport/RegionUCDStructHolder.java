package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RegionUCDStruct
 * <li> <b>Repository Id</b> IDL:itransport/RegionUCDStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RegionUCDStruct {
  ...
};
 * </pre>
 */
public final class RegionUCDStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.RegionUCDStruct value;

public RegionUCDStructHolder () {
}

public RegionUCDStructHolder (final itransport.RegionUCDStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RegionUCDStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RegionUCDStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RegionUCDStructHelper.type();
}
}
