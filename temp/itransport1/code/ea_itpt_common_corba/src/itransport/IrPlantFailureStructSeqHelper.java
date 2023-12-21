package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrPlantFailureStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrPlantFailureStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrPlantFailureStruct&gt IrPlantFailureStructSeq;
 * </pre>
 */
public final class IrPlantFailureStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrPlantFailureStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrPlantFailureStruct[] result;
    final int $length165 = _input.read_long();
    if($length165 != 0) {
    result = new itransport.IrPlantFailureStruct[$length165];
    for (int $counter166 = 0; $counter166 < $length165; $counter166++) {
    result[$counter166] = itransport.IrPlantFailureStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrPlantFailureStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrPlantFailureStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter167 = 0;  $counter167 < _vis_value.length; $counter167++) {
    if (_vis_value[$counter167] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrPlantFailureStructHelper.write(_output, _vis_value[$counter167]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrPlantFailureStruct[] _vis_value) {
    any.type(itransport.IrPlantFailureStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrPlantFailureStructSeqHolder(_vis_value));
  }

  public static itransport.IrPlantFailureStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrPlantFailureStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrPlantFailureStructSeqHolder _vis_holder = new itransport.IrPlantFailureStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrPlantFailureStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrPlantFailureStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrPlantFailureStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrPlantFailureStructSeq:1.0";
  }
  public final static itransport.IrPlantFailureStruct[] EMPTY_LIST = {};
}
