package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrRoadStateStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrRoadStateStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrRoadStateStruct&gt IrRoadStateStructSeq;
 * </pre>
 */
public final class IrRoadStateStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrRoadStateStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrRoadStateStruct[] result;
    final int $length120 = _input.read_long();
    if($length120 != 0) {
    result = new itransport.IrRoadStateStruct[$length120];
    for (int $counter121 = 0; $counter121 < $length120; $counter121++) {
    result[$counter121] = itransport.IrRoadStateStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrRoadStateStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrRoadStateStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter122 = 0;  $counter122 < _vis_value.length; $counter122++) {
    if (_vis_value[$counter122] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrRoadStateStructHelper.write(_output, _vis_value[$counter122]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrRoadStateStruct[] _vis_value) {
    any.type(itransport.IrRoadStateStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrRoadStateStructSeqHolder(_vis_value));
  }

  public static itransport.IrRoadStateStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrRoadStateStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrRoadStateStructSeqHolder _vis_holder = new itransport.IrRoadStateStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrRoadStateStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrRoadStateStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrRoadStateStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrRoadStateStructSeq:1.0";
  }
  public final static itransport.IrRoadStateStruct[] EMPTY_LIST = {};
}
