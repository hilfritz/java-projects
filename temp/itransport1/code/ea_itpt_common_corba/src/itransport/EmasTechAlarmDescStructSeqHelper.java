package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EmasTechAlarmDescStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/EmasTechAlarmDescStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EmasTechAlarmDescStruct&gt EmasTechAlarmDescStructSeq;
 * </pre>
 */
public final class EmasTechAlarmDescStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.EmasTechAlarmDescStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.EmasTechAlarmDescStruct[] result;
    final int $length207 = _input.read_long();
    if($length207 != 0) {
    result = new itransport.EmasTechAlarmDescStruct[$length207];
    for (int $counter208 = 0; $counter208 < $length207; $counter208++) {
    result[$counter208] = itransport.EmasTechAlarmDescStructHelper.read(_input);
    }
    }
    else {
    result = itransport.EmasTechAlarmDescStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.EmasTechAlarmDescStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter209 = 0;  $counter209 < _vis_value.length; $counter209++) {
    if (_vis_value[$counter209] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.EmasTechAlarmDescStructHelper.write(_output, _vis_value[$counter209]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.EmasTechAlarmDescStruct[] _vis_value) {
    any.type(itransport.EmasTechAlarmDescStructSeqHelper.type());
    any.insert_Streamable(new itransport.EmasTechAlarmDescStructSeqHolder(_vis_value));
  }

  public static itransport.EmasTechAlarmDescStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.EmasTechAlarmDescStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.EmasTechAlarmDescStructSeqHolder _vis_holder = new itransport.EmasTechAlarmDescStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.EmasTechAlarmDescStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.EmasTechAlarmDescStructHelper.type());
          _type = _orb().create_alias_tc(id(), "EmasTechAlarmDescStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/EmasTechAlarmDescStructSeq:1.0";
  }
  public final static itransport.EmasTechAlarmDescStruct[] EMPTY_LIST = {};
}
