package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ITSPicCodeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/ITSPicCodeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ITSPicCodeStruct&gt ITSPicCodeStructSeq;
 * </pre>
 */
public final class ITSPicCodeStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ITSPicCodeStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.ITSPicCodeStruct[] result;
    final int $length288 = _input.read_long();
    if($length288 != 0) {
    result = new itransport.ITSPicCodeStruct[$length288];
    for (int $counter289 = 0; $counter289 < $length288; $counter289++) {
    result[$counter289] = itransport.ITSPicCodeStructHelper.read(_input);
    }
    }
    else {
    result = itransport.ITSPicCodeStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ITSPicCodeStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter290 = 0;  $counter290 < _vis_value.length; $counter290++) {
    if (_vis_value[$counter290] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.ITSPicCodeStructHelper.write(_output, _vis_value[$counter290]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ITSPicCodeStruct[] _vis_value) {
    any.type(itransport.ITSPicCodeStructSeqHelper.type());
    any.insert_Streamable(new itransport.ITSPicCodeStructSeqHolder(_vis_value));
  }

  public static itransport.ITSPicCodeStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.ITSPicCodeStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ITSPicCodeStructSeqHolder _vis_holder = new itransport.ITSPicCodeStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.ITSPicCodeStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.ITSPicCodeStructHelper.type());
          _type = _orb().create_alias_tc(id(), "ITSPicCodeStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ITSPicCodeStructSeq:1.0";
  }
  public final static itransport.ITSPicCodeStruct[] EMPTY_LIST = {};
}
