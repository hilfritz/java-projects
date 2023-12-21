package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::shortSeq
 * <li> <b>Repository Id</b> IDL:itransport/shortSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltshort&gt shortSeq;
 * </pre>
 */
public final class shortSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static short[] read (final org.omg.CORBA.portable.InputStream _input) {
    short[] result;
    final int $length6 = _input.read_long();
    if($length6 != 0) {
    result = new short[$length6];
    _input.read_short_array(result, 0, $length6);
    }
    else {
    result = itransport.shortSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final short[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    _output.write_short_array(_vis_value, 0, _vis_value.length);
  }

  public static void insert (final org.omg.CORBA.Any any, final short[] _vis_value) {
    any.type(itransport.shortSeqHelper.type());
    any.insert_Streamable(new itransport.shortSeqHolder(_vis_value));
  }

  public static short[] extract (final org.omg.CORBA.Any any) {
    short[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.shortSeqHolder _vis_holder = new itransport.shortSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.shortSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short));
          _type = _orb().create_alias_tc(id(), "shortSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/shortSeq:1.0";
  }
  public final static short[] EMPTY_LIST = {};
}
