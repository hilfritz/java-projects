package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LockListStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/LockListStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.LockListStruct&gt LockListStructSeq;
 * </pre>
 */
public final class LockListStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.LockListStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.LockListStruct[] result;
    final int $length171 = _input.read_long();
    if($length171 != 0) {
    result = new itransport.LockListStruct[$length171];
    for (int $counter172 = 0; $counter172 < $length171; $counter172++) {
    result[$counter172] = itransport.LockListStructHelper.read(_input);
    }
    }
    else {
    result = itransport.LockListStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.LockListStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter173 = 0;  $counter173 < _vis_value.length; $counter173++) {
    if (_vis_value[$counter173] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.LockListStructHelper.write(_output, _vis_value[$counter173]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.LockListStruct[] _vis_value) {
    any.type(itransport.LockListStructSeqHelper.type());
    any.insert_Streamable(new itransport.LockListStructSeqHolder(_vis_value));
  }

  public static itransport.LockListStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.LockListStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.LockListStructSeqHolder _vis_holder = new itransport.LockListStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.LockListStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.LockListStructHelper.type());
          _type = _orb().create_alias_tc(id(), "LockListStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/LockListStructSeq:1.0";
  }
  public final static itransport.LockListStruct[] EMPTY_LIST = {};
}
