package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTowingTypeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrTowingTypeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrTowingTypeStruct&gt IrTowingTypeStructSeq;
 * </pre>
 */
public final class IrTowingTypeStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrTowingTypeStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrTowingTypeStruct[] result;
    final int $length123 = _input.read_long();
    if($length123 != 0) {
    result = new itransport.IrTowingTypeStruct[$length123];
    for (int $counter124 = 0; $counter124 < $length123; $counter124++) {
    result[$counter124] = itransport.IrTowingTypeStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrTowingTypeStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrTowingTypeStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter125 = 0;  $counter125 < _vis_value.length; $counter125++) {
    if (_vis_value[$counter125] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrTowingTypeStructHelper.write(_output, _vis_value[$counter125]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrTowingTypeStruct[] _vis_value) {
    any.type(itransport.IrTowingTypeStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrTowingTypeStructSeqHolder(_vis_value));
  }

  public static itransport.IrTowingTypeStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrTowingTypeStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrTowingTypeStructSeqHolder _vis_holder = new itransport.IrTowingTypeStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrTowingTypeStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrTowingTypeStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrTowingTypeStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrTowingTypeStructSeq:1.0";
  }
  public final static itransport.IrTowingTypeStruct[] EMPTY_LIST = {};
}
