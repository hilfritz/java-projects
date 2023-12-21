package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::FusedLinkSpeedSeq
 * <li> <b>Repository Id</b> IDL:itransport/ea/FusedLinkSpeedSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ea.FusedLinkSpeed&gt FusedLinkSpeedSeq;
 * </pre>
 */
public final class FusedLinkSpeedSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ea.FusedLinkSpeed[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.ea.FusedLinkSpeed[] result;
    final int $length21 = _input.read_long();
    if($length21 != 0) {
    result = new itransport.ea.FusedLinkSpeed[$length21];
    for (int $counter22 = 0; $counter22 < $length21; $counter22++) {
    result[$counter22] = itransport.ea.FusedLinkSpeedHelper.read(_input);
    }
    }
    else {
    result = itransport.ea.FusedLinkSpeedSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ea.FusedLinkSpeed[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter23 = 0;  $counter23 < _vis_value.length; $counter23++) {
    if (_vis_value[$counter23] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.ea.FusedLinkSpeedHelper.write(_output, _vis_value[$counter23]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ea.FusedLinkSpeed[] _vis_value) {
    any.type(itransport.ea.FusedLinkSpeedSeqHelper.type());
    any.insert_Streamable(new itransport.ea.FusedLinkSpeedSeqHolder(_vis_value));
  }

  public static itransport.ea.FusedLinkSpeed[] extract (final org.omg.CORBA.Any any) {
    itransport.ea.FusedLinkSpeed[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ea.FusedLinkSpeedSeqHolder _vis_holder = new itransport.ea.FusedLinkSpeedSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.ea.FusedLinkSpeedSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.ea.FusedLinkSpeedHelper.type());
          _type = _orb().create_alias_tc(id(), "FusedLinkSpeedSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ea/FusedLinkSpeedSeq:1.0";
  }
  public final static itransport.ea.FusedLinkSpeed[] EMPTY_LIST = {};
}
