package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ITPT_UMH_GLAlarmClose_List
 * <li> <b>Repository Id</b> IDL:itransport/ITPT_UMH_GLAlarmClose_List:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ITPT_UMH_GLAlarmClose&gt ITPT_UMH_GLAlarmClose_List;
 * </pre>
 */
public final class ITPT_UMH_GLAlarmClose_ListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ITPT_UMH_GLAlarmClose[] value;

public ITPT_UMH_GLAlarmClose_ListHolder () {
}

public ITPT_UMH_GLAlarmClose_ListHolder (final itransport.ITPT_UMH_GLAlarmClose[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ITPT_UMH_GLAlarmClose_ListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ITPT_UMH_GLAlarmClose_ListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ITPT_UMH_GLAlarmClose_ListHelper.type();
}
}
