package com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd.IremovePaymentError_WSD_PortType.removePaymentError.
 */
public class RemovePaymentErrorPVE_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6700334630855371776L;

	/**
	 * Default constructor
	 */
	public RemovePaymentErrorPVE_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd.IremovePaymentError_WSD_PortType.class, // port type proxy class
			"removePaymentError", // method to invoke
			new String[] { "removePaymentError", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd.removePaymentError.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:removePaymentError_WSD.wsdl");
		setMapUrls(new String[] { "classpath:removePaymentError_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd.removePaymentErrorResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4465545791482689536L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd.removePaymentError removePaymentError  = new  com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd.removePaymentError() ;

		public com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd.removePaymentError getRemovePaymentError() {
			return removePaymentError;
		}

		public void setRemovePaymentError(com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd.removePaymentError removePaymentError) {
			this.removePaymentError = removePaymentError;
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
	public com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd.removePaymentErrorResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd.removePaymentErrorResponse)result;
	}
	

		
}