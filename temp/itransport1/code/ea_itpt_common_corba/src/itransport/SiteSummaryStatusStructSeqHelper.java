package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteSummaryStatusStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteSummaryStatusStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteSummaryStatusStruct&gt SiteSummaryStatusStructSeq;
 * </pre>
 */
public final class SiteSummaryStatusStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteSummaryStatusStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SiteSummaryStatusStruct[] result;
    final int $length53 = _input.read_long();
    if($length53 != 0) {
    result = new itransport.SiteSummaryStatusStruct[$length53];
    for (int $counter54 = 0; $counter54 < $length53; $counter54++) {
    result[$counter54] = itransport.SiteSummaryStatusStructHelper.read(_input);
    }
    }
    else {
    result = itransport.SiteSummaryStatusStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteSummaryStatusStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter55 = 0;  $counter55 < _vis_value.length; $counter55++) {
    if (_vis_value[$counter55] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SiteSummaryStatusStructHelper.write(_output, _vis_value[$counter55]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteSummaryStatusStruct[] _vis_value) {
    any.type(itransport.SiteSummaryStatusStructSeqHelper.type());
    any.insert_Streamable(new itransport.SiteSummaryStatusStructSeqHolder(_vis_value));
  }

  public static itransport.SiteSummaryStatusStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.SiteSummaryStatusStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteSummaryStatusStructSeqHolder _vis_holder = new itransport.SiteSummaryStatusStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SiteSummaryStatusStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SiteSummaryStatusStructHelper.type());
          _type = _orb().create_alias_tc(id(), "SiteSummaryStatusStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteSummaryStatusStructSeq:1.0";
  }
  public final static itransport.SiteSummaryStatusStruct[] EMPTY_LIST = {};
}
