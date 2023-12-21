package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RegionSMDStruct
 * <li> <b>Repository Id</b> IDL:itransport/RegionSMDStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RegionSMDStruct {
  ...
};
 * </pre>
 */
public final class RegionSMDStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.RegionSMDStruct value;

public RegionSMDStructHolder () {
}

public RegionSMDStructHolder (final itransport.RegionSMDStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RegionSMDStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RegionSMDStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RegionSMDStructHelper.type();
}
}
