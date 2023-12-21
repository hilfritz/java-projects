package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::CMSInfoDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/CMSInfoDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.CMSInfoData&gt CMSInfoDataSeq;
 * </pre>
 */
public final class CMSInfoDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.CMSInfoData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.CMSInfoData[] result;
    final int $length84 = _input.read_long();
    if($length84 != 0) {
    result = new itransport.CMSInfoData[$length84];
    for (int $counter85 = 0; $counter85 < $length84; $counter85++) {
    result[$counter85] = itransport.CMSInfoDataHelper.read(_input);
    }
    }
    else {
    result = itransport.CMSInfoDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.CMSInfoData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter86 = 0;  $counter86 < _vis_value.length; $counter86++) {
    if (_vis_value[$counter86] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.CMSInfoDataHelper.write(_output, _vis_value[$counter86]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.CMSInfoData[] _vis_value) {
    any.type(itransport.CMSInfoDataSeqHelper.type());
    any.insert_Streamable(new itransport.CMSInfoDataSeqHolder(_vis_value));
  }

  public static itransport.CMSInfoData[] extract (final org.omg.CORBA.Any any) {
    itransport.CMSInfoData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.CMSInfoDataSeqHolder _vis_holder = new itransport.CMSInfoDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.CMSInfoDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.CMSInfoDataHelper.type());
          _type = _orb().create_alias_tc(id(), "CMSInfoDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/CMSInfoDataSeq:1.0";
  }
  public final static itransport.CMSInfoData[] EMPTY_LIST = {};
}
