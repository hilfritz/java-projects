
package system.database;

import java.lang.reflect.Field;
import java.util.LinkedList;
import java.util.List;
import org.apache.log4j.Logger;
import org.omg.CORBA.portable.IDLEntity;
import system.events.Console;

public class processIntfData {
    
    /* Log Constant for System Application */
    public final static Logger writeLog = Logger.getLogger("SystemApplicationLog");

    public static itransportEA.EAPageData[] processEAPageData(String pgMode, 
            String tmpltID, String grphcContent, String pictoID, String colorID, 
            String lineText){
        
        List<IDLEntity> getPageData = new LinkedList<IDLEntity>();
        List<IDLEntity> getLineData = new LinkedList<IDLEntity>();

        String getAllPictos = pictoID;
        String getAllGraphic = grphcContent;
        
        String getAllColorID = colorID;
        String getAllLineText = lineText;

        String[] splitPageModeItems = pgMode.split("~");
        
        String[] splitTemplateItems = tmpltID.split("~");
        
        String[] splitPictoTildeItems = getAllPictos.split("~");
        String[] splitGraphicTildeItems = getAllGraphic.split("~");
        
        String[] splitColorIDTildeItems = getAllColorID.split("~");
        String[] splitLineTextTildeItems = getAllLineText.split("~");

        for(int tilde=0; tilde<splitPictoTildeItems.length; tilde++){
            
            /* Construct the EA Page */
            itransportEA.EAPageData node1 = new itransportEA.EAPageData();
            node1.pageMode = Byte.parseByte(splitPageModeItems[tilde]);
            node1.templateID = Short.parseShort(splitTemplateItems[tilde]);
            
            /* Split all grave accent items under the graphic contents */
            String[] splitGraveAccentGraphic = splitGraphicTildeItems[tilde].split("`");
            
            byte[] getGraveAccentGraphics = new byte[splitGraveAccentGraphic.length];

            for(int x=0; x<splitGraveAccentGraphic.length; x++){
                getGraveAccentGraphics[0] = Byte.parseByte(splitGraveAccentGraphic[0]);
            }
            
            node1.graphicContents = getGraveAccentGraphics;
            
            
            /* Split all grave accent items under the picto id */
            String[] splitGraveAccentPicto = splitPictoTildeItems[tilde].split("`");
            
            short[] getGraveAccentPictos = new short[splitGraveAccentPicto.length];

            for(int x=0; x<splitGraveAccentPicto.length; x++){
                getGraveAccentPictos[0] = Short.parseShort(splitGraveAccentPicto[0]);
            }

            node1.pictoID = getGraveAccentPictos;
            
            
            /* Split all grave accent items under the color id */
            String[] splitGraveAccentColor = splitColorIDTildeItems[tilde].split("`");
            String[] splitGraveAccentLine = splitLineTextTildeItems[tilde].split("`");
            
            for(int x=0; x<splitGraveAccentColor.length; x++){
                itransportEA.LineTextData node2 = new itransportEA.LineTextData();
                node2.colorMsg = splitGraveAccentColor[x];
                node2.textMsg = splitGraveAccentLine[x];
                getLineData.add(node2);
            }

            itransportEA.LineTextData[] arrayLineTextData = 
                    ((itransportEA.LineTextData[])getLineData.toArray(
                                    (new itransportEA.LineTextData[0])));
            
            node1.lineSeq = arrayLineTextData;
            
            getPageData.add(node1);
        }
        
        itransportEA.EAPageData[] arrayPageData = 
                ((itransportEA.EAPageData[])getPageData.toArray(
                                (new itransportEA.EAPageData[0])));
        
        return arrayPageData;
    }
    
    public static itransportEA.PGSPageData[] processPGSPageData(String colorID, 
            String lineText){
        
        List<IDLEntity> getPageData = new LinkedList<IDLEntity>();
        List<IDLEntity> getLineData = new LinkedList<IDLEntity>();
        
        String getAllColorID = colorID;
        String getAllLineText = lineText;
        
        String[] splitColorIDTildeItems = getAllColorID.split("~");
        String[] splitLineTextTildeItems = getAllLineText.split("~");

        for(int tilde=0; tilde<splitColorIDTildeItems.length; tilde++){
            
            /* Construct the EA Page */
            itransportEA.PGSPageData node1 = new itransportEA.PGSPageData();
            
            /* Split all grave accent items under the color id */
            String[] splitGraveAccentColor = splitColorIDTildeItems[tilde].split("`");
            String[] splitGraveAccentLine = splitLineTextTildeItems[tilde].split("`");
            
            for(int x=0; x<splitGraveAccentColor.length; x++){
                itransportEA.LineTextData node2 = new itransportEA.LineTextData();
                node2.colorMsg = splitGraveAccentColor[x];
                node2.textMsg = splitGraveAccentLine[x];
                getLineData.add(node2);
            }

            itransportEA.LineTextData[] arrayLineTextData = 
                    ((itransportEA.LineTextData[])getLineData.toArray(
                                    (new itransportEA.LineTextData[0])));
            
            node1.lineSeq = arrayLineTextData;
            
            getPageData.add(node1);
        }
        
        itransportEA.PGSPageData[] arrayPGSPageData = 
                ((itransportEA.PGSPageData[])getPageData.toArray(
                                (new itransportEA.PGSPageData[0])));
        
        return arrayPGSPageData;
    }
    
    public static void processDisplayInfo(IDLEntity arg0) 
            throws Exception{

        Console.writeLogInfo("######## Start of "+arg0.getClass().getCanonicalName()+" Data #######");
        Class<? extends IDLEntity> cls = arg0.getClass();

        Console.writeLogInfo("---------------------------------");

        for(Field mt:arg0.getClass().getDeclaredFields()){
                try{ 
                    cls.getDeclaredField(mt.getName()).setAccessible(true);
                    if (!(("_printMap".equals(mt.getName())) || ("_cmpMap".equals(mt.getName())))) {
                        Console.writeLogInfo(mt.getName()+" = "+cls.getDeclaredField(mt.getName()).get(arg0));
                    }
                } catch (Exception ex) {
                        writeLog.error("Error in DataFields "+ex.getMessage());
                }
        }
        Console.writeLogInfo("######## End of "+arg0.getClass().getName()+" Data #######");
    }
}
