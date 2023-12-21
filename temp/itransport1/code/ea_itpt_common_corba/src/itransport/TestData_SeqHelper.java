package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TestData_Seq
 * <li> <b>Repository Id</b> IDL:itransport/TestData_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TestData&gt TestData_Seq;
 * </pre>
 */
public final class TestData_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TestData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.TestData[] result;
    final int $length59 = _input.read_long();
    if($length59 != 0) {
    result = new itransport.TestData[$length59];
    for (int $counter60 = 0; $counter60 < $length59; $counter60++) {
    result[$counter60] = itransport.TestDataHelper.read(_input);
    }
    }
    else {
    result = itransport.TestData_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TestData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter61 = 0;  $counter61 < _vis_value.length; $counter61++) {
    if (_vis_value[$counter61] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.TestDataHelper.write(_output, _vis_value[$counter61]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TestData[] _vis_value) {
    any.type(itransport.TestData_SeqHelper.type());
    any.insert_Streamable(new itransport.TestData_SeqHolder(_vis_value));
  }

  public static itransport.TestData[] extract (final org.omg.CORBA.Any any) {
    itransport.TestData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TestData_SeqHolder _vis_holder = new itransport.TestData_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.TestData_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.TestDataHelper.type());
          _type = _orb().create_alias_tc(id(), "TestData_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TestData_Seq:1.0";
  }
  public final static itransport.TestData[] EMPTY_LIST = {};
}
