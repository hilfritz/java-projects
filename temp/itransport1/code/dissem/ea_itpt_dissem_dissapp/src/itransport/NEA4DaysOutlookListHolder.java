package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::NEA4DaysOutlookList
 * <li> <b>Repository Id</b> IDL:itransport/NEA4DaysOutlookList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structNEA4DaysOutlook&gt NEA4DaysOutlookList;
 * </pre>
 */
public final class NEA4DaysOutlookListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structNEA4DaysOutlook[] value;

public NEA4DaysOutlookListHolder () {
}

public NEA4DaysOutlookListHolder (final itransport.structNEA4DaysOutlook[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.NEA4DaysOutlookListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.NEA4DaysOutlookListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.NEA4DaysOutlookListHelper.type();
}
}
