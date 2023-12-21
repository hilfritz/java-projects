package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EMASEqtInfoStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/EMASEqtInfoStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EMASEqtInfoStruct&gt EMASEqtInfoStructSeq;
 * </pre>
 */
public final class EMASEqtInfoStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.EMASEqtInfoStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.EMASEqtInfoStruct[] result;
    final int $length180 = _input.read_long();
    if($length180 != 0) {
    result = new itransport.EMASEqtInfoStruct[$length180];
    for (int $counter181 = 0; $counter181 < $length180; $counter181++) {
    result[$counter181] = itransport.EMASEqtInfoStructHelper.read(_input);
    }
    }
    else {
    result = itransport.EMASEqtInfoStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.EMASEqtInfoStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter182 = 0;  $counter182 < _vis_value.length; $counter182++) {
    if (_vis_value[$counter182] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.EMASEqtInfoStructHelper.write(_output, _vis_value[$counter182]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.EMASEqtInfoStruct[] _vis_value) {
    any.type(itransport.EMASEqtInfoStructSeqHelper.type());
    any.insert_Streamable(new itransport.EMASEqtInfoStructSeqHolder(_vis_value));
  }

  public static itransport.EMASEqtInfoStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.EMASEqtInfoStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.EMASEqtInfoStructSeqHolder _vis_holder = new itransport.EMASEqtInfoStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.EMASEqtInfoStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.EMASEqtInfoStructHelper.type());
          _type = _orb().create_alias_tc(id(), "EMASEqtInfoStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/EMASEqtInfoStructSeq:1.0";
  }
  public final static itransport.EMASEqtInfoStruct[] EMPTY_LIST = {};
}
