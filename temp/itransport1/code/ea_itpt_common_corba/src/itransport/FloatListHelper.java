package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::FloatList
 * <li> <b>Repository Id</b> IDL:itransport/FloatList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltfloat&gt FloatList;
 * </pre>
 */
public final class FloatListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static float[] read (final org.omg.CORBA.portable.InputStream _input) {
    float[] result;
    final int $length39 = _input.read_long();
    if($length39 != 0) {
    result = new float[$length39];
    _input.read_float_array(result, 0, $length39);
    }
    else {
    result = itransport.FloatListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final float[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    _output.write_float_array(_vis_value, 0, _vis_value.length);
  }

  public static void insert (final org.omg.CORBA.Any any, final float[] _vis_value) {
    any.type(itransport.FloatListHelper.type());
    any.insert_Streamable(new itransport.FloatListHolder(_vis_value));
  }

  public static float[] extract (final org.omg.CORBA.Any any) {
    float[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.FloatListHolder _vis_holder = new itransport.FloatListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.FloatListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float));
          _type = _orb().create_alias_tc(id(), "FloatList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/FloatList:1.0";
  }
  public final static float[] EMPTY_LIST = {};
}
