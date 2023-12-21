package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PPCmdDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/PPCmdDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.PPCmdData&gt PPCmdDataSeq;
 * </pre>
 */
public final class PPCmdDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PPCmdData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.PPCmdData[] result;
    final int $length26 = _input.read_long();
    if($length26 != 0) {
    result = new itransport.PPCmdData[$length26];
    for (int $counter27 = 0; $counter27 < $length26; $counter27++) {
    result[$counter27] = itransport.PPCmdDataHelper.read(_input);
    }
    }
    else {
    result = itransport.PPCmdDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PPCmdData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter28 = 0;  $counter28 < _vis_value.length; $counter28++) {
    if (_vis_value[$counter28] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.PPCmdDataHelper.write(_output, _vis_value[$counter28]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PPCmdData[] _vis_value) {
    any.type(itransport.PPCmdDataSeqHelper.type());
    any.insert_Streamable(new itransport.PPCmdDataSeqHolder(_vis_value));
  }

  public static itransport.PPCmdData[] extract (final org.omg.CORBA.Any any) {
    itransport.PPCmdData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PPCmdDataSeqHolder _vis_holder = new itransport.PPCmdDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.PPCmdDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.PPCmdDataHelper.type());
          _type = _orb().create_alias_tc(id(), "PPCmdDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PPCmdDataSeq:1.0";
  }
  public final static itransport.PPCmdData[] EMPTY_LIST = {};
}
