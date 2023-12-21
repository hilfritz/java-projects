package itransport.oim.intf.kpe.formular;

import itransport.oim.intf.kpe.persistent.operation.vo.KPEITMapping;
import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.utils.exception.SystemInitializedException;

import java.sql.SQLException;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: KPE Interface
 * </p>
 * <p>
 * Description: Handing of data transmission
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */

public class TemplateManager {
    // key : location detail, value : Template instance
    private static Map<String, Template> templates;
    private final static Logger log = Logger.getLogger(TemplateManager.class);
    private static TemplateManager manager = null;
    
    private TemplateManager() {
        templates = new Hashtable<String, Template>();
        this.load();
    }
    
    /**
     * get a TemplateManager object
     * 
     * @return TemplateManager
     * */
    public static TemplateManager getInstance() {
        if (manager == null) {
            manager = new TemplateManager();
        }
        return manager;
    }
    
    /**
     * load template from database and generate a map for reference mapping with
     * <p>
     * location detail
     * 
     * @exception SQLException
     * */
    public void load() {
        try {
            synchronized (templates) {
                List<KPEITMapping> list = BeanFactory.getOpeSearchDAO().listAllKPEITMapping();
                for (KPEITMapping mapping : list) {
                    this.fillInMap(mapping);
                }
            }
        } catch (Exception ex) {
            log.error("TemplateManager Initialized Error", ex);
            throw new SystemInitializedException(ex.getMessage());
        }
        
        log.info("load()-the size of template is: " + templates.size());
        
        /***Testing***/
        log.info("**********");
        String testLocDetail = "ccent_kpenstadiumrd";
        log.info("Try to find dir for locdetail: " + testLocDetail);
        log.info("The dir result is: " + getTemplate(testLocDetail).getKPEITMapping().getItptDir());
        
        String testLocDetail2 = "ccent_kpenkallangairportw";
        log.info("Try to find dir for locdetail: " + testLocDetail2);
        log.info("The dir result is: " + getTemplate(testLocDetail2).getKPEITMapping().getItptDir());
        
        String testLocDetail3 = "ccexi_kpesstadiumdr";
        log.info("Try to find dir for locdetail: " + testLocDetail3);
        log.info("The dir result is: " + getTemplate(testLocDetail3).getKPEITMapping().getItptDir());
        log.info("**********");
        /***Testing***/
    }
    
    /**
     * get a template object based on the key passed in.
     * 
     * @param key
     *            String
     * @return Template
     * */
    public Template getTemplate(String key) {
        return templates.get(key);
    }
    
    /**
     * total number of the template inside the map templates
     * 
     * @return int
     * */
    public int size() {
        return templates.size();
    }
    
    /**
     * remove a template from the map templates based on the key passed in
     * 
     * @param key
     *            String reference
     * @return Template
     * */
    public Template remove(String key) {
        return templates.remove(key);
    }
    
    /**
     * set staticValue for all templates inside map
     * */
    void setStaticValue() {
        for (Iterator<Template> it = templates.values().iterator(); it.hasNext();)
            Calculator.calculate((it.next()));
    }
    
    /**
     * clear the map templates
     * */
    void clear() {
        templates.clear();
    }
    
    private void fillInMap(KPEITMapping mapping) {
        // TODO: generate Template
        Template template = new Template();
        String minus = mapping.getFormularMinus();
        String plus = mapping.getFormularPlus();
        if (plus == null)
            template.setPlus(null);
        else
            template.setPlus(TemplateHelper.split(mapping.getFormularPlus()));
        
        if (minus == null)
            template.setMinus(null);
        else
            template.setMinus(TemplateHelper.split(mapping.getFormularMinus()));
        
        template.setKPEITMapping(mapping);
        TemplateHelper.getRefLocDetailMap().put(mapping.getSymbol(), mapping.getKpeLocDetail());
        templates.put(mapping.getKpeLocDetail(), template);
    }
}