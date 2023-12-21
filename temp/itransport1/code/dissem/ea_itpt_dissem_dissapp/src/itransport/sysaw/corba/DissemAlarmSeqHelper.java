package itransport.sysaw.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147.new/itpt_main/itpt_common_corba/idl/sysaw_tim.idl"
 * <li> <b>IDL Name</b>      ::itransport::sysaw::corba::DissemAlarmSeq
 * <li> <b>Repository Id</b> IDL:itransport/sysaw/corba/DissemAlarmSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.sysaw.corba.SysawDissemTechAlarm&gt DissemAlarmSeq;
 * </pre>
 */
public final class DissemAlarmSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.sysaw.corba.SysawDissemTechAlarm[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.sysaw.corba.SysawDissemTechAlarm[] result;
    final int $length3 = _input.read_long();
    if($length3 != 0) {
    result = new itransport.sysaw.corba.SysawDissemTechAlarm[$length3];
    for (int $counter4 = 0; $counter4 < $length3; $counter4++) {
    result[$counter4] = itransport.sysaw.corba.SysawDissemTechAlarmHelper.read(_input);
    }
    }
    else {
    result = itransport.sysaw.corba.DissemAlarmSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.sysaw.corba.SysawDissemTechAlarm[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter5 = 0;  $counter5 < _vis_value.length; $counter5++) {
    if (_vis_value[$counter5] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.sysaw.corba.SysawDissemTechAlarmHelper.write(_output, _vis_value[$counter5]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.sysaw.corba.SysawDissemTechAlarm[] _vis_value) {
    any.type(itransport.sysaw.corba.DissemAlarmSeqHelper.type());
    any.insert_Streamable(new itransport.sysaw.corba.DissemAlarmSeqHolder(_vis_value));
  }

  public static itransport.sysaw.corba.SysawDissemTechAlarm[] extract (final org.omg.CORBA.Any any) {
    itransport.sysaw.corba.SysawDissemTechAlarm[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.sysaw.corba.DissemAlarmSeqHolder _vis_holder = new itransport.sysaw.corba.DissemAlarmSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.sysaw.corba.DissemAlarmSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.sysaw.corba.SysawDissemTechAlarmHelper.type());
          _type = _orb().create_alias_tc(id(), "DissemAlarmSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/sysaw/corba/DissemAlarmSeq:1.0";
  }
  public final static itransport.sysaw.corba.SysawDissemTechAlarm[] EMPTY_LIST = {};
}
