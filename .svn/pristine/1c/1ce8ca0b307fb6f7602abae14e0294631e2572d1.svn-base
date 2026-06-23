/**
 * 
 */
package com.webmethods.caf.runreceiptbatch;

/**
 * @author John
 *
 */

import javax.portlet.PortletPreferences;

public class RunReceiptBatch  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_receiptbatching steps_ui_receiptbatching = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public RunReceiptBatch() {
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

	public com.webmethods.caf.Steps_ui_receiptbatching getSteps_ui_receiptbatching()  {
		if (steps_ui_receiptbatching == null) {
		    steps_ui_receiptbatching = (com.webmethods.caf.Steps_ui_receiptbatching)resolveExpression("#{Steps_ui_receiptbatching}");
		}
		return steps_ui_receiptbatching;
	}
}