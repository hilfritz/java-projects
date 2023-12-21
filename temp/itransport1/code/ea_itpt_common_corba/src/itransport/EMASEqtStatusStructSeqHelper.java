package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EMASEqtStatusStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/EMASEqtStatusStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EMASEqtStatusStruct&gt EMASEqtStatusStructSeq;
 * </pre>
 */
public final class EMASEqtStatusStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.EMASEqtStatusStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.EMASEqtStatusStruct[] result;
    final int $length189 = _input.read_long();
    if($length189 != 0) {
    result = new itransport.EMASEqtStatusStruct[$length189];
    for (int $counter190 = 0; $counter190 < $length189; $counter190++) {
    result[$counter190] = itransport.EMASEqtStatusStructHelper.read(_input);
    }
    }
    else {
    result = itransport.EMASEqtStatusStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.EMASEqtStatusStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter191 = 0;  $counter191 < _vis_value.length; $counter191++) {
    if (_vis_value[$counter191] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.EMASEqtStatusStructHelper.write(_output, _vis_value[$counter191]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.EMASEqtStatusStruct[] _vis_value) {
    any.type(itransport.EMASEqtStatusStructSeqHelper.type());
    any.insert_Streamable(new itransport.EMASEqtStatusStructSeqHolder(_vis_value));
  }

  public static itransport.EMASEqtStatusStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.EMASEqtStatusStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.EMASEqtStatusStructSeqHolder _vis_holder = new itransport.EMASEqtStatusStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.EMASEqtStatusStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.EMASEqtStatusStructHelper.type());
          _type = _orb().create_alias_tc(id(), "EMASEqtStatusStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/EMASEqtStatusStructSeq:1.0";
  }
  public final static itransport.EMASEqtStatusStruct[] EMPTY_LIST = {};
}
