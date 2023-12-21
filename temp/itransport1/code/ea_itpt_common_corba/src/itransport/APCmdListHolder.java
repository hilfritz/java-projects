package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::APCmdList
 * <li> <b>Repository Id</b> IDL:itransport/APCmdList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structAPCmd&gt APCmdList;
 * </pre>
 */
public final class APCmdListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structAPCmd[] value;

public APCmdListHolder () {
}

public APCmdListHolder (final itransport.structAPCmd[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.APCmdListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.APCmdListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.APCmdListHelper.type();
}
}
