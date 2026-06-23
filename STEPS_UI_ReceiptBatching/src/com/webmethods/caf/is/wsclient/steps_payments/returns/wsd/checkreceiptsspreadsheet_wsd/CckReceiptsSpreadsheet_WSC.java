package com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.checkreceiptsspreadsheet_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.checkreceiptsspreadsheet_wsd.ICheckReceiptsSpreadsheet_WSD_PortType.CheckReceiptsSpreadsheet.
 */
public class CckReceiptsSpreadsheet_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8090857792365818880L;

	/**
	 * Default constructor
	 */
	public CckReceiptsSpreadsheet_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.checkreceiptsspreadsheet_wsd.ICheckReceiptsSpreadsheet_WSD_PortType.class, // port type proxy class
			"CheckReceiptsSpreadsheet", // method to invoke
			new String[] { "checkReceiptsSpreadsheet", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.checkreceiptsspreadsheet_wsd.CheckReceiptsSpreadsheet.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:CheckReceiptsSpreadsheet_WSD.wsdl");
		setMapUrls(new String[] { "classpath:CheckReceiptsSpreadsheet_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.checkreceiptsspreadsheet_wsd.CheckReceiptsSpreadsheetResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4058202969986422784L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.checkreceiptsspreadsheet_wsd.CheckReceiptsSpreadsheet checkReceiptsSpreadsheet  = new  com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.checkreceiptsspreadsheet_wsd.CheckReceiptsSpreadsheet() ;

		public com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.checkreceiptsspreadsheet_wsd.CheckReceiptsSpreadsheet getCheckReceiptsSpreadsheet() {
			return checkReceiptsSpreadsheet;
		}

		public void setCheckReceiptsSpreadsheet(com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.checkreceiptsspreadsheet_wsd.CheckReceiptsSpreadsheet checkReceiptsSpreadsheet) {
			this.checkReceiptsSpreadsheet = checkReceiptsSpreadsheet;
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
	public com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.checkreceiptsspreadsheet_wsd.CheckReceiptsSpreadsheetResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.checkreceiptsspreadsheet_wsd.CheckReceiptsSpreadsheetResponse)result;
	}
	

		
}