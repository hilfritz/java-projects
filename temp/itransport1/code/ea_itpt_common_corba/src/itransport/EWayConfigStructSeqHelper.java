package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EWayConfigStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/EWayConfigStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EWayConfigStruct&gt EWayConfigStructSeq;
 * </pre>
 */
public final class EWayConfigStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.EWayConfigStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.EWayConfigStruct[] result;
    final int $length60 = _input.read_long();
    if($length60 != 0) {
    result = new itransport.EWayConfigStruct[$length60];
    for (int $counter61 = 0; $counter61 < $length60; $counter61++) {
    result[$counter61] = itransport.EWayConfigStructHelper.read(_input);
    }
    }
    else {
    result = itransport.EWayConfigStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.EWayConfigStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter62 = 0;  $counter62 < _vis_value.length; $counter62++) {
    if (_vis_value[$counter62] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.EWayConfigStructHelper.write(_output, _vis_value[$counter62]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.EWayConfigStruct[] _vis_value) {
    any.type(itransport.EWayConfigStructSeqHelper.type());
    any.insert_Streamable(new itransport.EWayConfigStructSeqHolder(_vis_value));
  }

  public static itransport.EWayConfigStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.EWayConfigStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.EWayConfigStructSeqHolder _vis_holder = new itransport.EWayConfigStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.EWayConfigStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.EWayConfigStructHelper.type());
          _type = _orb().create_alias_tc(id(), "EWayConfigStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/EWayConfigStructSeq:1.0";
  }
  public final static itransport.EWayConfigStruct[] EMPTY_LIST = {};
}
