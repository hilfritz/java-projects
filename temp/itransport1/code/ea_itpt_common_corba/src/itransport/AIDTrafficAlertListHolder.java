package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::AIDTrafficAlertList
 * <li> <b>Repository Id</b> IDL:itransport/AIDTrafficAlertList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structAIDTrafficAlert&gt AIDTrafficAlertList;
 * </pre>
 */
public final class AIDTrafficAlertListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structAIDTrafficAlert[] value;

public AIDTrafficAlertListHolder () {
}

public AIDTrafficAlertListHolder (final itransport.structAIDTrafficAlert[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.AIDTrafficAlertListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.AIDTrafficAlertListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.AIDTrafficAlertListHelper.type();
}
}
