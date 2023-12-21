package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Traffic_Alert_ST_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Traffic_Alert_ST_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Traffic_Alert_ST&gt Traffic_Alert_ST_Seq;
 * </pre>
 */
public final class Traffic_Alert_ST_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Traffic_Alert_ST[] value;

public Traffic_Alert_ST_SeqHolder () {
}

public Traffic_Alert_ST_SeqHolder (final itransport.Traffic_Alert_ST[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Traffic_Alert_ST_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Traffic_Alert_ST_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Traffic_Alert_ST_SeqHelper.type();
}
}
