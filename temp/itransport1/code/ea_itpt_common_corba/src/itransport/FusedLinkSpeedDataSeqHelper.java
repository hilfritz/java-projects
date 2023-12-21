package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FusedLinkSpeedDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/FusedLinkSpeedDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.FusedLinkSpeedData&gt FusedLinkSpeedDataSeq;
 * </pre>
 */
public final class FusedLinkSpeedDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.FusedLinkSpeedData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.FusedLinkSpeedData[] result;
    final int $length139 = _input.read_long();
    if($length139 != 0) {
    result = new itransport.FusedLinkSpeedData[$length139];
    for (int $counter140 = 0; $counter140 < $length139; $counter140++) {
    result[$counter140] = itransport.FusedLinkSpeedDataHelper.read(_input);
    }
    }
    else {
    result = itransport.FusedLinkSpeedDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.FusedLinkSpeedData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter141 = 0;  $counter141 < _vis_value.length; $counter141++) {
    if (_vis_value[$counter141] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.FusedLinkSpeedDataHelper.write(_output, _vis_value[$counter141]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.FusedLinkSpeedData[] _vis_value) {
    any.type(itransport.FusedLinkSpeedDataSeqHelper.type());
    any.insert_Streamable(new itransport.FusedLinkSpeedDataSeqHolder(_vis_value));
  }

  public static itransport.FusedLinkSpeedData[] extract (final org.omg.CORBA.Any any) {
    itransport.FusedLinkSpeedData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.FusedLinkSpeedDataSeqHolder _vis_holder = new itransport.FusedLinkSpeedDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.FusedLinkSpeedDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.FusedLinkSpeedDataHelper.type());
          _type = _orb().create_alias_tc(id(), "FusedLinkSpeedDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/FusedLinkSpeedDataSeq:1.0";
  }
  public final static itransport.FusedLinkSpeedData[] EMPTY_LIST = {};
}
