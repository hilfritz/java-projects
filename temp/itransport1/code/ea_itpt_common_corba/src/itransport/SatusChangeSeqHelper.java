package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SatusChangeSeq
 * <li> <b>Repository Id</b> IDL:itransport/SatusChangeSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SatusChange&gt SatusChangeSeq;
 * </pre>
 */
public final class SatusChangeSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SatusChange[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SatusChange[] result;
    final int $length12 = _input.read_long();
    if($length12 != 0) {
    result = new itransport.SatusChange[$length12];
    for (int $counter13 = 0; $counter13 < $length12; $counter13++) {
    result[$counter13] = itransport.SatusChangeHelper.read(_input);
    }
    }
    else {
    result = itransport.SatusChangeSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SatusChange[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter14 = 0;  $counter14 < _vis_value.length; $counter14++) {
    if (_vis_value[$counter14] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SatusChangeHelper.write(_output, _vis_value[$counter14]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SatusChange[] _vis_value) {
    any.type(itransport.SatusChangeSeqHelper.type());
    any.insert_Streamable(new itransport.SatusChangeSeqHolder(_vis_value));
  }

  public static itransport.SatusChange[] extract (final org.omg.CORBA.Any any) {
    itransport.SatusChange[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SatusChangeSeqHolder _vis_holder = new itransport.SatusChangeSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SatusChangeSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SatusChangeHelper.type());
          _type = _orb().create_alias_tc(id(), "SatusChangeSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SatusChangeSeq:1.0";
  }
  public final static itransport.SatusChange[] EMPTY_LIST = {};
}
