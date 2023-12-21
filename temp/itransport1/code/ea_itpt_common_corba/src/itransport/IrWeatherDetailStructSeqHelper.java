package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrWeatherDetailStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrWeatherDetailStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrWeatherDetailStruct&gt IrWeatherDetailStructSeq;
 * </pre>
 */
public final class IrWeatherDetailStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrWeatherDetailStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrWeatherDetailStruct[] result;
    final int $length156 = _input.read_long();
    if($length156 != 0) {
    result = new itransport.IrWeatherDetailStruct[$length156];
    for (int $counter157 = 0; $counter157 < $length156; $counter157++) {
    result[$counter157] = itransport.IrWeatherDetailStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrWeatherDetailStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrWeatherDetailStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter158 = 0;  $counter158 < _vis_value.length; $counter158++) {
    if (_vis_value[$counter158] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrWeatherDetailStructHelper.write(_output, _vis_value[$counter158]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrWeatherDetailStruct[] _vis_value) {
    any.type(itransport.IrWeatherDetailStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrWeatherDetailStructSeqHolder(_vis_value));
  }

  public static itransport.IrWeatherDetailStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrWeatherDetailStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrWeatherDetailStructSeqHolder _vis_holder = new itransport.IrWeatherDetailStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrWeatherDetailStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrWeatherDetailStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrWeatherDetailStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrWeatherDetailStructSeq:1.0";
  }
  public final static itransport.IrWeatherDetailStruct[] EMPTY_LIST = {};
}
