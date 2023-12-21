package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::TravelTimeList
 * <li> <b>Repository Id</b> IDL:itransport/TravelTimeList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structTravelTime&gt TravelTimeList;
 * </pre>
 */
public final class TravelTimeListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structTravelTime[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structTravelTime[] result;
    final int $length30 = _input.read_long();
    if($length30 != 0) {
    result = new itransport.structTravelTime[$length30];
    for (int $counter31 = 0; $counter31 < $length30; $counter31++) {
    result[$counter31] = itransport.structTravelTimeHelper.read(_input);
    }
    }
    else {
    result = itransport.TravelTimeListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structTravelTime[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter32 = 0;  $counter32 < _vis_value.length; $counter32++) {
    if (_vis_value[$counter32] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structTravelTimeHelper.write(_output, _vis_value[$counter32]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structTravelTime[] _vis_value) {
    any.type(itransport.TravelTimeListHelper.type());
    any.insert_Streamable(new itransport.TravelTimeListHolder(_vis_value));
  }

  public static itransport.structTravelTime[] extract (final org.omg.CORBA.Any any) {
    itransport.structTravelTime[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TravelTimeListHolder _vis_holder = new itransport.TravelTimeListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.TravelTimeListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structTravelTimeHelper.type());
          _type = _orb().create_alias_tc(id(), "TravelTimeList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TravelTimeList:1.0";
  }
  public final static itransport.structTravelTime[] EMPTY_LIST = {};
}
