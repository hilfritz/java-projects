// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:25 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   structIFMIRHolder.java

package itransport;

import org.omg.CORBA.TypeCode;
import org.omg.CORBA.portable.*;

// Referenced classes of package itransport:
//            structIFMIRHelper, structIFMIR

public final class structIFMIRHolder
    implements Streamable
{

    public structIFMIR value;

    public structIFMIRHolder()
    {
    }

    public structIFMIRHolder(structIFMIR _vis_value)
    {
        value = _vis_value;
    }

    public void _read(InputStream input)
    {
        value = structIFMIRHelper.read(input);
    }

    public void _write(OutputStream output)
    {
        structIFMIRHelper.write(output, value);
    }

    public TypeCode _type()
    {
        return structIFMIRHelper.type();
    }
}