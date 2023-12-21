package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::IPCmdList
 * <li> <b>Repository Id</b> IDL:itransport/IPCmdList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structIPCmd&gt IPCmdList;
 * </pre>
 */
public final class IPCmdListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structIPCmd[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structIPCmd[] result;
    final int $length24 = _input.read_long();
    if($length24 != 0) {
    result = new itransport.structIPCmd[$length24];
    for (int $counter25 = 0; $counter25 < $length24; $counter25++) {
    result[$counter25] = itransport.structIPCmdHelper.read(_input);
    }
    }
    else {
    result = itransport.IPCmdListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structIPCmd[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter26 = 0;  $counter26 < _vis_value.length; $counter26++) {
    if (_vis_value[$counter26] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structIPCmdHelper.write(_output, _vis_value[$counter26]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structIPCmd[] _vis_value) {
    any.type(itransport.IPCmdListHelper.type());
    any.insert_Streamable(new itransport.IPCmdListHolder(_vis_value));
  }

  public static itransport.structIPCmd[] extract (final org.omg.CORBA.Any any) {
    itransport.structIPCmd[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IPCmdListHolder _vis_holder = new itransport.IPCmdListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IPCmdListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structIPCmdHelper.type());
          _type = _orb().create_alias_tc(id(), "IPCmdList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IPCmdList:1.0";
  }
  public final static itransport.structIPCmd[] EMPTY_LIST = {};
}
