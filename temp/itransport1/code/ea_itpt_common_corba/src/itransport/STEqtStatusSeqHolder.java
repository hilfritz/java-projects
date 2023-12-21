package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::STEqtStatusSeq
 * <li> <b>Repository Id</b> IDL:itransport/STEqtStatusSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.STEqtStatus&gt STEqtStatusSeq;
 * </pre>
 */
public final class STEqtStatusSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.STEqtStatus[] value;

public STEqtStatusSeqHolder () {
}

public STEqtStatusSeqHolder (final itransport.STEqtStatus[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.STEqtStatusSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.STEqtStatusSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.STEqtStatusSeqHelper.type();
}
}
