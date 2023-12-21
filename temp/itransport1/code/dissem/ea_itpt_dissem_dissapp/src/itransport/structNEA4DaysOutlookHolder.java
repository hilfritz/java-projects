package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structNEA4DaysOutlook
 * <li> <b>Repository Id</b> IDL:itransport/structNEA4DaysOutlook:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structNEA4DaysOutlook {
  ...
};
 * </pre>
 */
public final class structNEA4DaysOutlookHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structNEA4DaysOutlook value;

public structNEA4DaysOutlookHolder () {
}

public structNEA4DaysOutlookHolder (final itransport.structNEA4DaysOutlook _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structNEA4DaysOutlookHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structNEA4DaysOutlookHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structNEA4DaysOutlookHelper.type();
}
}
