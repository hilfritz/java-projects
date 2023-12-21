package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_LaborCode_Seq
 * <li> <b>Repository Id</b> IDL:itransport/UMH_LaborCode_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.UMH_LaborCode&gt UMH_LaborCode_Seq;
 * </pre>
 */
public final class UMH_LaborCode_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UMH_LaborCode[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.UMH_LaborCode[] result;
    final int $length253 = _input.read_long();
    if($length253 != 0) {
    result = new itransport.UMH_LaborCode[$length253];
    for (int $counter254 = 0; $counter254 < $length253; $counter254++) {
    result[$counter254] = itransport.UMH_LaborCodeHelper.read(_input);
    }
    }
    else {
    result = itransport.UMH_LaborCode_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UMH_LaborCode[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter255 = 0;  $counter255 < _vis_value.length; $counter255++) {
    if (_vis_value[$counter255] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.UMH_LaborCodeHelper.write(_output, _vis_value[$counter255]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UMH_LaborCode[] _vis_value) {
    any.type(itransport.UMH_LaborCode_SeqHelper.type());
    any.insert_Streamable(new itransport.UMH_LaborCode_SeqHolder(_vis_value));
  }

  public static itransport.UMH_LaborCode[] extract (final org.omg.CORBA.Any any) {
    itransport.UMH_LaborCode[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UMH_LaborCode_SeqHolder _vis_holder = new itransport.UMH_LaborCode_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.UMH_LaborCode_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.UMH_LaborCodeHelper.type());
          _type = _orb().create_alias_tc(id(), "UMH_LaborCode_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UMH_LaborCode_Seq:1.0";
  }
  public final static itransport.UMH_LaborCode[] EMPTY_LIST = {};
}
