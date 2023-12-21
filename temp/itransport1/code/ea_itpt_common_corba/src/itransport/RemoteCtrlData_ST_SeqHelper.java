package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RemoteCtrlData_ST_Seq
 * <li> <b>Repository Id</b> IDL:itransport/RemoteCtrlData_ST_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.RemoteCtrlData_ST&gt RemoteCtrlData_ST_Seq;
 * </pre>
 */
public final class RemoteCtrlData_ST_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.RemoteCtrlData_ST[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.RemoteCtrlData_ST[] result;
    final int $length15 = _input.read_long();
    if($length15 != 0) {
    result = new itransport.RemoteCtrlData_ST[$length15];
    for (int $counter16 = 0; $counter16 < $length15; $counter16++) {
    result[$counter16] = itransport.RemoteCtrlData_STHelper.read(_input);
    }
    }
    else {
    result = itransport.RemoteCtrlData_ST_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.RemoteCtrlData_ST[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter17 = 0;  $counter17 < _vis_value.length; $counter17++) {
    if (_vis_value[$counter17] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.RemoteCtrlData_STHelper.write(_output, _vis_value[$counter17]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.RemoteCtrlData_ST[] _vis_value) {
    any.type(itransport.RemoteCtrlData_ST_SeqHelper.type());
    any.insert_Streamable(new itransport.RemoteCtrlData_ST_SeqHolder(_vis_value));
  }

  public static itransport.RemoteCtrlData_ST[] extract (final org.omg.CORBA.Any any) {
    itransport.RemoteCtrlData_ST[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.RemoteCtrlData_ST_SeqHolder _vis_holder = new itransport.RemoteCtrlData_ST_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.RemoteCtrlData_ST_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.RemoteCtrlData_STHelper.type());
          _type = _orb().create_alias_tc(id(), "RemoteCtrlData_ST_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/RemoteCtrlData_ST_Seq:1.0";
  }
  public final static itransport.RemoteCtrlData_ST[] EMPTY_LIST = {};
}
