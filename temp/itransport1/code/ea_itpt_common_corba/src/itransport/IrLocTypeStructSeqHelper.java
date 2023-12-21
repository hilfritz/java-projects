package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrLocTypeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrLocTypeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrLocTypeStruct&gt IrLocTypeStructSeq;
 * </pre>
 */
public final class IrLocTypeStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrLocTypeStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrLocTypeStruct[] result;
    final int $length96 = _input.read_long();
    if($length96 != 0) {
    result = new itransport.IrLocTypeStruct[$length96];
    for (int $counter97 = 0; $counter97 < $length96; $counter97++) {
    result[$counter97] = itransport.IrLocTypeStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrLocTypeStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrLocTypeStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter98 = 0;  $counter98 < _vis_value.length; $counter98++) {
    if (_vis_value[$counter98] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrLocTypeStructHelper.write(_output, _vis_value[$counter98]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrLocTypeStruct[] _vis_value) {
    any.type(itransport.IrLocTypeStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrLocTypeStructSeqHolder(_vis_value));
  }

  public static itransport.IrLocTypeStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrLocTypeStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrLocTypeStructSeqHolder _vis_holder = new itransport.IrLocTypeStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrLocTypeStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrLocTypeStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrLocTypeStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrLocTypeStructSeq:1.0";
  }
  public final static itransport.IrLocTypeStruct[] EMPTY_LIST = {};
}
