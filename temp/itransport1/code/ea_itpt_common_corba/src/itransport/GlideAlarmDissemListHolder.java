package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::GlideAlarmDissemList
 * <li> <b>Repository Id</b> IDL:itransport/GlideAlarmDissemList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structGlideAlarmDissem&gt GlideAlarmDissemList;
 * </pre>
 */
public final class GlideAlarmDissemListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structGlideAlarmDissem[] value;

public GlideAlarmDissemListHolder () {
}

public GlideAlarmDissemListHolder (final itransport.structGlideAlarmDissem[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.GlideAlarmDissemListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.GlideAlarmDissemListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.GlideAlarmDissemListHelper.type();
}
}
