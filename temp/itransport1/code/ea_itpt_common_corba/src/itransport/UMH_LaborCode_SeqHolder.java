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
public final class UMH_LaborCode_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UMH_LaborCode[] value;

public UMH_LaborCode_SeqHolder () {
}

public UMH_LaborCode_SeqHolder (final itransport.UMH_LaborCode[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UMH_LaborCode_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UMH_LaborCode_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UMH_LaborCode_SeqHelper.type();
}
}
