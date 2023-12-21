package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_Dup_Alarm_List
 * <li> <b>Repository Id</b> IDL:itransport/UMH_Dup_Alarm_List:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.UMH_Dup_Alarm&gt UMH_Dup_Alarm_List;
 * </pre>
 */
public final class UMH_Dup_Alarm_ListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UMH_Dup_Alarm[] value;

public UMH_Dup_Alarm_ListHolder () {
}

public UMH_Dup_Alarm_ListHolder (final itransport.UMH_Dup_Alarm[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UMH_Dup_Alarm_ListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UMH_Dup_Alarm_ListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UMH_Dup_Alarm_ListHelper.type();
}
}
