package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_WO_Priority_Seq
 * <li> <b>Repository Id</b> IDL:itransport/UMH_WO_Priority_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.UMH_WO_Priority&gt UMH_WO_Priority_Seq;
 * </pre>
 */
public final class UMH_WO_Priority_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UMH_WO_Priority[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.UMH_WO_Priority[] result;
    final int $length262 = _input.read_long();
    if($length262 != 0) {
    result = new itransport.UMH_WO_Priority[$length262];
    for (int $counter263 = 0; $counter263 < $length262; $counter263++) {
    result[$counter263] = itransport.UMH_WO_PriorityHelper.read(_input);
    }
    }
    else {
    result = itransport.UMH_WO_Priority_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UMH_WO_Priority[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter264 = 0;  $counter264 < _vis_value.length; $counter264++) {
    if (_vis_value[$counter264] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.UMH_WO_PriorityHelper.write(_output, _vis_value[$counter264]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UMH_WO_Priority[] _vis_value) {
    any.type(itransport.UMH_WO_Priority_SeqHelper.type());
    any.insert_Streamable(new itransport.UMH_WO_Priority_SeqHolder(_vis_value));
  }

  public static itransport.UMH_WO_Priority[] extract (final org.omg.CORBA.Any any) {
    itransport.UMH_WO_Priority[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UMH_WO_Priority_SeqHolder _vis_holder = new itransport.UMH_WO_Priority_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.UMH_WO_Priority_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.UMH_WO_PriorityHelper.type());
          _type = _orb().create_alias_tc(id(), "UMH_WO_Priority_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UMH_WO_Priority_Seq:1.0";
  }
  public final static itransport.UMH_WO_Priority[] EMPTY_LIST = {};
}
