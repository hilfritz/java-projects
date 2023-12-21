package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UCDStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/UCDStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.UCDStruct&gt UCDStructSeq;
 * </pre>
 */
public final class UCDStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UCDStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.UCDStruct[] result;
    final int $length102 = _input.read_long();
    if($length102 != 0) {
    result = new itransport.UCDStruct[$length102];
    for (int $counter103 = 0; $counter103 < $length102; $counter103++) {
    result[$counter103] = itransport.UCDStructHelper.read(_input);
    }
    }
    else {
    result = itransport.UCDStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UCDStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter104 = 0;  $counter104 < _vis_value.length; $counter104++) {
    if (_vis_value[$counter104] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.UCDStructHelper.write(_output, _vis_value[$counter104]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UCDStruct[] _vis_value) {
    any.type(itransport.UCDStructSeqHelper.type());
    any.insert_Streamable(new itransport.UCDStructSeqHolder(_vis_value));
  }

  public static itransport.UCDStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.UCDStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UCDStructSeqHolder _vis_holder = new itransport.UCDStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.UCDStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.UCDStructHelper.type());
          _type = _orb().create_alias_tc(id(), "UCDStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UCDStructSeq:1.0";
  }
  public final static itransport.UCDStruct[] EMPTY_LIST = {};
}
