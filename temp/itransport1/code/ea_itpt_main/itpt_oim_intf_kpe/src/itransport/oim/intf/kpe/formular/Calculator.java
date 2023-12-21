package itransport.oim.intf.kpe.formular;

import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.oim.intf.kpe.util.Constant;
import itransport.utils.StringUtil;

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

final class Calculator {
    /**
     * calculate real value based on the template and dataObject passed in
     * 
     * @param locationDetail
     *            String Location Detail
     * @param value
     *            float
     * @return int
     * */
    static float calculate(String locationDetail, float value) {
        Template template = BeanFactory.getIFormularEngine().getTemplate(locationDetail);
        
        String[] plus = template.getPlus();
        String[] minus = template.getMinus();
        
        int index = 0;
        if (plus != null)
            index = plus.length;
        String upper = null;
        float result = template.getStaticValue();
        
        for (int i = 0; i < index; i++) {
            upper = plus[i].toUpperCase();
            if (upper.equals(Constant.FORMULAR_K)) {
                result += value;
                return result;
            }
        }
        
        index = 0;
        if (minus != null)
            index = minus.length;
        for (int i = 0; i < index; i++) {
            upper = minus[i].toUpperCase();
            if (upper.equals(Constant.FORMULAR_K)) {
                result -= value;
                return result;
            }
        }
        return result;
    }
    
    /**
     * calculate the template's static value
     * 
     * @param template
     *            Template
     * */
    static void calculate(Template template) {
        String[] plus = template.getPlus();
        String[] minus = template.getMinus();
        float staticValue = 0;
        // TODO: calculate the static value
        
        int index = 0;
        if (plus != null)
            index = plus.length;
        String upper = null;
        String[] temp = null;
        
        // handle plus value
        for (int i = 0; i < index; i++) {
            upper = plus[i].toUpperCase();
            
            if (upper.equals(Constant.FORMULAR_R))
                staticValue += template.getKPEITMapping().getItptRefKM();
            
            if (upper.startsWith(Constant.FORMULAR_L)) {
                temp = StringUtil.split(upper, Constant.FORMULAR_REF_SEPERATOR, true);
                if (temp.length > 1)
                    staticValue += (TemplateManager.getInstance().getTemplate(TemplateHelper.getLocDetail(temp[1]
                            .trim()))).getKPEITMapping().getSlipLen();
                else
                    staticValue += template.getKPEITMapping().getSlipLen();
            }
        }
        
        // handle minus value
        index = 0;
        if (minus != null)
            index = minus.length;
        for (int j = 0; j < index; j++) {
            upper = minus[j].toUpperCase();
            if (upper.equals(Constant.FORMULAR_R))
                staticValue -= template.getKPEITMapping().getItptRefKM();
            
            if (upper.startsWith(Constant.FORMULAR_L)) {
                temp = StringUtil.split(upper, Constant.FORMULAR_REF_SEPERATOR, true);
                
                if (temp.length > 1)
                    staticValue -= (TemplateManager.getInstance().getTemplate(TemplateHelper.getLocDetail(temp[1]
                            .trim()))).getKPEITMapping().getSlipLen();
                else
                    staticValue -= template.getKPEITMapping().getSlipLen();
            }
        }
        
        template.setStaticValue(staticValue);
    }
}