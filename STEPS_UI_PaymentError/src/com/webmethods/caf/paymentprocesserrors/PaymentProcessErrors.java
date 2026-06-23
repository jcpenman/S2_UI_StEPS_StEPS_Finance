/**
 * 
 */
package com.webmethods.caf.paymentprocesserrors;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class PaymentProcessErrors  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_paymenterror steps_ui_paymenterror = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public PaymentProcessErrors() {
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

	public com.webmethods.caf.Steps_ui_paymenterror getSteps_ui_paymenterror()  {
		if (steps_ui_paymenterror == null) {
		    steps_ui_paymenterror = (com.webmethods.caf.Steps_ui_paymenterror)resolveExpression("#{Steps_ui_paymenterror}");
		}
		return steps_ui_paymenterror;
	}
}