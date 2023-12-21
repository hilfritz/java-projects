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
public final class RoadWorkRealTimeListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structroadworkreal[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structroadworkreal[] result;
    final int $length19 = _input.read_long();
    if($length19 != 0) {
    result = new itransport.structroadworkreal[$length19];
    for (int $counter20 = 0; $counter20 < $length19; $counter20++) {
    result[$counter20] = itransport.structroadworkrealHelper.read(_input);
    }
    }
    else {
    result = itransport.RoadWorkRealTimeListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structroadworkreal[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter21 = 0;  $counter21 < _vis_value.length; $counter21++) {
    if (_vis_value[$counter21] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structroadworkrealHelper.write(_output, _vis_value[$counter21]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structroadworkreal[] _vis_value) {
    any.type(itransport.RoadWorkRealTimeListHelper.type());
    any.insert_Streamable(new itransport.RoadWorkRealTimeListHolder(_vis_value));
  }

  public static itransport.structroadworkreal[] extract (final org.omg.CORBA.Any any) {
    itransport.structroadworkreal[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.RoadWorkRealTimeListHolder _vis_holder = new itransport.RoadWorkRealTimeListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.RoadWorkRealTimeListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structroadworkrealHelper.type());
          _type = _orb().create_alias_tc(id(), "RoadWorkRealTimeList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/RoadWorkRealTimeList:1.0";
  }
  public final static itransport.structroadworkreal[] EMPTY_LIST = {};
}
