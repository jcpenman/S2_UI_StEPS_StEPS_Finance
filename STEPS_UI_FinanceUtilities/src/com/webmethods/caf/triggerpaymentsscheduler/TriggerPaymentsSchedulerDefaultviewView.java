/**
 * 
 */
package com.webmethods.caf.triggerpaymentsscheduler;

/**
 * @author Paddy
 *
 */

public class TriggerPaymentsSchedulerDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.triggerpaymentsscheduler.TriggerPaymentsScheduler triggerPaymentsScheduler = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.paymentsscheduler_wsd.PaymentsScheduler_WSC paymentsScheduler = null;
	private static final String[][] PAYMENTSSCHEDULER_PROPERTY_BINDINGS = new String[][] {
		{"#{paymentsScheduler.authCredentials.requiresAuth}", "true"},
		{"#{paymentsScheduler.autoRefresh}", "false"},
		{"#{paymentsScheduler.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.Shared.WSD:paymentsScheduler_WSD"},
		{"#{paymentsScheduler.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{paymentsScheduler.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

		} catch (Exception e) {
			error(e);
			log(e);
		}	
		return null;
	}

	/**
	 * getTriggerPaymentsScheduler() - get trigger payments scheduler WSDL
	 * 
	 * @return triggerPaymentsScheduler - TriggerPaymentsScheduler
	 */	
	public com.webmethods.caf.triggerpaymentsscheduler.TriggerPaymentsScheduler getTriggerPaymentsScheduler()  {
		if (triggerPaymentsScheduler == null) {
		    triggerPaymentsScheduler = (com.webmethods.caf.triggerpaymentsscheduler.TriggerPaymentsScheduler)resolveExpression("#{TriggerPaymentsScheduler}");
		}
		return triggerPaymentsScheduler;
	}

	/**
	 * getPaymentsScheduler() - get payments scheduler WSDL
	 * 
	 * @return paymentsScheduler - PaymentsScheduler_WSC
	 */	
	public com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.paymentsscheduler_wsd.PaymentsScheduler_WSC getPaymentsScheduler()  {
		if (paymentsScheduler == null) {
		    paymentsScheduler = (com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.paymentsscheduler_wsd.PaymentsScheduler_WSC)resolveExpression("#{PaymentsScheduler}");
		}
	
	    resolveDataBinding(PAYMENTSSCHEDULER_PROPERTY_BINDINGS, paymentsScheduler, "paymentsScheduler", false, false);
		return paymentsScheduler;
	}
	
}