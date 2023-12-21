package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Traffic_Alert_EMAS_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Traffic_Alert_EMAS_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Traffic_Alert_EMAS&gt Traffic_Alert_EMAS_Seq;
 * </pre>
 */
public final class Traffic_Alert_EMAS_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Traffic_Alert_EMAS[] value;

public Traffic_Alert_EMAS_SeqHolder () {
}

public Traffic_Alert_EMAS_SeqHolder (final itransport.Traffic_Alert_EMAS[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Traffic_Alert_EMAS_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Traffic_Alert_EMAS_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Traffic_Alert_EMAS_SeqHelper.type();
}
}
