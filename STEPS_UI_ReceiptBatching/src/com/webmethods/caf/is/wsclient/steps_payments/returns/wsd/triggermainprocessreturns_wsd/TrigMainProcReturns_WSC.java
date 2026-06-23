package com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.triggermainprocessreturns_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.triggermainprocessreturns_wsd.ITriggerMainProcessReturns_WSD_PortType.TriggerMainProcessReturns.
 */
public class TrigMainProcReturns_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8266851872103537664L;

	/**
	 * Default constructor
	 */
	public TrigMainProcReturns_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.triggermainprocessreturns_wsd.ITriggerMainProcessReturns_WSD_PortType.class, // port type proxy class
			"TriggerMainProcessReturns", // method to invoke
			new String[] { "triggerMainProcessReturns", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.triggermainprocessreturns_wsd.TriggerMainProcessReturns.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:TriggerMainProcessReturns_WSD.wsdl");
		setMapUrls(new String[] { "classpath:TriggerMainProcessReturns_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.triggermainprocessreturns_wsd.TriggerMainProcessReturnsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2523253924398423040L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.triggermainprocessreturns_wsd.TriggerMainProcessReturns triggerMainProcessReturns  = new  com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.triggermainprocessreturns_wsd.TriggerMainProcessReturns() ;

		public com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.triggermainprocessreturns_wsd.TriggerMainProcessReturns getTriggerMainProcessReturns() {
			return triggerMainProcessReturns;
		}

		public void setTriggerMainProcessReturns(com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.triggermainprocessreturns_wsd.TriggerMainProcessReturns triggerMainProcessReturns) {
			this.triggerMainProcessReturns = triggerMainProcessReturns;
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
	public com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.triggermainprocessreturns_wsd.TriggerMainProcessReturnsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.triggermainprocessreturns_wsd.TriggerMainProcessReturnsResponse)result;
	}
	

		
}