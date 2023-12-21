package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EATravelTimeDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/ea/EATravelTimeDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ea.EATravelTimeData&gt EATravelTimeDataSeq;
 * </pre>
 */
public final class EATravelTimeDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ea.EATravelTimeData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.ea.EATravelTimeData[] result;
    final int $length6 = _input.read_long();
    if($length6 != 0) {
    result = new itransport.ea.EATravelTimeData[$length6];
    for (int $counter7 = 0; $counter7 < $length6; $counter7++) {
    result[$counter7] = itransport.ea.EATravelTimeDataHelper.read(_input);
    }
    }
    else {
    result = itransport.ea.EATravelTimeDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ea.EATravelTimeData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter8 = 0;  $counter8 < _vis_value.length; $counter8++) {
    if (_vis_value[$counter8] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.ea.EATravelTimeDataHelper.write(_output, _vis_value[$counter8]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ea.EATravelTimeData[] _vis_value) {
    any.type(itransport.ea.EATravelTimeDataSeqHelper.type());
    any.insert_Streamable(new itransport.ea.EATravelTimeDataSeqHolder(_vis_value));
  }

  public static itransport.ea.EATravelTimeData[] extract (final org.omg.CORBA.Any any) {
    itransport.ea.EATravelTimeData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ea.EATravelTimeDataSeqHolder _vis_holder = new itransport.ea.EATravelTimeDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.ea.EATravelTimeDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.ea.EATravelTimeDataHelper.type());
          _type = _orb().create_alias_tc(id(), "EATravelTimeDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ea/EATravelTimeDataSeq:1.0";
  }
  public final static itransport.ea.EATravelTimeData[] EMPTY_LIST = {};
}
