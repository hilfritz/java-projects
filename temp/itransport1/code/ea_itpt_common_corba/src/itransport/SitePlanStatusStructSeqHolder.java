package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SitePlanStatusStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SitePlanStatusStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SitePlanStatusStruct&gt SitePlanStatusStructSeq;
 * </pre>
 */
public final class SitePlanStatusStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SitePlanStatusStruct[] value;

public SitePlanStatusStructSeqHolder () {
}

public SitePlanStatusStructSeqHolder (final itransport.SitePlanStatusStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SitePlanStatusStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SitePlanStatusStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SitePlanStatusStructSeqHelper.type();
}
}
