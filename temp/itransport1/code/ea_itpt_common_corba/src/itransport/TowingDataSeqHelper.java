package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TowingDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/TowingDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TowingData&gt TowingDataSeq;
 * </pre>
 */
public final class TowingDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TowingData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.TowingData[] result;
    final int $length10 = _input.read_long();
    if($length10 != 0) {
    result = new itransport.TowingData[$length10];
    for (int $counter11 = 0; $counter11 < $length10; $counter11++) {
    result[$counter11] = itransport.TowingDataHelper.read(_input);
    }
    }
    else {
    result = itransport.TowingDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TowingData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter12 = 0;  $counter12 < _vis_value.length; $counter12++) {
    if (_vis_value[$counter12] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.TowingDataHelper.write(_output, _vis_value[$counter12]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TowingData[] _vis_value) {
    any.type(itransport.TowingDataSeqHelper.type());
    any.insert_Streamable(new itransport.TowingDataSeqHolder(_vis_value));
  }

  public static itransport.TowingData[] extract (final org.omg.CORBA.Any any) {
    itransport.TowingData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TowingDataSeqHolder _vis_holder = new itransport.TowingDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.TowingDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.TowingDataHelper.type());
          _type = _orb().create_alias_tc(id(), "TowingDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TowingDataSeq:1.0";
  }
  public final static itransport.TowingData[] EMPTY_LIST = {};
}
