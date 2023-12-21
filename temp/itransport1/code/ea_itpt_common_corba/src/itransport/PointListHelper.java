package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::PointList
 * <li> <b>Repository Id</b> IDL:itransport/PointList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structPoint&gt PointList;
 * </pre>
 */
public final class PointListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structPoint[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structPoint[] result;
    final int $length21 = _input.read_long();
    if($length21 != 0) {
    result = new itransport.structPoint[$length21];
    for (int $counter22 = 0; $counter22 < $length21; $counter22++) {
    result[$counter22] = itransport.structPointHelper.read(_input);
    }
    }
    else {
    result = itransport.PointListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structPoint[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter23 = 0;  $counter23 < _vis_value.length; $counter23++) {
    if (_vis_value[$counter23] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structPointHelper.write(_output, _vis_value[$counter23]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structPoint[] _vis_value) {
    any.type(itransport.PointListHelper.type());
    any.insert_Streamable(new itransport.PointListHolder(_vis_value));
  }

  public static itransport.structPoint[] extract (final org.omg.CORBA.Any any) {
    itransport.structPoint[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PointListHolder _vis_holder = new itransport.PointListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.PointListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structPointHelper.type());
          _type = _orb().create_alias_tc(id(), "PointList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PointList:1.0";
  }
  public final static itransport.structPoint[] EMPTY_LIST = {};
}
