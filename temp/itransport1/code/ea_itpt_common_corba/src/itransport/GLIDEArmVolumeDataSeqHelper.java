package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GLIDEArmVolumeDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/GLIDEArmVolumeDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.GLIDEArmVolumeData&gt GLIDEArmVolumeDataSeq;
 * </pre>
 */
public final class GLIDEArmVolumeDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.GLIDEArmVolumeData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.GLIDEArmVolumeData[] result;
    final int $length136 = _input.read_long();
    if($length136 != 0) {
    result = new itransport.GLIDEArmVolumeData[$length136];
    for (int $counter137 = 0; $counter137 < $length136; $counter137++) {
    result[$counter137] = itransport.GLIDEArmVolumeDataHelper.read(_input);
    }
    }
    else {
    result = itransport.GLIDEArmVolumeDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.GLIDEArmVolumeData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter138 = 0;  $counter138 < _vis_value.length; $counter138++) {
    if (_vis_value[$counter138] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.GLIDEArmVolumeDataHelper.write(_output, _vis_value[$counter138]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.GLIDEArmVolumeData[] _vis_value) {
    any.type(itransport.GLIDEArmVolumeDataSeqHelper.type());
    any.insert_Streamable(new itransport.GLIDEArmVolumeDataSeqHolder(_vis_value));
  }

  public static itransport.GLIDEArmVolumeData[] extract (final org.omg.CORBA.Any any) {
    itransport.GLIDEArmVolumeData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.GLIDEArmVolumeDataSeqHolder _vis_holder = new itransport.GLIDEArmVolumeDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.GLIDEArmVolumeDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.GLIDEArmVolumeDataHelper.type());
          _type = _orb().create_alias_tc(id(), "GLIDEArmVolumeDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/GLIDEArmVolumeDataSeq:1.0";
  }
  public final static itransport.GLIDEArmVolumeData[] EMPTY_LIST = {};
}
