package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_CMD_Seq
 * <li> <b>Repository Id</b> IDL:itransport/T_CMD_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.T_CMD&gt T_CMD_Seq;
 * </pre>
 */
public final class T_CMD_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_CMD[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.T_CMD[] result;
    final int $length42 = _input.read_long();
    if($length42 != 0) {
    result = new itransport.T_CMD[$length42];
    for (int $counter43 = 0; $counter43 < $length42; $counter43++) {
    result[$counter43] = itransport.T_CMDHelper.read(_input);
    }
    }
    else {
    result = itransport.T_CMD_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_CMD[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter44 = 0;  $counter44 < _vis_value.length; $counter44++) {
    if (_vis_value[$counter44] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.T_CMDHelper.write(_output, _vis_value[$counter44]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_CMD[] _vis_value) {
    any.type(itransport.T_CMD_SeqHelper.type());
    any.insert_Streamable(new itransport.T_CMD_SeqHolder(_vis_value));
  }

  public static itransport.T_CMD[] extract (final org.omg.CORBA.Any any) {
    itransport.T_CMD[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_CMD_SeqHolder _vis_holder = new itransport.T_CMD_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.T_CMD_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.T_CMDHelper.type());
          _type = _orb().create_alias_tc(id(), "T_CMD_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_CMD_Seq:1.0";
  }
  public final static itransport.T_CMD[] EMPTY_LIST = {};
}
