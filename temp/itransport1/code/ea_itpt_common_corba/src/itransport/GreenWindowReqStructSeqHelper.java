package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GreenWindowReqStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/GreenWindowReqStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.GreenWindowReqStruct&gt GreenWindowReqStructSeq;
 * </pre>
 */
public final class GreenWindowReqStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.GreenWindowReqStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.GreenWindowReqStruct[] result;
    final int $length9 = _input.read_long();
    if($length9 != 0) {
    result = new itransport.GreenWindowReqStruct[$length9];
    for (int $counter10 = 0; $counter10 < $length9; $counter10++) {
    result[$counter10] = itransport.GreenWindowReqStructHelper.read(_input);
    }
    }
    else {
    result = itransport.GreenWindowReqStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.GreenWindowReqStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter11 = 0;  $counter11 < _vis_value.length; $counter11++) {
    if (_vis_value[$counter11] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.GreenWindowReqStructHelper.write(_output, _vis_value[$counter11]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.GreenWindowReqStruct[] _vis_value) {
    any.type(itransport.GreenWindowReqStructSeqHelper.type());
    any.insert_Streamable(new itransport.GreenWindowReqStructSeqHolder(_vis_value));
  }

  public static itransport.GreenWindowReqStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.GreenWindowReqStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.GreenWindowReqStructSeqHolder _vis_holder = new itransport.GreenWindowReqStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.GreenWindowReqStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.GreenWindowReqStructHelper.type());
          _type = _orb().create_alias_tc(id(), "GreenWindowReqStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/GreenWindowReqStructSeq:1.0";
  }
  public final static itransport.GreenWindowReqStruct[] EMPTY_LIST = {};
}
