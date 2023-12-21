package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ITPT_UMH_ITSAlarmOpen
 * <li> <b>Repository Id</b> IDL:itransport/ITPT_UMH_ITSAlarmOpen:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ITPT_UMH_ITSAlarmOpen {
  ...
};
 * </pre>
 */
public final class ITPT_UMH_ITSAlarmOpenHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ITPT_UMH_ITSAlarmOpen value;

public ITPT_UMH_ITSAlarmOpenHolder () {
}

public ITPT_UMH_ITSAlarmOpenHolder (final itransport.ITPT_UMH_ITSAlarmOpen _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ITPT_UMH_ITSAlarmOpenHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ITPT_UMH_ITSAlarmOpenHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ITPT_UMH_ITSAlarmOpenHelper.type();
}
}
