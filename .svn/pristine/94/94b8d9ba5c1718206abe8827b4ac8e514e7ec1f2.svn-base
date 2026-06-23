/**
 * 
 */
package com.webmethods.caf.receipttransactions;

/**
 * @author John
 *
 */

import javax.portlet.PortletPreferences;

public class ReceiptTransactions  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_financetransaction steps_ui_financetransaction = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public ReceiptTransactions() {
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

	public com.webmethods.caf.Steps_ui_financetransaction getSteps_ui_financetransaction()  {
		if (steps_ui_financetransaction == null) {
		    steps_ui_financetransaction = (com.webmethods.caf.Steps_ui_financetransaction)resolveExpression("#{Steps_ui_financetransaction}");
		}
		return steps_ui_financetransaction;
	}
}