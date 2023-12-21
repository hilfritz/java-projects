package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GLIDESiteArmDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/GLIDESiteArmDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.GLIDESiteArmData&gt GLIDESiteArmDataSeq;
 * </pre>
 */
public final class GLIDESiteArmDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.GLIDESiteArmData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.GLIDESiteArmData[] result;
    final int $length133 = _input.read_long();
    if($length133 != 0) {
    result = new itransport.GLIDESiteArmData[$length133];
    for (int $counter134 = 0; $counter134 < $length133; $counter134++) {
    result[$counter134] = itransport.GLIDESiteArmDataHelper.read(_input);
    }
    }
    else {
    result = itransport.GLIDESiteArmDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.GLIDESiteArmData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter135 = 0;  $counter135 < _vis_value.length; $counter135++) {
    if (_vis_value[$counter135] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.GLIDESiteArmDataHelper.write(_output, _vis_value[$counter135]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.GLIDESiteArmData[] _vis_value) {
    any.type(itransport.GLIDESiteArmDataSeqHelper.type());
    any.insert_Streamable(new itransport.GLIDESiteArmDataSeqHolder(_vis_value));
  }

  public static itransport.GLIDESiteArmData[] extract (final org.omg.CORBA.Any any) {
    itransport.GLIDESiteArmData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.GLIDESiteArmDataSeqHolder _vis_holder = new itransport.GLIDESiteArmDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.GLIDESiteArmDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.GLIDESiteArmDataHelper.type());
          _type = _orb().create_alias_tc(id(), "GLIDESiteArmDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/GLIDESiteArmDataSeq:1.0";
  }
  public final static itransport.GLIDESiteArmData[] EMPTY_LIST = {};
}
