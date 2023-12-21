package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EaTechAlarmDescStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/ea/EaTechAlarmDescStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ea.EaTechAlarmDescStruct&gt EaTechAlarmDescStructSeq;
 * </pre>
 */
public final class EaTechAlarmDescStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ea.EaTechAlarmDescStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.ea.EaTechAlarmDescStruct[] result;
    final int $length18 = _input.read_long();
    if($length18 != 0) {
    result = new itransport.ea.EaTechAlarmDescStruct[$length18];
    for (int $counter19 = 0; $counter19 < $length18; $counter19++) {
    result[$counter19] = itransport.ea.EaTechAlarmDescStructHelper.read(_input);
    }
    }
    else {
    result = itransport.ea.EaTechAlarmDescStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ea.EaTechAlarmDescStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter20 = 0;  $counter20 < _vis_value.length; $counter20++) {
    if (_vis_value[$counter20] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.ea.EaTechAlarmDescStructHelper.write(_output, _vis_value[$counter20]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ea.EaTechAlarmDescStruct[] _vis_value) {
    any.type(itransport.ea.EaTechAlarmDescStructSeqHelper.type());
    any.insert_Streamable(new itransport.ea.EaTechAlarmDescStructSeqHolder(_vis_value));
  }

  public static itransport.ea.EaTechAlarmDescStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.ea.EaTechAlarmDescStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ea.EaTechAlarmDescStructSeqHolder _vis_holder = new itransport.ea.EaTechAlarmDescStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.ea.EaTechAlarmDescStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.ea.EaTechAlarmDescStructHelper.type());
          _type = _orb().create_alias_tc(id(), "EaTechAlarmDescStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ea/EaTechAlarmDescStructSeq:1.0";
  }
  public final static itransport.ea.EaTechAlarmDescStruct[] EMPTY_LIST = {};
}
