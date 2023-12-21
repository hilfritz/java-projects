package itransport.sysaw.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147.new/itpt_main/itpt_common_corba/idl/sysaw_tim.idl"
 * <li> <b>IDL Name</b>      ::itransport::sysaw::corba::DissemIRSeq
 * <li> <b>Repository Id</b> IDL:itransport/sysaw/corba/DissemIRSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.sysaw.corba.SysawDissemIR&gt DissemIRSeq;
 * </pre>
 */
public final class DissemIRSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.sysaw.corba.SysawDissemIR[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.sysaw.corba.SysawDissemIR[] result;
    final int $length0 = _input.read_long();
    if($length0 != 0) {
    result = new itransport.sysaw.corba.SysawDissemIR[$length0];
    for (int $counter1 = 0; $counter1 < $length0; $counter1++) {
    result[$counter1] = itransport.sysaw.corba.SysawDissemIRHelper.read(_input);
    }
    }
    else {
    result = itransport.sysaw.corba.DissemIRSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.sysaw.corba.SysawDissemIR[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter2 = 0;  $counter2 < _vis_value.length; $counter2++) {
    if (_vis_value[$counter2] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.sysaw.corba.SysawDissemIRHelper.write(_output, _vis_value[$counter2]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.sysaw.corba.SysawDissemIR[] _vis_value) {
    any.type(itransport.sysaw.corba.DissemIRSeqHelper.type());
    any.insert_Streamable(new itransport.sysaw.corba.DissemIRSeqHolder(_vis_value));
  }

  public static itransport.sysaw.corba.SysawDissemIR[] extract (final org.omg.CORBA.Any any) {
    itransport.sysaw.corba.SysawDissemIR[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.sysaw.corba.DissemIRSeqHolder _vis_holder = new itransport.sysaw.corba.DissemIRSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.sysaw.corba.DissemIRSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.sysaw.corba.SysawDissemIRHelper.type());
          _type = _orb().create_alias_tc(id(), "DissemIRSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/sysaw/corba/DissemIRSeq:1.0";
  }
  public final static itransport.sysaw.corba.SysawDissemIR[] EMPTY_LIST = {};
}
