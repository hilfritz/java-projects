package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrWeatherEventStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrWeatherEventStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrWeatherEventStruct&gt IrWeatherEventStructSeq;
 * </pre>
 */
public final class IrWeatherEventStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrWeatherEventStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrWeatherEventStruct[] result;
    final int $length153 = _input.read_long();
    if($length153 != 0) {
    result = new itransport.IrWeatherEventStruct[$length153];
    for (int $counter154 = 0; $counter154 < $length153; $counter154++) {
    result[$counter154] = itransport.IrWeatherEventStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrWeatherEventStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrWeatherEventStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter155 = 0;  $counter155 < _vis_value.length; $counter155++) {
    if (_vis_value[$counter155] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrWeatherEventStructHelper.write(_output, _vis_value[$counter155]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrWeatherEventStruct[] _vis_value) {
    any.type(itransport.IrWeatherEventStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrWeatherEventStructSeqHolder(_vis_value));
  }

  public static itransport.IrWeatherEventStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrWeatherEventStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrWeatherEventStructSeqHolder _vis_holder = new itransport.IrWeatherEventStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrWeatherEventStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrWeatherEventStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrWeatherEventStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrWeatherEventStructSeq:1.0";
  }
  public final static itransport.IrWeatherEventStruct[] EMPTY_LIST = {};
}
