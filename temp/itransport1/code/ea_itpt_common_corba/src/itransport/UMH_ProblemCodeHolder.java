package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_ProblemCode
 * <li> <b>Repository Id</b> IDL:itransport/UMH_ProblemCode:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_ProblemCode {
  ...
};
 * </pre>
 */
public final class UMH_ProblemCodeHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UMH_ProblemCode value;

public UMH_ProblemCodeHolder () {
}

public UMH_ProblemCodeHolder (final itransport.UMH_ProblemCode _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UMH_ProblemCodeHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UMH_ProblemCodeHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UMH_ProblemCodeHelper.type();
}
}
