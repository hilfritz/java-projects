package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::JEyeCamInfoStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/JEyeCamInfoStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.JEyeCamInfoStruct&gt JEyeCamInfoStructSeq;
 * </pre>
 */
public final class JEyeCamInfoStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.JEyeCamInfoStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.JEyeCamInfoStruct[] result;
    final int $length177 = _input.read_long();
    if($length177 != 0) {
    result = new itransport.JEyeCamInfoStruct[$length177];
    for (int $counter178 = 0; $counter178 < $length177; $counter178++) {
    result[$counter178] = itransport.JEyeCamInfoStructHelper.read(_input);
    }
    }
    else {
    result = itransport.JEyeCamInfoStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.JEyeCamInfoStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter179 = 0;  $counter179 < _vis_value.length; $counter179++) {
    if (_vis_value[$counter179] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.JEyeCamInfoStructHelper.write(_output, _vis_value[$counter179]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.JEyeCamInfoStruct[] _vis_value) {
    any.type(itransport.JEyeCamInfoStructSeqHelper.type());
    any.insert_Streamable(new itransport.JEyeCamInfoStructSeqHolder(_vis_value));
  }

  public static itransport.JEyeCamInfoStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.JEyeCamInfoStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.JEyeCamInfoStructSeqHolder _vis_holder = new itransport.JEyeCamInfoStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.JEyeCamInfoStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.JEyeCamInfoStructHelper.type());
          _type = _orb().create_alias_tc(id(), "JEyeCamInfoStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/JEyeCamInfoStructSeq:1.0";
  }
  public final static itransport.JEyeCamInfoStruct[] EMPTY_LIST = {};
}
