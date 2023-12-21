package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LOSDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/LOSDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.LOSData&gt LOSDataSeq;
 * </pre>
 */
public final class LOSDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.LOSData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.LOSData[] result;
    final int $length97 = _input.read_long();
    if($length97 != 0) {
    result = new itransport.LOSData[$length97];
    for (int $counter98 = 0; $counter98 < $length97; $counter98++) {
    result[$counter98] = itransport.LOSDataHelper.read(_input);
    }
    }
    else {
    result = itransport.LOSDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.LOSData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter99 = 0;  $counter99 < _vis_value.length; $counter99++) {
    if (_vis_value[$counter99] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.LOSDataHelper.write(_output, _vis_value[$counter99]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.LOSData[] _vis_value) {
    any.type(itransport.LOSDataSeqHelper.type());
    any.insert_Streamable(new itransport.LOSDataSeqHolder(_vis_value));
  }

  public static itransport.LOSData[] extract (final org.omg.CORBA.Any any) {
    itransport.LOSData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.LOSDataSeqHolder _vis_holder = new itransport.LOSDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.LOSDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.LOSDataHelper.type());
          _type = _orb().create_alias_tc(id(), "LOSDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/LOSDataSeq:1.0";
  }
  public final static itransport.LOSData[] EMPTY_LIST = {};
}
