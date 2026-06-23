package com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.getjobrunlog_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.getjobrunlog_wsd.IgetJobRunLog_WSD_PortType.FS_getJobRunLog.
 */
@ManagedBean(name = "getjobrunlog")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class Getjobrunlog extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 550777445023833088L;

	/**
	 * Default constructor
	 */
	public Getjobrunlog() {
		super(com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.getjobrunlog_wsd.IgetJobRunLog_WSD_PortType.class, // port type proxy class
			"FS_getJobRunLog", // method to invoke
			new String[] { "fs_getjobrunlog", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.getjobrunlog_wsd.FS_getJobRunLog.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getJobRunLog_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getJobRunLog_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.getjobrunlog_wsd.FS_getJobRunLogResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 9148515882322032640L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.getjobrunlog_wsd.FS_getJobRunLog fs_getjobrunlog  = new  com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.getjobrunlog_wsd.FS_getJobRunLog() ;

		public com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.getjobrunlog_wsd.FS_getJobRunLog getFs_getjobrunlog() {
			return fs_getjobrunlog;
		}

		public void setFs_getjobrunlog(com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.getjobrunlog_wsd.FS_getJobRunLog fs_getjobrunlog) {
			this.fs_getjobrunlog = fs_getjobrunlog;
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
	public com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.getjobrunlog_wsd.FS_getJobRunLogResponse getResult() {
		return (com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.getjobrunlog_wsd.FS_getJobRunLogResponse)result;
	}
	

		
}