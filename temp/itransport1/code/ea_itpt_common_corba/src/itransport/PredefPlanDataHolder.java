package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PredefPlanData
 * <li> <b>Repository Id</b> IDL:itransport/PredefPlanData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PredefPlanData {
  ...
};
 * </pre>
 */
public final class PredefPlanDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PredefPlanData value;

public PredefPlanDataHolder () {
}

public PredefPlanDataHolder (final itransport.PredefPlanData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PredefPlanDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PredefPlanDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PredefPlanDataHelper.type();
}
}
