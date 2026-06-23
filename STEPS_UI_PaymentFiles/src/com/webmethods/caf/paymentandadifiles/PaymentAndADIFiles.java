/**
 * 
 */
package com.webmethods.caf.paymentandadifiles;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "PaymentAndADIFiles")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "PaymentAndADIFiles", beanType = BeanType.PORTLET)
public class PaymentAndADIFiles  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_paymentfiles steps_ui_paymentfiles = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public PaymentAndADIFiles() {
		super(PREFERENCES_NAMES);
	}
	
	/**
	 * Call this method in order to persist
	 * Portlet preferences
	 */
	public void storePreferences() throws Exception {
		updatePreferences();
		PortletPreferences preferences = getPreferences();
		preferences.store();
	}

	public com.webmethods.caf.Steps_ui_paymentfiles getSteps_ui_paymentfiles()  {
		if (steps_ui_paymentfiles == null) {
		    steps_ui_paymentfiles = (com.webmethods.caf.Steps_ui_paymentfiles)resolveExpression("#{Steps_ui_paymentfiles}");
		}
		return steps_ui_paymentfiles;
	}
}