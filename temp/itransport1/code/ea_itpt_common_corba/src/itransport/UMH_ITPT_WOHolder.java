package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_ITPT_WO
 * <li> <b>Repository Id</b> IDL:itransport/UMH_ITPT_WO:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_ITPT_WO {
  ...
};
 * </pre>
 */
public final class UMH_ITPT_WOHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UMH_ITPT_WO value;

public UMH_ITPT_WOHolder () {
}

public UMH_ITPT_WOHolder (final itransport.UMH_ITPT_WO _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UMH_ITPT_WOHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UMH_ITPT_WOHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UMH_ITPT_WOHelper.type();
}
}
