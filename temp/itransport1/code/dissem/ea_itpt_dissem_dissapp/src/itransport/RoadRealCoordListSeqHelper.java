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
public final class RoadRealCoordListSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structroadworkrealcoord[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structroadworkrealcoord[] result;
    final int $length14 = _input.read_long();
    if($length14 != 0) {
    result = new itransport.structroadworkrealcoord[$length14];
    for (int $counter15 = 0; $counter15 < $length14; $counter15++) {
    result[$counter15] = itransport.structroadworkrealcoordHelper.read(_input);
    }
    }
    else {
    result = itransport.RoadRealCoordListSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structroadworkrealcoord[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter16 = 0;  $counter16 < _vis_value.length; $counter16++) {
    if (_vis_value[$counter16] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structroadworkrealcoordHelper.write(_output, _vis_value[$counter16]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structroadworkrealcoord[] _vis_value) {
    any.type(itransport.RoadRealCoordListSeqHelper.type());
    any.insert_Streamable(new itransport.RoadRealCoordListSeqHolder(_vis_value));
  }

  public static itransport.structroadworkrealcoord[] extract (final org.omg.CORBA.Any any) {
    itransport.structroadworkrealcoord[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.RoadRealCoordListSeqHolder _vis_holder = new itransport.RoadRealCoordListSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.RoadRealCoordListSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structroadworkrealcoordHelper.type());
          _type = _orb().create_alias_tc(id(), "RoadRealCoordListSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/RoadRealCoordListSeq:1.0";
  }
  public final static itransport.structroadworkrealcoord[] EMPTY_LIST = {};
}
