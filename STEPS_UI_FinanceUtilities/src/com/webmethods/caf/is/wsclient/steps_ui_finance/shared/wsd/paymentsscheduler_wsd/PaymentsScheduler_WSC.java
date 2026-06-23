package com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.paymentsscheduler_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.paymentsscheduler_wsd.IpaymentsScheduler_WSD_PortType.paymentsScheduler.
 */
public class PaymentsScheduler_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4709879897776729088L;

	/**
	 * Default constructor
	 */
	public PaymentsScheduler_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.paymentsscheduler_wsd.IpaymentsScheduler_WSD_PortType.class, // port type proxy class
			"paymentsScheduler", // method to invoke
			new String[] { "paymentsScheduler", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.paymentsscheduler_wsd.paymentsScheduler.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:paymentsScheduler_WSD.wsdl");
		setMapUrls(new String[] { "classpath:paymentsScheduler_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.paymentsscheduler_wsd.paymentsSchedulerResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1681556965325745152L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.paymentsscheduler_wsd.paymentsScheduler paymentsScheduler  = new  com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.paymentsscheduler_wsd.paymentsScheduler() ;

		public com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.paymentsscheduler_wsd.paymentsScheduler getPaymentsScheduler() {
			return paymentsScheduler;
		}

		public void setPaymentsScheduler(com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.paymentsscheduler_wsd.paymentsScheduler paymentsScheduler) {
			this.paymentsScheduler = paymentsScheduler;
		} 	
		
	}
	
	
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.paymentsscheduler_wsd.paymentsSchedulerResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.paymentsscheduler_wsd.paymentsSchedulerResponse)result;
	}
	

		
}