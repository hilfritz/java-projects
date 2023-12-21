package itransport.tem.common.emas.eevms;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public final class EETemplate {
	private static final Log LOG = LogFactory.getLog(EETemplate.class);

	private String templateId;

	public EETemplate() {
	}

	public EETemplate(final String templateId) {
		setTemplateId(templateId);
	}

	public void setTemplateId(final String templateId) {
		this.templateId = templateId;
	}

	public String getTemplateId() {
		return this.templateId;
	}
}
