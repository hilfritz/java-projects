package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Reading_Alarm_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Reading_Alarm_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Reading_Alarm&gt Reading_Alarm_Seq;
 * </pre>
 */
public final class Reading_Alarm_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Reading_Alarm[] value;

public Reading_Alarm_SeqHolder () {
}

public Reading_Alarm_SeqHolder (final itransport.Reading_Alarm[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Reading_Alarm_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Reading_Alarm_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Reading_Alarm_SeqHelper.type();
}
}
