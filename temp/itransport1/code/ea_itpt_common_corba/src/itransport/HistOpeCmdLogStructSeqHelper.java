package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistOpeCmdLogStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/HistOpeCmdLogStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.HistOpeCmdLogStruct&gt HistOpeCmdLogStructSeq;
 * </pre>
 */
public final class HistOpeCmdLogStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.HistOpeCmdLogStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.HistOpeCmdLogStruct[] result;
    final int $length192 = _input.read_long();
    if($length192 != 0) {
    result = new itransport.HistOpeCmdLogStruct[$length192];
    for (int $counter193 = 0; $counter193 < $length192; $counter193++) {
    result[$counter193] = itransport.HistOpeCmdLogStructHelper.read(_input);
    }
    }
    else {
    result = itransport.HistOpeCmdLogStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.HistOpeCmdLogStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter194 = 0;  $counter194 < _vis_value.length; $counter194++) {
    if (_vis_value[$counter194] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.HistOpeCmdLogStructHelper.write(_output, _vis_value[$counter194]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.HistOpeCmdLogStruct[] _vis_value) {
    any.type(itransport.HistOpeCmdLogStructSeqHelper.type());
    any.insert_Streamable(new itransport.HistOpeCmdLogStructSeqHolder(_vis_value));
  }

  public static itransport.HistOpeCmdLogStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.HistOpeCmdLogStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.HistOpeCmdLogStructSeqHolder _vis_holder = new itransport.HistOpeCmdLogStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.HistOpeCmdLogStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.HistOpeCmdLogStructHelper.type());
          _type = _orb().create_alias_tc(id(), "HistOpeCmdLogStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/HistOpeCmdLogStructSeq:1.0";
  }
  public final static itransport.HistOpeCmdLogStruct[] EMPTY_LIST = {};
}
