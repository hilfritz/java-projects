package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrObstacleTypeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrObstacleTypeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrObstacleTypeStruct&gt IrObstacleTypeStructSeq;
 * </pre>
 */
public final class IrObstacleTypeStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrObstacleTypeStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrObstacleTypeStruct[] result;
    final int $length138 = _input.read_long();
    if($length138 != 0) {
    result = new itransport.IrObstacleTypeStruct[$length138];
    for (int $counter139 = 0; $counter139 < $length138; $counter139++) {
    result[$counter139] = itransport.IrObstacleTypeStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrObstacleTypeStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrObstacleTypeStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter140 = 0;  $counter140 < _vis_value.length; $counter140++) {
    if (_vis_value[$counter140] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrObstacleTypeStructHelper.write(_output, _vis_value[$counter140]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrObstacleTypeStruct[] _vis_value) {
    any.type(itransport.IrObstacleTypeStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrObstacleTypeStructSeqHolder(_vis_value));
  }

  public static itransport.IrObstacleTypeStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrObstacleTypeStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrObstacleTypeStructSeqHolder _vis_holder = new itransport.IrObstacleTypeStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrObstacleTypeStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrObstacleTypeStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrObstacleTypeStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrObstacleTypeStructSeq:1.0";
  }
  public final static itransport.IrObstacleTypeStruct[] EMPTY_LIST = {};
}
