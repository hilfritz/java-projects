package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrLaneBlkStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrLaneBlkStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrLaneBlkStruct&gt IrLaneBlkStructSeq;
 * </pre>
 */
public final class IrLaneBlkStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrLaneBlkStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrLaneBlkStruct[] result;
    final int $length111 = _input.read_long();
    if($length111 != 0) {
    result = new itransport.IrLaneBlkStruct[$length111];
    for (int $counter112 = 0; $counter112 < $length111; $counter112++) {
    result[$counter112] = itransport.IrLaneBlkStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrLaneBlkStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrLaneBlkStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter113 = 0;  $counter113 < _vis_value.length; $counter113++) {
    if (_vis_value[$counter113] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrLaneBlkStructHelper.write(_output, _vis_value[$counter113]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrLaneBlkStruct[] _vis_value) {
    any.type(itransport.IrLaneBlkStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrLaneBlkStructSeqHolder(_vis_value));
  }

  public static itransport.IrLaneBlkStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrLaneBlkStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrLaneBlkStructSeqHolder _vis_holder = new itransport.IrLaneBlkStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrLaneBlkStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrLaneBlkStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrLaneBlkStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrLaneBlkStructSeq:1.0";
  }
  public final static itransport.IrLaneBlkStruct[] EMPTY_LIST = {};
}
