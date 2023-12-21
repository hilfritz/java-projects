package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PhaseSplitDetailStruct
 * <li> <b>Repository Id</b> IDL:itransport/PhaseSplitDetailStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PhaseSplitDetailStruct {
  ...
};
 * </pre>
 */
public final class PhaseSplitDetailStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PhaseSplitDetailStruct value;

public PhaseSplitDetailStructHolder () {
}

public PhaseSplitDetailStructHolder (final itransport.PhaseSplitDetailStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PhaseSplitDetailStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PhaseSplitDetailStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PhaseSplitDetailStructHelper.type();
}
}
