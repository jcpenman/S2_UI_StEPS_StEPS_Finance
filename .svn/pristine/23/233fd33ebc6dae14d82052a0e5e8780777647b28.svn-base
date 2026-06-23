package com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.removefiles_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.removefiles_wsd.IremoveFiles_WSD_PortType.removePaymentFile.
 */
@ManagedBean(name = "RemovePaymentFile")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class RemovePaymentFile_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2754355111581989888L;

	/**
	 * Default constructor
	 */
	public RemovePaymentFile_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.removefiles_wsd.IremoveFiles_WSD_PortType.class, // port type proxy class
			"removePaymentFile", // method to invoke
			new String[] { "removePaymentFile", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.removefiles_wsd.removePaymentFile.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:removeFiles_WSD.wsdl");
		setMapUrls(new String[] { "classpath:removeFiles_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.removefiles_wsd.removePaymentFileResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1308796217916086272L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.removefiles_wsd.removePaymentFile removePaymentFile  = new  com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.removefiles_wsd.removePaymentFile() ;

		public com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.removefiles_wsd.removePaymentFile getRemovePaymentFile() {
			return removePaymentFile;
		}

		public void setRemovePaymentFile(com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.removefiles_wsd.removePaymentFile removePaymentFile) {
			this.removePaymentFile = removePaymentFile;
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
	public com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.removefiles_wsd.removePaymentFileResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.removefiles_wsd.removePaymentFileResponse)result;
	}
	

		
}