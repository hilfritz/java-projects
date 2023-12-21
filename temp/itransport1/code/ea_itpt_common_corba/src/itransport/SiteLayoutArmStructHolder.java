package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutArmStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutArmStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutArmStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutArmStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteLayoutArmStruct value;

public SiteLayoutArmStructHolder () {
}

public SiteLayoutArmStructHolder (final itransport.SiteLayoutArmStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteLayoutArmStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteLayoutArmStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteLayoutArmStructHelper.type();
}
}
