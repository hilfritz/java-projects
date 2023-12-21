package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ZoneCoverageSeq
 * <li> <b>Repository Id</b> IDL:itransport/ZoneCoverageSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ZoneCoverage&gt ZoneCoverageSeq;
 * </pre>
 */
public final class ZoneCoverageSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ZoneCoverage[] value;

public ZoneCoverageSeqHolder () {
}

public ZoneCoverageSeqHolder (final itransport.ZoneCoverage[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ZoneCoverageSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ZoneCoverageSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ZoneCoverageSeqHelper.type();
}
}
