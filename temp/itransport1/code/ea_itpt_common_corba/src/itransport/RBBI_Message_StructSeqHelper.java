package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RBBI_Message_StructSeq
 * <li> <b>Repository Id</b> IDL:itransport/RBBI_Message_StructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.RBBI_Message_Struct&gt RBBI_Message_StructSeq;
 * </pre>
 */
public final class RBBI_Message_StructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.RBBI_Message_Struct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.RBBI_Message_Struct[] result;
    final int $length294 = _input.read_long();
    if($length294 != 0) {
    result = new itransport.RBBI_Message_Struct[$length294];
    for (int $counter295 = 0; $counter295 < $length294; $counter295++) {
    result[$counter295] = itransport.RBBI_Message_StructHelper.read(_input);
    }
    }
    else {
    result = itransport.RBBI_Message_StructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.RBBI_Message_Struct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter296 = 0;  $counter296 < _vis_value.length; $counter296++) {
    if (_vis_value[$counter296] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.RBBI_Message_StructHelper.write(_output, _vis_value[$counter296]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.RBBI_Message_Struct[] _vis_value) {
    any.type(itransport.RBBI_Message_StructSeqHelper.type());
    any.insert_Streamable(new itransport.RBBI_Message_StructSeqHolder(_vis_value));
  }

  public static itransport.RBBI_Message_Struct[] extract (final org.omg.CORBA.Any any) {
    itransport.RBBI_Message_Struct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.RBBI_Message_StructSeqHolder _vis_holder = new itransport.RBBI_Message_StructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.RBBI_Message_StructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.RBBI_Message_StructHelper.type());
          _type = _orb().create_alias_tc(id(), "RBBI_Message_StructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/RBBI_Message_StructSeq:1.0";
  }
  public final static itransport.RBBI_Message_Struct[] EMPTY_LIST = {};
}
