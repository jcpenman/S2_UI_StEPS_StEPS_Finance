/**
 * 
 */
package com.webmethods.caf.paymentvalidationerrors;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class PaymentValidationErrors  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_ui_paymenterror steps_ui_paymenterror = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"processedError"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public PaymentValidationErrors() {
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

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getProcessedError() throws Exception {
		return (String) getPreferenceValue("processedError", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setProcessedError(String processedError) throws Exception {
		setPreferenceValue("processedError", processedError);
	}
}