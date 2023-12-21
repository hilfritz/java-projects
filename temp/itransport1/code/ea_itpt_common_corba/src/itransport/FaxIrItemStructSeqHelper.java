package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FaxIrItemStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/FaxIrItemStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.FaxIrItemStruct&gt FaxIrItemStructSeq;
 * </pre>
 */
public final class FaxIrItemStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.FaxIrItemStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.FaxIrItemStruct[] result;
    final int $length168 = _input.read_long();
    if($length168 != 0) {
    result = new itransport.FaxIrItemStruct[$length168];
    for (int $counter169 = 0; $counter169 < $length168; $counter169++) {
    result[$counter169] = itransport.FaxIrItemStructHelper.read(_input);
    }
    }
    else {
    result = itransport.FaxIrItemStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.FaxIrItemStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter170 = 0;  $counter170 < _vis_value.length; $counter170++) {
    if (_vis_value[$counter170] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.FaxIrItemStructHelper.write(_output, _vis_value[$counter170]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.FaxIrItemStruct[] _vis_value) {
    any.type(itransport.FaxIrItemStructSeqHelper.type());
    any.insert_Streamable(new itransport.FaxIrItemStructSeqHolder(_vis_value));
  }

  public static itransport.FaxIrItemStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.FaxIrItemStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.FaxIrItemStructSeqHolder _vis_holder = new itransport.FaxIrItemStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.FaxIrItemStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.FaxIrItemStructHelper.type());
          _type = _orb().create_alias_tc(id(), "FaxIrItemStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/FaxIrItemStructSeq:1.0";
  }
  public final static itransport.FaxIrItemStruct[] EMPTY_LIST = {};
}
