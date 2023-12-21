package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::KPECamInfoStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/KPECamInfoStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.KPECamInfoStruct&gt KPECamInfoStructSeq;
 * </pre>
 */
public final class KPECamInfoStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.KPECamInfoStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.KPECamInfoStruct[] result;
    final int $length183 = _input.read_long();
    if($length183 != 0) {
    result = new itransport.KPECamInfoStruct[$length183];
    for (int $counter184 = 0; $counter184 < $length183; $counter184++) {
    result[$counter184] = itransport.KPECamInfoStructHelper.read(_input);
    }
    }
    else {
    result = itransport.KPECamInfoStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.KPECamInfoStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter185 = 0;  $counter185 < _vis_value.length; $counter185++) {
    if (_vis_value[$counter185] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.KPECamInfoStructHelper.write(_output, _vis_value[$counter185]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.KPECamInfoStruct[] _vis_value) {
    any.type(itransport.KPECamInfoStructSeqHelper.type());
    any.insert_Streamable(new itransport.KPECamInfoStructSeqHolder(_vis_value));
  }

  public static itransport.KPECamInfoStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.KPECamInfoStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.KPECamInfoStructSeqHolder _vis_holder = new itransport.KPECamInfoStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.KPECamInfoStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.KPECamInfoStructHelper.type());
          _type = _orb().create_alias_tc(id(), "KPECamInfoStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/KPECamInfoStructSeq:1.0";
  }
  public final static itransport.KPECamInfoStruct[] EMPTY_LIST = {};
}
