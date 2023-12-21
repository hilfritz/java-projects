package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SitePlan_Status
 * <li> <b>Repository Id</b> IDL:itransport/SitePlan_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SitePlan_Status {
  ...
};
 * </pre>
 */
public final class SitePlan_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SitePlan_Status value;

public SitePlan_StatusHolder () {
}

public SitePlan_StatusHolder (final itransport.SitePlan_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SitePlan_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SitePlan_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SitePlan_StatusHelper.type();
}
}
