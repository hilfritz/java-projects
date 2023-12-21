package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SMStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SMStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SMStruct&gt SMStructSeq;
 * </pre>
 */
public final class SMStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SMStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SMStruct[] result;
    final int $length131 = _input.read_long();
    if($length131 != 0) {
    result = new itransport.SMStruct[$length131];
    for (int $counter132 = 0; $counter132 < $length131; $counter132++) {
    result[$counter132] = itransport.SMStructHelper.read(_input);
    }
    }
    else {
    result = itransport.SMStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SMStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter133 = 0;  $counter133 < _vis_value.length; $counter133++) {
    if (_vis_value[$counter133] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SMStructHelper.write(_output, _vis_value[$counter133]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SMStruct[] _vis_value) {
    any.type(itransport.SMStructSeqHelper.type());
    any.insert_Streamable(new itransport.SMStructSeqHolder(_vis_value));
  }

  public static itransport.SMStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.SMStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SMStructSeqHolder _vis_holder = new itransport.SMStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SMStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SMStructHelper.type());
          _type = _orb().create_alias_tc(id(), "SMStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SMStructSeq:1.0";
  }
  public final static itransport.SMStruct[] EMPTY_LIST = {};
}
