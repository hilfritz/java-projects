package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Traffic_Alert_GLIDE_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Traffic_Alert_GLIDE_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Traffic_Alert_GLIDE&gt Traffic_Alert_GLIDE_Seq;
 * </pre>
 */
public final class Traffic_Alert_GLIDE_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Traffic_Alert_GLIDE[] value;

public Traffic_Alert_GLIDE_SeqHolder () {
}

public Traffic_Alert_GLIDE_SeqHolder (final itransport.Traffic_Alert_GLIDE[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Traffic_Alert_GLIDE_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Traffic_Alert_GLIDE_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Traffic_Alert_GLIDE_SeqHelper.type();
}
}
