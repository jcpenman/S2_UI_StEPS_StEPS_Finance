package com.webmethods.caf.is.wsclient.steps_ui_finance.paymentvalidationerrors.wsd.getpve_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_finance.paymentvalidationerrors.wsd.getpve_wsd.IgetPVE_WSD_PortType.getPaymentValidationErrors.
 */
public class GetPmtValidationErrors_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4892553503827944448L;

	/**
	 * Default constructor
	 */
	public GetPmtValidationErrors_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_finance.paymentvalidationerrors.wsd.getpve_wsd.IgetPVE_WSD_PortType.class, // port type proxy class
			"getPaymentValidationErrors", // method to invoke
			new String[] { "getPaymentValidationErrors", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_finance.paymentvalidationerrors.wsd.getpve_wsd.getPaymentValidationErrors.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getPVE_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getPVE_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_finance.paymentvalidationerrors.wsd.getpve_wsd.getPaymentValidationErrorsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2049908094501446656L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_finance.paymentvalidationerrors.wsd.getpve_wsd.getPaymentValidationErrors getPaymentValidationErrors  = new  com.webmethods.caf.is.wsclient.steps_ui_finance.paymentvalidationerrors.wsd.getpve_wsd.getPaymentValidationErrors() ;

		public com.webmethods.caf.is.wsclient.steps_ui_finance.paymentvalidationerrors.wsd.getpve_wsd.getPaymentValidationErrors getGetPaymentValidationErrors() {
			return getPaymentValidationErrors;
		}

		public void setGetPaymentValidationErrors(com.webmethods.caf.is.wsclient.steps_ui_finance.paymentvalidationerrors.wsd.getpve_wsd.getPaymentValidationErrors getPaymentValidationErrors) {
			this.getPaymentValidationErrors = getPaymentValidationErrors;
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
	public com.webmethods.caf.is.wsclient.steps_ui_finance.paymentvalidationerrors.wsd.getpve_wsd.getPaymentValidationErrorsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_finance.paymentvalidationerrors.wsd.getpve_wsd.getPaymentValidationErrorsResponse)result;
	}
	

		
}