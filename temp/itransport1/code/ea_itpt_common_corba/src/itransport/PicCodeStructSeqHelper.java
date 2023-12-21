package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PicCodeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/PicCodeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.PicCodeStruct&gt PicCodeStructSeq;
 * </pre>
 */
public final class PicCodeStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PicCodeStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.PicCodeStruct[] result;
    final int $length34 = _input.read_long();
    if($length34 != 0) {
    result = new itransport.PicCodeStruct[$length34];
    for (int $counter35 = 0; $counter35 < $length34; $counter35++) {
    result[$counter35] = itransport.PicCodeStructHelper.read(_input);
    }
    }
    else {
    result = itransport.PicCodeStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PicCodeStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter36 = 0;  $counter36 < _vis_value.length; $counter36++) {
    if (_vis_value[$counter36] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.PicCodeStructHelper.write(_output, _vis_value[$counter36]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PicCodeStruct[] _vis_value) {
    any.type(itransport.PicCodeStructSeqHelper.type());
    any.insert_Streamable(new itransport.PicCodeStructSeqHolder(_vis_value));
  }

  public static itransport.PicCodeStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.PicCodeStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PicCodeStructSeqHolder _vis_holder = new itransport.PicCodeStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.PicCodeStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.PicCodeStructHelper.type());
          _type = _orb().create_alias_tc(id(), "PicCodeStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PicCodeStructSeq:1.0";
  }
  public final static itransport.PicCodeStruct[] EMPTY_LIST = {};
}
