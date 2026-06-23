/**
 * 
 */
package com.webmethods.caf.triggerpaymentsscheduler;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class TriggerPaymentsScheduler  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_financeutilities steps_ui_financeutilities = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public TriggerPaymentsScheduler() {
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

	public com.webmethods.caf.Steps_ui_financeutilities getSteps_ui_financeutilities()  {
		if (steps_ui_financeutilities == null) {
		    steps_ui_financeutilities = (com.webmethods.caf.Steps_ui_financeutilities)resolveExpression("#{Steps_ui_financeutilities}");
		}
		return steps_ui_financeutilities;
	}
}