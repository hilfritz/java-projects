package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::APCmdList
 * <li> <b>Repository Id</b> IDL:itransport/APCmdList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structAPCmd&gt APCmdList;
 * </pre>
 */
public final class APCmdListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structAPCmd[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structAPCmd[] result;
    final int $length230 = _input.read_long();
    if($length230 != 0) {
    result = new itransport.structAPCmd[$length230];
    for (int $counter231 = 0; $counter231 < $length230; $counter231++) {
    result[$counter231] = itransport.structAPCmdHelper.read(_input);
    }
    }
    else {
    result = itransport.APCmdListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structAPCmd[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter232 = 0;  $counter232 < _vis_value.length; $counter232++) {
    if (_vis_value[$counter232] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structAPCmdHelper.write(_output, _vis_value[$counter232]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structAPCmd[] _vis_value) {
    any.type(itransport.APCmdListHelper.type());
    any.insert_Streamable(new itransport.APCmdListHolder(_vis_value));
  }

  public static itransport.structAPCmd[] extract (final org.omg.CORBA.Any any) {
    itransport.structAPCmd[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.APCmdListHolder _vis_holder = new itransport.APCmdListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.APCmdListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structAPCmdHelper.type());
          _type = _orb().create_alias_tc(id(), "APCmdList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/APCmdList:1.0";
  }
  public final static itransport.structAPCmd[] EMPTY_LIST = {};
}
