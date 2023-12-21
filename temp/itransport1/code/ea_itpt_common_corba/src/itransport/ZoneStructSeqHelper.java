package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ZoneStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/ZoneStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ZoneStruct&gt ZoneStructSeq;
 * </pre>
 */
public final class ZoneStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ZoneStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.ZoneStruct[] result;
    final int $length75 = _input.read_long();
    if($length75 != 0) {
    result = new itransport.ZoneStruct[$length75];
    for (int $counter76 = 0; $counter76 < $length75; $counter76++) {
    result[$counter76] = itransport.ZoneStructHelper.read(_input);
    }
    }
    else {
    result = itransport.ZoneStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ZoneStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter77 = 0;  $counter77 < _vis_value.length; $counter77++) {
    if (_vis_value[$counter77] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.ZoneStructHelper.write(_output, _vis_value[$counter77]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ZoneStruct[] _vis_value) {
    any.type(itransport.ZoneStructSeqHelper.type());
    any.insert_Streamable(new itransport.ZoneStructSeqHolder(_vis_value));
  }

  public static itransport.ZoneStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.ZoneStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ZoneStructSeqHolder _vis_holder = new itransport.ZoneStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.ZoneStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.ZoneStructHelper.type());
          _type = _orb().create_alias_tc(id(), "ZoneStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ZoneStructSeq:1.0";
  }
  public final static itransport.ZoneStruct[] EMPTY_LIST = {};
}
