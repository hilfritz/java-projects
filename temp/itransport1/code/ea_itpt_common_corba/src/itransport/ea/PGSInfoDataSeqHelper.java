package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::PGSInfoDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/ea/PGSInfoDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ea.PGSInfoData&gt PGSInfoDataSeq;
 * </pre>
 */
public final class PGSInfoDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ea.PGSInfoData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.ea.PGSInfoData[] result;
    final int $length9 = _input.read_long();
    if($length9 != 0) {
    result = new itransport.ea.PGSInfoData[$length9];
    for (int $counter10 = 0; $counter10 < $length9; $counter10++) {
    result[$counter10] = itransport.ea.PGSInfoDataHelper.read(_input);
    }
    }
    else {
    result = itransport.ea.PGSInfoDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ea.PGSInfoData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter11 = 0;  $counter11 < _vis_value.length; $counter11++) {
    if (_vis_value[$counter11] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.ea.PGSInfoDataHelper.write(_output, _vis_value[$counter11]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ea.PGSInfoData[] _vis_value) {
    any.type(itransport.ea.PGSInfoDataSeqHelper.type());
    any.insert_Streamable(new itransport.ea.PGSInfoDataSeqHolder(_vis_value));
  }

  public static itransport.ea.PGSInfoData[] extract (final org.omg.CORBA.Any any) {
    itransport.ea.PGSInfoData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ea.PGSInfoDataSeqHolder _vis_holder = new itransport.ea.PGSInfoDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.ea.PGSInfoDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.ea.PGSInfoDataHelper.type());
          _type = _orb().create_alias_tc(id(), "PGSInfoDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ea/PGSInfoDataSeq:1.0";
  }
  public final static itransport.ea.PGSInfoData[] EMPTY_LIST = {};
}
