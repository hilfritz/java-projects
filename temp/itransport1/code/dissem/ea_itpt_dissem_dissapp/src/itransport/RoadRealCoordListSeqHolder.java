package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::RoadRealCoordListSeq
 * <li> <b>Repository Id</b> IDL:itransport/RoadRealCoordListSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structroadworkrealcoord&gt RoadRealCoordListSeq;
 * </pre>
 */
public final class RoadRealCoordListSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structroadworkrealcoord[] value;

public RoadRealCoordListSeqHolder () {
}

public RoadRealCoordListSeqHolder (final itransport.structroadworkrealcoord[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RoadRealCoordListSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RoadRealCoordListSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RoadRealCoordListSeqHelper.type();
}
}
