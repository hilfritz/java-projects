package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Reading_Alarm_Fire
 * <li> <b>Repository Id</b> IDL:itransport/Reading_Alarm_Fire:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Reading_Alarm_Fire {
  ...
};
 * </pre>
 */
public final class Reading_Alarm_FireHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Reading_Alarm_Fire value;

public Reading_Alarm_FireHolder () {
}

public Reading_Alarm_FireHolder (final itransport.Reading_Alarm_Fire _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Reading_Alarm_FireHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Reading_Alarm_FireHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Reading_Alarm_FireHelper.type();
}
}
