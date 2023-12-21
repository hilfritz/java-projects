package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PhaseSplitDetailStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/PhaseSplitDetailStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.PhaseSplitDetailStruct&gt PhaseSplitDetailStructSeq;
 * </pre>
 */
public final class PhaseSplitDetailStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PhaseSplitDetailStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.PhaseSplitDetailStruct[] result;
    final int $length100 = _input.read_long();
    if($length100 != 0) {
    result = new itransport.PhaseSplitDetailStruct[$length100];
    for (int $counter101 = 0; $counter101 < $length100; $counter101++) {
    result[$counter101] = itransport.PhaseSplitDetailStructHelper.read(_input);
    }
    }
    else {
    result = itransport.PhaseSplitDetailStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PhaseSplitDetailStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter102 = 0;  $counter102 < _vis_value.length; $counter102++) {
    if (_vis_value[$counter102] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.PhaseSplitDetailStructHelper.write(_output, _vis_value[$counter102]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PhaseSplitDetailStruct[] _vis_value) {
    any.type(itransport.PhaseSplitDetailStructSeqHelper.type());
    any.insert_Streamable(new itransport.PhaseSplitDetailStructSeqHolder(_vis_value));
  }

  public static itransport.PhaseSplitDetailStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.PhaseSplitDetailStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PhaseSplitDetailStructSeqHolder _vis_holder = new itransport.PhaseSplitDetailStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.PhaseSplitDetailStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.PhaseSplitDetailStructHelper.type());
          _type = _orb().create_alias_tc(id(), "PhaseSplitDetailStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PhaseSplitDetailStructSeq:1.0";
  }
  public final static itransport.PhaseSplitDetailStruct[] EMPTY_LIST = {};
}
