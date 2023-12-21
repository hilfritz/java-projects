package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VMSLibGeneralStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/VMSLibGeneralStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.VMSLibGeneralStruct&gt VMSLibGeneralStructSeq;
 * </pre>
 */
public final class VMSLibGeneralStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.VMSLibGeneralStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.VMSLibGeneralStruct[] result;
    final int $length57 = _input.read_long();
    if($length57 != 0) {
    result = new itransport.VMSLibGeneralStruct[$length57];
    for (int $counter58 = 0; $counter58 < $length57; $counter58++) {
    result[$counter58] = itransport.VMSLibGeneralStructHelper.read(_input);
    }
    }
    else {
    result = itransport.VMSLibGeneralStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.VMSLibGeneralStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter59 = 0;  $counter59 < _vis_value.length; $counter59++) {
    if (_vis_value[$counter59] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.VMSLibGeneralStructHelper.write(_output, _vis_value[$counter59]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.VMSLibGeneralStruct[] _vis_value) {
    any.type(itransport.VMSLibGeneralStructSeqHelper.type());
    any.insert_Streamable(new itransport.VMSLibGeneralStructSeqHolder(_vis_value));
  }

  public static itransport.VMSLibGeneralStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.VMSLibGeneralStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.VMSLibGeneralStructSeqHolder _vis_holder = new itransport.VMSLibGeneralStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.VMSLibGeneralStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.VMSLibGeneralStructHelper.type());
          _type = _orb().create_alias_tc(id(), "VMSLibGeneralStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/VMSLibGeneralStructSeq:1.0";
  }
  public final static itransport.VMSLibGeneralStruct[] EMPTY_LIST = {};
}
