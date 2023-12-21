package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutPhaseStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutPhaseStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutPhaseStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutPhaseStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteLayoutPhaseStruct value;

public SiteLayoutPhaseStructHolder () {
}

public SiteLayoutPhaseStructHolder (final itransport.SiteLayoutPhaseStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteLayoutPhaseStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteLayoutPhaseStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteLayoutPhaseStructHelper.type();
}
}
