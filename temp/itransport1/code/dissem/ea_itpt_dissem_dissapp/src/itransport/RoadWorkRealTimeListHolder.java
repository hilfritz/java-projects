package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::RoadWorkRealTimeList
 * <li> <b>Repository Id</b> IDL:itransport/RoadWorkRealTimeList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structroadworkreal&gt RoadWorkRealTimeList;
 * </pre>
 */
public final class RoadWorkRealTimeListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structroadworkreal[] value;

public RoadWorkRealTimeListHolder () {
}

public RoadWorkRealTimeListHolder (final itransport.structroadworkreal[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RoadWorkRealTimeListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RoadWorkRealTimeListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RoadWorkRealTimeListHelper.type();
}
}
