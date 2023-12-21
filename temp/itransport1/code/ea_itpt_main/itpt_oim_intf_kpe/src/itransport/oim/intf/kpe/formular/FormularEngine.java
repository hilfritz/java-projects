package itransport.oim.intf.kpe.formular;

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

public class FormularEngine implements IFormularEngine {
    private static boolean started = false;
    // indicate whether it is the first time for engine to be started
    private static boolean initialized = true;
    private static TemplateManager manager = TemplateManager.getInstance();
    private final static Logger log = Logger.getLogger(FormularEngine.class);
    
    /**
     * check whether the engine is started
     * 
     * @return boolean
     * */
    @Override
    public synchronized boolean isStarted() {
        return started;
    }
    
    /**
     * start engine
     * */
    @Override
    public synchronized void start() {
        log.info("[IEngine]IFormularEngine start() started");
        if (started)
            return;
        
        if (!initialized)
            manager.load();
        else
            initialized = false;
        
        manager.setStaticValue();
        started = true;
        log.info("[IEngine]IFormularEngine start() end");
    }
    
    /**
     * stop engine
     * */
    @Override
    public synchronized void stop() {
        log.info("[IEngine]IFormularEngine stop() started");
        manager.clear();
        TemplateHelper.getRefLocDetailMap().clear();
        started = false;
        log.info("[IEngine]IFormularEngine stop() end");
    }
    
    /**
     * get value
     * 
     * @param key
     *            String template's key
     * @return float
     * */
    @Override
    public Template getTemplate(String key) {
        /*
         * synchronized(this){ if (!this.started) this.start(); }
         */
        this.start();
        return manager.getTemplate(key);
    }
}