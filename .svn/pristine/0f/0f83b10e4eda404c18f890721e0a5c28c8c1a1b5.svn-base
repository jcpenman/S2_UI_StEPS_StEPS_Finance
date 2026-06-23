package com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.getfiles_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.getfiles_wsd.IgetFiles_WSD_PortType.getUnprocessedPaymentFiles.
 */
@ManagedBean(name = "GetUnprocessedPaymentFiles")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetUnprocessedPaymentFiles_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4334858417222752256L;

	/**
	 * Default constructor
	 */
	public GetUnprocessedPaymentFiles_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.getfiles_wsd.IgetFiles_WSD_PortType.class, // port type proxy class
			"getUnprocessedPaymentFiles", // method to invoke
			new String[] { "getUnprocessedPaymentFiles", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.getfiles_wsd.getUnprocessedPaymentFiles.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getFiles_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getFiles_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.getfiles_wsd.getUnprocessedPaymentFilesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3964796316103735296L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.getfiles_wsd.getUnprocessedPaymentFiles getUnprocessedPaymentFiles  = new  com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.getfiles_wsd.getUnprocessedPaymentFiles() ;

		public com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.getfiles_wsd.getUnprocessedPaymentFiles getGetUnprocessedPaymentFiles() {
			return getUnprocessedPaymentFiles;
		}

		public void setGetUnprocessedPaymentFiles(com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.getfiles_wsd.getUnprocessedPaymentFiles getUnprocessedPaymentFiles) {
			this.getUnprocessedPaymentFiles = getUnprocessedPaymentFiles;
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
	public com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.getfiles_wsd.getUnprocessedPaymentFilesResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.getfiles_wsd.getUnprocessedPaymentFilesResponse)result;
	}
	

		
}