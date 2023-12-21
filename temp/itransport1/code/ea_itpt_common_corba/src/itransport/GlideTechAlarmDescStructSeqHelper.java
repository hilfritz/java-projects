package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GlideTechAlarmDescStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/GlideTechAlarmDescStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.GlideTechAlarmDescStruct&gt GlideTechAlarmDescStructSeq;
 * </pre>
 */
public final class GlideTechAlarmDescStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.GlideTechAlarmDescStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.GlideTechAlarmDescStruct[] result;
    final int $length210 = _input.read_long();
    if($length210 != 0) {
    result = new itransport.GlideTechAlarmDescStruct[$length210];
    for (int $counter211 = 0; $counter211 < $length210; $counter211++) {
    result[$counter211] = itransport.GlideTechAlarmDescStructHelper.read(_input);
    }
    }
    else {
    result = itransport.GlideTechAlarmDescStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.GlideTechAlarmDescStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter212 = 0;  $counter212 < _vis_value.length; $counter212++) {
    if (_vis_value[$counter212] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.GlideTechAlarmDescStructHelper.write(_output, _vis_value[$counter212]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.GlideTechAlarmDescStruct[] _vis_value) {
    any.type(itransport.GlideTechAlarmDescStructSeqHelper.type());
    any.insert_Streamable(new itransport.GlideTechAlarmDescStructSeqHolder(_vis_value));
  }

  public static itransport.GlideTechAlarmDescStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.GlideTechAlarmDescStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.GlideTechAlarmDescStructSeqHolder _vis_holder = new itransport.GlideTechAlarmDescStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.GlideTechAlarmDescStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.GlideTechAlarmDescStructHelper.type());
          _type = _orb().create_alias_tc(id(), "GlideTechAlarmDescStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/GlideTechAlarmDescStructSeq:1.0";
  }
  public final static itransport.GlideTechAlarmDescStruct[] EMPTY_LIST = {};
}
