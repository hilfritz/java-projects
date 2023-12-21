package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_ITPT_WO_List
 * <li> <b>Repository Id</b> IDL:itransport/UMH_ITPT_WO_List:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.UMH_ITPT_WO&gt UMH_ITPT_WO_List;
 * </pre>
 */
public final class UMH_ITPT_WO_ListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UMH_ITPT_WO[] value;

public UMH_ITPT_WO_ListHolder () {
}

public UMH_ITPT_WO_ListHolder (final itransport.UMH_ITPT_WO[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UMH_ITPT_WO_ListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UMH_ITPT_WO_ListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UMH_ITPT_WO_ListHelper.type();
}
}
