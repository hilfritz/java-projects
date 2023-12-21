// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:26 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   DissemGUI.java

package itransport.tim.diss;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Referenced classes of package itransport.tim.diss:
//            DissemGUI

class DissemGUI_mMenuFileExit__actionAdapter
    implements ActionListener
{

    DissemGUI adaptee;

    DissemGUI_mMenuFileExit__actionAdapter(DissemGUI adaptee)
    {
        this.adaptee = adaptee;
    }

    public void actionPerformed(ActionEvent e)
    {
        adaptee.mMenuFileExit__actionPerformed(e);
    }
}