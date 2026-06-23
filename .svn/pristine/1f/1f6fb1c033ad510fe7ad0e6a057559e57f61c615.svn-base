/**
 * 
 */
package com.webmethods.caf.receiptbatching;

/**
 * @author John
 *
 */

import javax.portlet.PortletPreferences;

public class ReceiptBatching  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_receiptbatching steps_ui_receiptbatching = null;
	private static final String[][] GETSTUDAWARDTYPE_PROPERTY_BINDINGS = new String[][] {
		{"#{GetStudAwardType.authCredentials.requiresAuth}", "true"},
	};
	private static final String[][] STUDAWARDTYPEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{StudAwardTypeProvider.rowVariable}", "awardTypeReturnDD"},
		{"#{StudAwardTypeProvider.valueBinding}", "#{awardTypeReturnDD.value}"},
		{"#{StudAwardTypeProvider.labelBinding}", "#{awardTypeReturnDD.value}"},
		{"#{StudAwardTypeProvider.array}", "#{ReceiptBatchingDefaultviewView.getStudAwardType.result.awardTypeReturnDD}"},
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public ReceiptBatching() {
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