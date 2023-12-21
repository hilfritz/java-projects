package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Reading_Alarm_PMCS
 * <li> <b>Repository Id</b> IDL:itransport/Reading_Alarm_PMCS:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Reading_Alarm_PMCS {
  ...
};
 * </pre>
 */
public final class Reading_Alarm_PMCSHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Reading_Alarm_PMCS value;

public Reading_Alarm_PMCSHolder () {
}

public Reading_Alarm_PMCSHolder (final itransport.Reading_Alarm_PMCS _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Reading_Alarm_PMCSHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Reading_Alarm_PMCSHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Reading_Alarm_PMCSHelper.type();
}
}
