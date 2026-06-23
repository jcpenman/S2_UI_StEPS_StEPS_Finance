/**
 * 
 */
package com.webmethods.caf.receiptbatching;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

import com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.batchreceiptmenu_wsd.AwardType;
import com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.batchreceiptmenu_wsd.Method;
import com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.batchreceiptmenu_wsd.PayeeType;
import com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.batchreceiptmenu_wsd.ReceiptType;
import com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.insertbatchpayments_wsd.Receipts;
import com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd.getPaymentsResponse;
import com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd.payerPayments;
import com.webmethods.caf.receiptbatching.Payment;
import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author John
 *
 */
public class ReceiptBatchingDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	 
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider validationMessagesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider payeeTypeProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider awardTypeProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider methodProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider receiptTypeProvider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider paymentsProvider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider batchreceiptsProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider studAwardTypeProvider = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudname_wsd.GetStudName_WSC getStudName = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getbatchreference_wsd.GetBatchReference_WSC getBatchReference = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.batchreceiptmenu_wsd.BatchReceiptMenu_WSC batchReceiptMenu = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd.GetPayments_WSC getPayments = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validatebatchdetails_wsd.ValidBtcDets_WSC validateBatchDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.insertbatchpayments_wsd.InBatchPayments_WSC insertBatchPayments = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validateaddreceipt_wsd.ValidateAddReceipt_WSC validateAddReceipt = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.checkstudentspayments_wsd.ChkStdPymts_WSC checkStudentsPayments = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.createadijournal_wsd.CreateADIJournal_WSC createADIJournal = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getpostlockedflag_wsc.CheckLockFile_WSC checkLockFile = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getnextbatchref_wsd.GetNextBatchRef_WSC getNextBatchRef_WSC = null;
	private com.webmethods.caf.receiptbatching.ReceiptBatching receiptBatching = null;
	private com.webmethods.caf.receiptbatching.BatchDetails batchDetails = null;
	private com.webmethods.caf.receiptbatching.ReceiptBatchingControl receiptBatchingControl = null;
	private com.webmethods.caf.receiptbatching.ClientSideError clientSideError = null;
	private com.webmethods.caf.receiptbatching.AddReceipt addReceipt = null;
	private com.webmethods.caf.receiptbatching.SearchCriteria searchCriteria = null;
	private com.webmethods.caf.receiptbatching.BatchReceipts batchReceipts = null;
	private com.webmethods.caf.receiptbatching.EditReceipt editReceipt = null;
	private static final String runReceiptBatchPortlet =  "steps.pages.application.finance.receiptbatching.runreceiptbatch";	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ValidationMessagesProvider.rowType}", "java.lang.String"},
		{"#{ValidationMessagesProvider.rowVariable}", "validationMessage"},
		{"#{ValidationMessagesProvider.rowIdBinding}", "#{validationMessage}"},
		{"#{ValidationMessagesProvider.list}", "#{ReceiptBatchingDefaultviewView.receiptBatchingControl.validationMessages}"},
	};
	private static final String[][] RECEIPTTYPEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{receiptTypeProvider.rowVariable}", "receiptType"},
		{"#{receiptTypeProvider.valueBinding}", "#{receiptType.key}"},
		{"#{receiptTypeProvider.labelBinding}", "#{receiptType.label}"},
		{"#{receiptTypeProvider.array}", "#{ReceiptBatchingDefaultviewView.batchReceiptMenu.result.dropDownValues.receiptType}"},
	};
	private static final String[][] PAYMENTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{PaymentsProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd.payerPayments"},
		{"#{PaymentsProvider.rowVariable}", "payment"},
		{"#{PaymentsProvider.rowIdBinding}", "#{payment.payer_payment_id}"},
		{"#{PaymentsProvider.array}", "#{ReceiptBatchingDefaultviewView.getPayments.result.payments}"},
	};
	private static final String[][] METHODPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{methodProvider.rowVariable}", "method"},
		{"#{methodProvider.valueBinding}", "#{method.key}"},
		{"#{methodProvider.labelBinding}", "#{method.label}"},
		{"#{methodProvider.array}", "#{ReceiptBatchingDefaultviewView.batchReceiptMenu.result.dropDownValues.method}"},
	};
	private static final String[][] AWARDTYPEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{awardTypeProvider.rowVariable}", "awardType"},
		{"#{awardTypeProvider.valueBinding}", "#{awardType.key}"},
		{"#{awardTypeProvider.labelBinding}", "#{awardType.label}"},
		{"#{awardTypeProvider.array}", "#{ReceiptBatchingDefaultviewView.batchReceiptMenu.result.dropDownValues.awardType}"},
	};
	private static final String[][] BATCHDETAILS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] BATCHRECEIPTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{BatchreceiptsProvider.rowType}", "com.webmethods.caf.receiptbatching.Payment"},
		{"#{BatchreceiptsProvider.rowVariable}", "payment"},
		{"#{BatchreceiptsProvider.rowIdBinding}", "#{payment.receipt_no}"},
		{"#{BatchreceiptsProvider.list}", "#{ReceiptBatchingDefaultviewView.batchReceipts.payments}"},
	};
	private static final String[][] ADDRECEIPT_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] SEARCHCRITERIA_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] BATCHRECEIPTS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] EDITRECEIPT_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] RECEIPTBATCHINGCONTROL_PROPERTY_BINDINGS = new String[][] {
		{"#{receiptBatchingControl.userId}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private java.lang.String runReceiptBatchScript;
	//private static final String[][] FINDPAYER_PROPERTY_BINDINGS = new String[][] {
	//};
	private static final String[][] PAYEETYPEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{payeeTypeProvider.rowVariable}", "payeeType"},
		{"#{payeeTypeProvider.valueBinding}", "#{payeeType.key}"},
		{"#{payeeTypeProvider.labelBinding}", "#{payeeType.label}"},
		{"#{payeeTypeProvider.array}", "#{ReceiptBatchingDefaultviewView.batchReceiptMenu.result.dropDownValues.payeeType}"},
		{"#{payeeTypeProvider.ascending}", "false"},
	};
	private static final String[][] STUDAWARDTYPEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{studAwardTypeProvider.rowVariable}", "awardType"},
		{"#{studAwardTypeProvider.valueBinding}", "#{awardType.key}"},
		{"#{studAwardTypeProvider.labelBinding}", "#{awardType.label}"},
		{"#{studAwardTypeProvider.array}", "#{ReceiptBatchingDefaultviewView.getStudAwardType.result.awardType}"},
	};
	private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudawardtype_wsd.GetStudAwardType_WSC getStudAwardType = null;
	private static final String[][] BATCHRECEIPTMENU_PROPERTY_BINDINGS = new String[][] {
		{"#{batchReceiptMenu.authCredentials.requiresAuth}", "true"},
		{"#{batchReceiptMenu.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.BatchReceipts.WSD:BatchReceiptMenu_WSD"},
		{"#{batchReceiptMenu.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{batchReceiptMenu.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] VALIDATEADDRECEIPT_PROPERTY_BINDINGS = new String[][] {
		{"#{validateAddReceipt.authCredentials.requiresAuth}", "true"},
		{"#{validateAddReceipt.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.BatchReceipts.WSD:validateAddReceipt_WSD"},
		{"#{validateAddReceipt.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{validateAddReceipt.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] CHECKSTUDENTSPAYMENTS_PROPERTY_BINDINGS = new String[][] {
		{"#{checkStudentsPayments.authCredentials.requiresAuth}", "true"},
		{"#{checkStudentsPayments.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.BatchReceipts.WSD:checkStudentsPayments_WSD"},
		{"#{checkStudentsPayments.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{checkStudentsPayments.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] CREATEADIJOURNAL_PROPERTY_BINDINGS = new String[][] {
		{"#{createADIJournal.authCredentials.requiresAuth}", "true"},
		{"#{createADIJournal.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.BatchReceipts.WSD:createADIJournal_WSD"},
		{"#{createADIJournal.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createADIJournal.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{createErrorTag.authCredentials.requiresAuth}", "true"},
		{"#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD"},
		{"#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETBATCHREFERENCE_PROPERTY_BINDINGS = new String[][] {
		{"#{getBatchReference.authCredentials.requiresAuth}", "true"},
		{"#{getBatchReference.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.BatchReceipts.WSD:getBatchReference_WSD"},
		{"#{getBatchReference.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getBatchReference.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETNEXTBATCHREF_WSC_PROPERTY_BINDINGS = new String[][] {
		{"#{getNextBatchRef_WSC.authCredentials.requiresAuth}", "true"},
		{"#{getNextBatchRef_WSC.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.BatchReceipts.WSD:getNextBatchRef_WSD"},
		{"#{getNextBatchRef_WSC.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getNextBatchRef_WSC.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETSTUDAWARDTYPE_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudAwardType.authCredentials.requiresAuth}", "true"},
		{"#{getStudAwardType.autoRefresh}", "false"},
		{"#{getStudAwardType.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.BatchReceipts.WSD:getStudAwardType_WSD"},
		{"#{getStudAwardType.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudAwardType.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETSTUDNAME_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudName.authCredentials.requiresAuth}", "true"},
		{"#{getStudName.autoRefresh}", "false"},
		{"#{getStudName.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.BatchReceipts.WSD:getStudName_WSD"},
		{"#{getStudName.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudName.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] INSERTBATCHPAYMENTS_PROPERTY_BINDINGS = new String[][] {
		{"#{insertBatchPayments.authCredentials.requiresAuth}", "true"},
		{"#{insertBatchPayments.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.BatchReceipts.WSD:insertBatchPayments_WSD"},
		{"#{insertBatchPayments.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertBatchPayments.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] VALIDATEBATCHDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{validateBatchDetails.authCredentials.requiresAuth}", "true"},
		{"#{validateBatchDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.BatchReceipts.WSD:validateBatchDetails_WSD"},
		{"#{validateBatchDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{validateBatchDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETPAYMENTS_PROPERTY_BINDINGS = new String[][] {
		{"#{getPayments.authCredentials.requiresAuth}", "true"},
		{"#{getPayments.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.BatchReceipts.WSD:searchPayments_WSD"},
		{"#{getPayments.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getPayments.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] CHECKLOCKFILE_PROPERTY_BINDINGS = new String[][] {
		{"#{checkLockFile.authCredentials.requiresAuth}", "true"},
		{"#{checkLockFile.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.BatchReceipts.WSD:getPostLockedFlag_WSC"},
		{"#{checkLockFile.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{checkLockFile.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private java.lang.String batchTotal;
	private static final String[][] TESTBEAN_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String validateAddReceiptRenderCheck;

	
	
	@Override
	protected void beforeRenderResponse() {

		super.beforeRenderResponse();

		if (this.isNotAsyncCall()) {
			this.getBatchReceiptMenu().refresh();
			this.resetSharedMessaging();
			this.initialiseControl();
			this.getSearchCriteria().release();
			this.checkRefreshRunReceiptBatch();
		}

		this.getCheckLockFile().refresh();
		if (this.getCheckLockFile().getResult().getFileExists().equals("true")) {
			this.getReceiptBatchingControl().setIsPostBatchLocked(true);
		} else {
			this.getReceiptBatchingControl().setIsPostBatchLocked(false);
		}

		if (this.getBatchDetails() != null
				&& this.getBatchDetails().getReceiptType() != null) {
			if (this.getBatchDetails().getReceiptType().equals("4")) {
				this.getReceiptBatchingControl().setIsAddButton(true);
			}
		}
	}

	public com.webmethods.caf.receiptbatching.ReceiptBatching getReceiptBatching()  {
		if (receiptBatching == null) {
		    receiptBatching = (com.webmethods.caf.receiptbatching.ReceiptBatching)resolveExpression("#{ReceiptBatching}");
		}
		return receiptBatching;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getbatchreference_wsd.GetBatchReference_WSC getGetBatchReference()  {
		if (getBatchReference == null) {
		    getBatchReference = (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getbatchreference_wsd.GetBatchReference_WSC)resolveExpression("#{GetBatchReference}");
		}
	
	    resolveDataBinding(GETBATCHREFERENCE_PROPERTY_BINDINGS, getBatchReference, "getBatchReference", false, false);
		return getBatchReference;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getnextbatchref_wsd.GetNextBatchRef_WSC getGetNextBatchRef_WSC()  {
		if (getNextBatchRef_WSC == null) {
		    getNextBatchRef_WSC = (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getnextbatchref_wsd.GetNextBatchRef_WSC)resolveExpression("#{GetNextBatchRef_WSC}");
		}
	
	    resolveDataBinding(GETNEXTBATCHREF_WSC_PROPERTY_BINDINGS, getNextBatchRef_WSC, "getNextBatchRef_WSC", false, false);
		return getNextBatchRef_WSC;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.batchreceiptmenu_wsd.BatchReceiptMenu_WSC getBatchReceiptMenu()  {
		if (batchReceiptMenu == null) {
		    batchReceiptMenu = (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.batchreceiptmenu_wsd.BatchReceiptMenu_WSC)resolveExpression("#{BatchReceiptMenu}");
		}
	
	    resolveDataBinding(BATCHRECEIPTMENU_PROPERTY_BINDINGS, batchReceiptMenu, "batchReceiptMenu", false, false);
		return batchReceiptMenu;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd.GetPayments_WSC getGetPayments()  {
		if (getPayments == null) {
		    getPayments = (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd.GetPayments_WSC)resolveExpression("#{GetPayments}");
		}
	
	    resolveDataBinding(GETPAYMENTS_PROPERTY_BINDINGS, getPayments, "getPayments", false, false);
		return getPayments;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validateaddreceipt_wsd.ValidateAddReceipt_WSC getValidateAddReceipt()  {
		if (validateAddReceipt == null) {
		    validateAddReceipt = (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validateaddreceipt_wsd.ValidateAddReceipt_WSC)resolveExpression("#{ValidateAddReceipt}");
		}
	
	    resolveDataBinding(VALIDATEADDRECEIPT_PROPERTY_BINDINGS, validateAddReceipt, "validateAddReceipt", false, false);
		return validateAddReceipt;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validatebatchdetails_wsd.ValidBtcDets_WSC getValidateBatchDetails()  {
		if (validateBatchDetails == null) {
		    validateBatchDetails = (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validatebatchdetails_wsd.ValidBtcDets_WSC)resolveExpression("#{ValidateBatchDetails}");
		}
	
	    resolveDataBinding(VALIDATEBATCHDETAILS_PROPERTY_BINDINGS, validateBatchDetails, "validateBatchDetails", false, false);
		return validateBatchDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.insertbatchpayments_wsd.InBatchPayments_WSC getInsertBatchPayments()  {
		if (insertBatchPayments == null) {
		    insertBatchPayments = (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.insertbatchpayments_wsd.InBatchPayments_WSC)resolveExpression("#{InsertBatchPayments}");
		}
	
	    resolveDataBinding(INSERTBATCHPAYMENTS_PROPERTY_BINDINGS, insertBatchPayments, "insertBatchPayments", false, false);
		return insertBatchPayments;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.checkstudentspayments_wsd.ChkStdPymts_WSC getCheckStudentsPayments()  {
		if (checkStudentsPayments == null) {
		    checkStudentsPayments = (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.checkstudentspayments_wsd.ChkStdPymts_WSC)resolveExpression("#{CheckStudentsPayments}");
		}
	
	    resolveDataBinding(CHECKSTUDENTSPAYMENTS_PROPERTY_BINDINGS, checkStudentsPayments, "checkStudentsPayments", false, false);
		return checkStudentsPayments;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.createadijournal_wsd.CreateADIJournal_WSC getCreateADIJournal()  {
		if (createADIJournal == null) {
		    createADIJournal = (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.createadijournal_wsd.CreateADIJournal_WSC)resolveExpression("#{CreateADIJournal}");
		}
	
	    resolveDataBinding(CREATEADIJOURNAL_PROPERTY_BINDINGS, createADIJournal, "createADIJournal", false, false);
		return createADIJournal;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getpostlockedflag_wsc.CheckLockFile_WSC getCheckLockFile()  {
		if (checkLockFile == null) {
		    checkLockFile = (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getpostlockedflag_wsc.CheckLockFile_WSC)resolveExpression("#{CheckLockFile}");
		}
	
	    resolveDataBinding(CHECKLOCKFILE_PROPERTY_BINDINGS, checkLockFile, "checkLockFile", false, false);
		return checkLockFile;
	}

	/**
	 * Getter method for the control with id='receiptBatchingForm:SearchResultsTable'
	 */
	public com.webmethods.caf.faces.component.table.html.AsyncTable getSearchResultsTable()  {
		return (com.webmethods.caf.faces.component.table.html.AsyncTable)findComponentInRoot("receiptBatchingForm:SearchResultsTable");
	}

	public com.webmethods.caf.receiptbatching.ReceiptBatchingControl getReceiptBatchingControl()  {
		if (receiptBatchingControl == null) {
		    receiptBatchingControl = (com.webmethods.caf.receiptbatching.ReceiptBatchingControl)resolveExpression("#{ReceiptBatchingControl}");
		}
	
	    resolveDataBinding(RECEIPTBATCHINGCONTROL_PROPERTY_BINDINGS, receiptBatchingControl, "receiptBatchingControl", false, false);
		return receiptBatchingControl;
	}

	public com.webmethods.caf.receiptbatching.BatchDetails getBatchDetails()  {
		if (batchDetails == null) {
		    batchDetails = (com.webmethods.caf.receiptbatching.BatchDetails)resolveExpression("#{BatchDetails}");
		}
	
	    resolveDataBinding(BATCHDETAILS_PROPERTY_BINDINGS, batchDetails, "batchDetails", false, false);
		return batchDetails;
	}

	public com.webmethods.caf.receiptbatching.AddReceipt getAddReceipt()  {
		if (addReceipt == null) {
		    addReceipt = (com.webmethods.caf.receiptbatching.AddReceipt)resolveExpression("#{AddReceipt}");
		}
	
	    resolveDataBinding(ADDRECEIPT_PROPERTY_BINDINGS, addReceipt, "addReceipt", false, false);
		return addReceipt;
	}

	public com.webmethods.caf.receiptbatching.BatchReceipts getBatchReceipts()  {
		if (batchReceipts == null) {
		    batchReceipts = (com.webmethods.caf.receiptbatching.BatchReceipts)resolveExpression("#{BatchReceipts}");
		}
	
	    resolveDataBinding(BATCHRECEIPTS_PROPERTY_BINDINGS, batchReceipts, "batchReceipts", false, false);
		return batchReceipts;
	}

	public com.webmethods.caf.receiptbatching.SearchCriteria getSearchCriteria()  {
		if (searchCriteria == null) {
		    searchCriteria = (com.webmethods.caf.receiptbatching.SearchCriteria)resolveExpression("#{SearchCriteria}");
		}
	
	    resolveDataBinding(SEARCHCRITERIA_PROPERTY_BINDINGS, searchCriteria, "searchCriteria", false, false);
		return searchCriteria;
	}

	public com.webmethods.caf.receiptbatching.EditReceipt getEditReceipt()  {
		if (editReceipt == null) {
		    editReceipt = (com.webmethods.caf.receiptbatching.EditReceipt)resolveExpression("#{EditReceipt}");
		}
	
	    resolveDataBinding(EDITRECEIPT_PROPERTY_BINDINGS, editReceipt, "editReceipt", false, false);
		return editReceipt;
	}

	public com.webmethods.caf.receiptbatching.ClientSideError getClientSideError()  {
		if (clientSideError == null) {
		    clientSideError = (com.webmethods.caf.receiptbatching.ClientSideError)resolveExpression("#{ClientSideError}");
		}
	
	    resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getValidationMessagesProvider()  {
		if (validationMessagesProvider == null) {
		    validationMessagesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ValidationMessagesProvider}");
		}
	
	    resolveDataBinding(VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, validationMessagesProvider, "validationMessagesProvider", false, false);
		return validationMessagesProvider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getPaymentsProvider()  {
		if (paymentsProvider == null) {
		    paymentsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{PaymentsProvider}");
		}
	
	    resolveDataBinding(PAYMENTSPROVIDER_PROPERTY_BINDINGS, paymentsProvider, "paymentsProvider", false, false);
		return paymentsProvider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getBatchreceiptsProvider()  {
		if (batchreceiptsProvider == null) {
		    batchreceiptsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{BatchreceiptsProvider}");
		}
	
	    resolveDataBinding(BATCHRECEIPTSPROVIDER_PROPERTY_BINDINGS, batchreceiptsProvider, "batchreceiptsProvider", false, false);
		return batchreceiptsProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getReceiptTypeProvider()  {
		if (receiptTypeProvider == null) {
		    receiptTypeProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ReceiptTypeProvider}");
		}
	
	    resolveDataBinding(RECEIPTTYPEPROVIDER_PROPERTY_BINDINGS, receiptTypeProvider, "receiptTypeProvider", false, false);
		return receiptTypeProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getPayeeTypeProvider()  {
		if (payeeTypeProvider == null) {
		    payeeTypeProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{PayeeTypeProvider}");
		}
	
	    resolveDataBinding(PAYEETYPEPROVIDER_PROPERTY_BINDINGS, payeeTypeProvider, "payeeTypeProvider", false, false);
		return payeeTypeProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAwardTypeProvider()  {
		if (awardTypeProvider == null) {
		    awardTypeProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{AwardTypeProvider}");
		}
	
	    resolveDataBinding(AWARDTYPEPROVIDER_PROPERTY_BINDINGS, awardTypeProvider, "awardTypeProvider", false, false);
		return awardTypeProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getMethodProvider()  {
		if (methodProvider == null) {
		    methodProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{MethodProvider}");
		}
	
	    resolveDataBinding(METHODPROVIDER_PROPERTY_BINDINGS, methodProvider, "methodProvider", false, false);
		return methodProvider;
	}
	
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getStudAwardTypeProvider()  {
		if (studAwardTypeProvider == null) {
		    studAwardTypeProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{StudAwardTypeProvider}");
		}
	
	    resolveDataBinding(STUDAWARDTYPEPROVIDER_PROPERTY_BINDINGS, studAwardTypeProvider, "studAwardTypeProvider", false, false);
		return studAwardTypeProvider;
	}
	
	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudname_wsd.GetStudName_WSC getGetStudName()  {
		if (getStudName == null) {
		    getStudName = (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudname_wsd.GetStudName_WSC)resolveExpression("#{GetStudName}");
		}
	
	    resolveDataBinding(GETSTUDNAME_PROPERTY_BINDINGS, getStudName, "getStudName", false, false);
		return getStudName;
	}
	
	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudawardtype_wsd.GetStudAwardType_WSC getGetStudAwardType()  {
		if (getStudAwardType == null) {
		    getStudAwardType = (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudawardtype_wsd.GetStudAwardType_WSC)resolveExpression("#{GetStudAwardType}");
		}
	
	    resolveDataBinding(GETSTUDAWARDTYPE_PROPERTY_BINDINGS, getStudAwardType, "getStudAwardType", false, false);
		return getStudAwardType;
	}



	
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);		
		    this.initialiseControl();
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	/**
	 * Creates a client side error
	 * @return - String
	 */
	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());		
		this.getReceiptBatchingControl().setIsClientSideMessageRequested(true);	
		return null;
	}

	/**
	 * Clears validation messages - Action: called when closing the validation modal dialog box
	 * @return - String
	 */
	public String clearValidationMessages() {
		getBatchDetails().release();
		this.getReceiptBatchingControl().clearValidationMessage();
		this.getValidationMessagesProvider().refresh();
		return null;
	}

	/**
	 * Creates a new batch reference - Action: called when the 'New Batch' button is pressed
	 * @return - String
	 */
	public String createBatchReference() {
		
		try {	
			this.getReceiptBatchingControl().setIsBatching(true);
			this.getReceiptBatchingControl().setIsBatchDetails(true);				  
	    	        	        	        	        			
			this.getBatchDetails().setBatchReference(this.getNextBatchReference());
		    this.getBatchDetails().setBatchDate(this.getTodaysDate());		 
		    this.getBatchDetails().setBatchTotal("0");			   
		    			
		} catch (ParseException e) {
			this.getReceiptBatchingControl().addValidationMessage("Unable to create new batch. ");
			this.getValidationMessagesProvider().refresh();
		}
	
		return null;
	}

	/**
	 * Complete batch details - Action: called when a receipt type is selected
	 * Checks if all the batch details have been filled in correctly
	 * @return - String
	 */
	public String completeBatchDetails() {	
		this.getReceiptBatchingControl().setIsValidationMessagesPresent(false);
		this.getReceiptBatchingControl().clearValidationMessage();
		this.getValidateBatchDetails().getParameters().getValidateBatchDetails().setBatchDate(this.convertDateToString(this.getBatchDetails().getBatchDate()));	
		//
		//this.getBatchDetails().setBatchTotal(this.getBatchTotal());
		//
		this.getValidateBatchDetails().getParameters().getValidateBatchDetails().setBatchTotal(this.getBatchDetails().getBatchTotal());
		this.getValidateBatchDetails().getParameters().getValidateBatchDetails().setReceiptType(this.getBatchDetails().getReceiptType());
	
		this.getValidateBatchDetails().refresh();
		
		if (!this.getValidateBatchDetails().getResult().isError_boolean()){ // No Error
			if (this.getValidateBatchDetails().getResult().getIsValid().equals("true")){ // Is valid
				this.getReceiptBatchingControl().setIsAddReceipt(true);
				this.getReceiptBatchingControl().setIsValidationMessagesPresent(false);
				this.getReceiptBatchingControl().setIsBatchDetails(false);
				
				if (this.getBatchDetails().getReceiptType().equals("4")){ // If receipt type is receipt
					this.getReceiptBatchingControl().setIsReceipt(true);
					this.getReceiptBatchingControl().setIsAddButton(true);
					this.getReceiptBatchingControl().setIsAllAwardTypes(true); // get all award types in drop-down
				}
			} else { // Not valid
				this.getBatchDetails().setReceiptType("0");				
				this.getReceiptBatchingControl().addValidationMessage(this.getValidateBatchDetails().getResult().getValidationMessage());
				this.getValidationMessagesProvider().refresh();	
							
			}									
		} else { // Has error
			this.getBatchDetails().setReceiptType("0");		
		}
	
		return null;
		
	}

	/**
	 * Search payments - Action: called when searching for payments made to students
	 * Returns a list of all payments that match the search criteria
	 * @return - String
	 */
	public String searchPayments() {
		
			this.getReceiptBatchingControl().clearValidationMessage();
			this.getGetPayments().getParameters().getGetPayments().setPayerPaymentId(this.getSearchCriteria().getPayerPaymentId());
			this.getGetPayments().getParameters().getGetPayments().setPaymentDate(this.convertDateToString(this.getSearchCriteria().getPaymentDate()));
			this.getGetPayments().getParameters().getGetPayments().setAmount(this.getSearchCriteria().getAmount());
			this.getGetPayments().getParameters().getGetPayments().setPayerRefId(this.getSearchCriteria().getPayerRefId());
			this.getGetPayments().getParameters().getGetPayments().setMethod(this.getSearchCriteria().getMethod());
			this.getGetPayments().getParameters().getGetPayments().setMaxNoOfRecords(this.getSearchCriteria().getMaxNoOfRecords());
			//this.getBatchDetails().setBatchTotal(this.batchTotal);
			
			
			this.getGetPayments().getParameters().getGetPayments().setBatchTotal(this.getBatchDetails().getBatchTotal());
			this.getGetPayments().refresh();	
			
			if (this.getGetPayments().getResult().getError_boolean().equalsIgnoreCase("false")){
				if(this.getGetPayments().getResult().isIsValid()) {												
					this.getPaymentsProvider().refresh();						
				} else {								
					for (int i = 0; i < this.getGetPayments().getResult().getValidationMessages().length; i++ ){
						this.getReceiptBatchingControl().addValidationMessage(this.getGetPayments().getResult().getValidationMessages()[i]);	
					}				
					this.getValidationMessagesProvider().refresh();		
					
				}	
				this.getSearchCriteria().release();
				this.getReceiptBatchingControl().setIsSearched(true);			
				
				// Forces search to reset the table to the first ten results of the search
				this.getSearchResultsTable().setRows(10);
				this.getSearchResultsTable().setFirst(0);
				this.getSearchResultsTable().setRowIndex(0);										
			}

		return null;
	}

	/**
	 * Find Payment - Action: called when 'Find Payment' button is pressed
	 * Finds a payment using a payer payment id in the search criteria
	 * @return - String
	 */
	public String findPayment() {
		this.getReceiptBatchingControl().setIsValidationMessagesPresent(false);
		this.getReceiptBatchingControl().clearValidationMessage();
		this.searchPayments();	// Finds payments						
		getPaymentsResponse payRes = this.getGetPayments().getResult();
		
		if(payRes.getError_boolean().equalsIgnoreCase("false")){		
			if(payRes.isIsValid()){	
				payerPayments[] payments = payRes.getPayments();			
				int paymentsLen = Integer.parseInt(payRes.getNumberOfPayments());
	
				if (paymentsLen > 0 && paymentsLen < 2 ){	
					Payment newPayment = this.convertToPayment(payments[0]);
					newPayment.setReceipt_type_value(this.getBatchDetails().getReceiptType());
					if (this.validatePayment(newPayment)) {
						if(this.checkExistingBatchReceipts(newPayment)) {						
							this.getAddReceipt().setPayment(newPayment);
							this.getAddReceipt().getPayment().setBatch_date(this.getBatchDetails().getBatchDate());
							this.getAddReceipt().getPayment().setBatch_reference(this.getBatchDetails().getBatchReference());														
						    this.getReceiptBatchingControl().setIsAddButton(true);						
						} else {		
							this.getReceiptBatchingControl().addValidationMessage("This payment has already been added to the batch.");
							this.getValidationMessagesProvider().refresh();
						}						
					}					
					this.getReceiptBatchingControl().setIsSearched(false);
				} else if(paymentsLen == 0 ) {								
					this.getReceiptBatchingControl().addValidationMessage("A payment with this Payer Payment Id does not exist.");
					this.getValidationMessagesProvider().refresh();	
				} else if(paymentsLen > 1 ) {								
					this.getReceiptBatchingControl().addValidationMessage("Two or more payments exist with this Payer Payment Id.");
					this.getValidationMessagesProvider().refresh();	
				}				
			} 
		} 		
		return null;
	}

	/**
	 * Select payment - Action: called by the 'Select Payment' button in the search payments modal box
	 * @return - String
	 */
	public String selectPayment() {
		this.getSearchCriteria().release();	
		this.getSearchCriteria().setPayerPaymentId(PortalServlet.getCurrentRequest().getParameter("payeePaymentId"));
		this.searchPayments();
		
		if (this.getGetPayments().getResult().getError_boolean().equals("false")){
			payerPayments[] payments = this.getGetPayments().getResult().getPayments();									
			
			Payment selectedPayment = convertToPayment(payments[0]);
			selectedPayment.setReceipt_type_value(this.getBatchDetails().getReceiptType());
			this.getAddReceipt().release();
			
			selectedPayment.setBatch_date(this.getBatchDetails().getBatchDate());
			selectedPayment.setBatch_reference(this.getBatchDetails().getBatchReference());			
			this.getAddReceipt().setPayment(selectedPayment);		
			this.getReceiptBatchingControl().setIsAddButton(true);
		
			
		    this.getReceiptBatchingControl().setIsSearched(false);							
		}			
		return null;		
	}

	/**
	 * Clear Search Criteria - Action: called by the 'Clear' button in the search payments modal box
	 * Clears all search criteria from search payments modal box
	 * @return - String
	 */
	public String clearSearchCriteria() {
		this.getReceiptBatchingControl().setIsValidationMessagesPresent(false);
		this.getReceiptBatchingControl().clearValidationMessage();
		this.getAddReceipt().release();	
		this.getPaymentsProvider().refresh();
		this.getSearchCriteria().release();
		this.getReceiptBatchingControl().setIsAddReceipt(true);
		return null;
	}

	/**
	 * Cancel Search - Action: called by the 'Cancel' button in the searchPaymentModalDialog box
	 * Cancels search of payments. Clears search criteria
	 * @return - String 
	 */
	public String cancelSearch() {
		this.getReceiptBatchingControl().clearValidationMessage();
		this.getSearchCriteria().release();	
		this.getPaymentsProvider().refresh();
	    this.getReceiptBatchingControl().setIsSearched(false);		
		return null;
	}

	/**
	 * Clear Add Receipt - Action: called by the 'Clear Add Receipt' button in the add receipt panel
	 * Clears all details of a payment from the Add receipt panel
	 * @return - String
	 */
	public String clearAddReceipt() {	    
		this.getAddReceipt().release();
		this.getSearchCriteria().release();
		this.getReceiptBatchingControl().setIsValidationMessagesPresent(false);
		this.getReceiptBatchingControl().setIsAddButton(false);	
		this.getReceiptBatchingControl().setIsAllAwardTypes(true); // get all award types in drop-down
		return null;
	}

	/**
	 * Add Payment - Action: called by the 'Add' button in the add receipt panel
	 * Adds a payment to batch receipts
	 * @return - String
	 */
	@SuppressWarnings("unused")
	public String addPayment() {		
		this.getReceiptBatchingControl().setIsValidationMessagesPresent(false);
		this.getReceiptBatchingControl().clearValidationMessage();
		try {	
			this.getAddReceipt().getPayment().setBatch_date(this.getBatchDetails().getBatchDate());
			this.getAddReceipt().getPayment().setReceipt_type(this.getBatchDetails().getReceiptType());
			this.getAddReceipt().getPayment().setBatch_reference(this.getBatchDetails().getBatchReference());
			addLabels(this.getAddReceipt().getPayment()); // Get labels	
			Payment paymnt = new Payment(this.getAddReceipt().getPayment());

			if (paymnt != null ){
				if (validatePayment(paymnt)){	
					if (this.getBatchDetails().getReceiptType().equals("4")){
						this.getCheckStudentsPayments().getParameters().getCheckStudentsPayments().setAmount(paymnt.getAmount());
						this.getCheckStudentsPayments().getParameters().getCheckStudentsPayments().setAward_type(paymnt.getAward_type_value());
						this.getCheckStudentsPayments().getParameters().getCheckStudentsPayments().setPayer_reference(paymnt.getPayer_ref());
						//----------------------------------------------------------------------
						//StEPSDefect470
						//----------------------------------------------------------------------
						if (paymnt.getPayment_date()==null && paymnt.getBatch_date() != null) {
							paymnt.setPayment_date(paymnt.getBatch_date());
						}
						//----------------------------------------------------------------------
						this.getCheckStudentsPayments().refresh();
						
						// Fails here if payments made to the student are less than amount being returned
						if(!this.getCheckStudentsPayments().getResult().isAmountValid()){
							// IsPaymentOkay forces paymentAmountModalDialog to show if false
							this.getReceiptBatchingControl().setIsPaymentOkay(false);
							paymnt = null;
						} else {
						    this.addToBatchReceipt(paymnt);
						    this.getReceiptBatchingControl().setIsAllAwardTypes(true); // get all award types in drop-down
						}					
					} else {																						
					    this.addToBatchReceipt(paymnt);	
					    this.getReceiptBatchingControl().setIsAllAwardTypes(true); // get all award types in drop-down
					}								
				}				
			} else {
				this.getReceiptBatchingControl().addValidationMessage("No details have been entered. Unable to add payment to the batch. ");
		    	this.getValidationMessagesProvider().refresh();	
		    	paymnt = null;
			}			
		} catch (Exception e) {
			this.getReceiptBatchingControl().addValidationMessage("An exception has occurred adding payment to batch. \nException details: " + e);
	    	this.getValidationMessagesProvider().refresh();	
		}	
					
		return null;
	}

	/**
	 * Add to Batch Receipt - Action: called by the 'Yes' button in the paymentAmountModalDialog box
	 * Adds a payment to the receipt batch. 
	 * This is only ever called when a payment returned by a student is greater that the amount 
	 * already paid out by SAAS to that student.
	 * Can only be invoked when the receipt type is Receipt and the user does not know which payment 
	 * the student is being repaid.   
	 * @return - String
	 */
	public String addToBatchReceipt() {
		Payment paymnt = new Payment(this.getAddReceipt().getPayment());
		
		try {
			this.getReceiptBatchingControl().setIsPaymentOkay(true);								    
			this.addToBatchReceipt(paymnt);				
		}catch (Exception e) {
			this.getReceiptBatchingControl().addValidationMessage("Failed to add payment details to batch.");
	    	this.getValidationMessagesProvider().refresh();					
	    	paymnt = null;
		}
			
		return null;
	}

	/**
	 * Clear Payment Message - Action: called by the 'No' button in the paymentAmountModalDialog box
	 * Sets boolean value isPaymentOkay to true. 
	 * This is only ever called when a payment returned by a student is greater that the amount 
	 * already paid out by SAAS to that student.
	 * Can only be invoked when the receipt type is Receipt and the user does not know which payment 
	 * the student is being repaid.    
	 * @return - String
	 */
	public String clearPaymentMessage() {
		this.getReceiptBatchingControl().setIsPaymentOkay(true);
		return null;
	}

	/**
	 * Edit batch receipt - Action: called by the 'Edit' button in the batch receipts panel
	 * Gets the payment in Batch receipts to be edited. 
	 * Can only be called when the receipt type is Receipt.  
	 * @return - String
	 */
	public String editBatchReceipt() {
		
		String rec_no = PortalServlet.getCurrentRequest().getParameter("receipt_no");
	
		this.getEditReceipt().release();
		this.getBatchReceipts().setSelectedReceipt_no(rec_no);		
		if (this.getBatchReceipts().getSelectedReceipt(rec_no) != null){
			this.getEditReceipt().setOldAmount(this.getBatchReceipts().getSelectedReceipt(rec_no).getAmount());
			this.getEditReceipt().setReceipt(this.getBatchReceipts().getSelectedReceipt(rec_no));	
		} else {
			this.getReceiptBatchingControl().addValidationMessage("No details are available to edit.");
	    	this.getValidationMessagesProvider().refresh();			
		}					
						
		return null;
	}

	/**
	 * Update receipt - Action: called by the 'Update' button in editReceiptModalDialog box
	 * Updates details of payment in the Batch Receipts panel. 
	 * Only possible to update a payment when receipt type is 'Receipt'. 
	 * @return - String
	 */
	public String updateReceipt() {				
		this.updateLabels(this.getEditReceipt().getReceipt());				
	    this.getBatchReceipts().updateBatchReceipt(this.getEditReceipt().getReceipt(), this.getEditReceipt().getOldAmount());	    
		return null;
	}

	/**
	 * Select Batch Receipt - Action: called by the 'Remove' button in the batch receipts button
	 * Selects a payment that has been added to batch receipts prior to being removed. 
	 * @return - String
	 */
	public String selectBatchReceipt() {
		this.getBatchReceipts().setSelectedReceipt_no(PortalServlet.getCurrentRequest().getParameter("receipt_no"));	
		return null;
	}

	/**
	 * Remove Batch Receipt - Action: called by the 'Yes' button in the removeReceiptDialogBox modal box
	 * Removes the payment from batch receipts
	 * @return - String
	 */
	public String removeBatchReceipt() {
		String batchReceiptNo = this.getBatchReceipts().getSelectedReceipt_no();
	    this.getBatchReceipts().removePayment(batchReceiptNo);
	    this.getBatchreceiptsProvider().refresh();
		if (this.getBatchReceipts().getPayments().size() == 0) {
			this.getReceiptBatchingControl().setIsPosting(false);
		}
		return null;
	}

	/**
	 * Post Batch - Action: called by the 'Post batch' button in the batch receipts panel. 
	 * Takes all the payments that have been added to the batch and calls the Create ADI Journal process. 
	 * This marks all payments as returned and credits and debits the correct accounts. 
	 * A new ADI Journal file is created. 
	 * @return - String
	 */
	public String postBatch() {
		
		if (this.getBatchReceipts().IsTotalValid(this.getBatchDetails().getBatchTotal())){
	
			Receipts[] recs = this.getBatchReceipts().getBatchReceipts();
			
			// Get batch reference from the sequence
			String batchRef =  this.generateBatchReference();			
			
			// If batch reference has changed (because of another user) then change to the correct value		
			if (!batchRef.equalsIgnoreCase(this.getBatchDetails().getBatchReference())){
				for(int i =0; i < recs.length; i++){
					recs[i].setBatch_reference(batchRef);					
				}
				this.getBatchDetails().setBatchReference(batchRef);
			}		
						
			if (this.getBatchDetails().getReceiptType().equals("4")){
				try {
					for(int k =0; k < recs.length; k++){
						recs[k].setPayment_date(this.convertDateToString(this.getTodaysDate()));
					}
				} catch (ParseException e) {
					this.getReceiptBatchingControl().addValidationMessage("Error parsing process date: " +  e.toString());
			    	this.getValidationMessagesProvider().refresh();								
				}													
			}
			
			this.getInsertBatchPayments().getParameters().getInsertBatchPayments().setReceipts(recs);
			this.getInsertBatchPayments().getParameters().getInsertBatchPayments().setUser_in(this.getReceiptBatchingControl().getUserId());
			this.getInsertBatchPayments().refresh();			
			
			if (this.getInsertBatchPayments().getResult().getError_boolean().equals("false")){
				
				this.getCreateADIJournal().getParameters().getCreateADIJournal().setCountOfReturns(this.getBatchReceipts().getNumberOfReceipts());						
				this.getCreateADIJournal().getParameters().getCreateADIJournal().setReturns_batch_ref(this.getBatchDetails().getBatchReference());
				this.getCreateADIJournal().getParameters().getCreateADIJournal().setTotalReturns(this.getBatchReceipts().getBatchReceiptsTotal());				
				this.getCreateADIJournal().refresh();
				
				if(this.getCreateADIJournal().getResult().getError_boolean().equalsIgnoreCase("false")){
					if(this.getCreateADIJournal().getResult().getIsValid().equalsIgnoreCase("true")) {											
						this.getReceiptBatchingControl().release();
						this.getReceiptBatchingControl().setIsSuccess(true);					
						this.getReceiptBatchingControl().setIsPosting(true);
						this.getReceiptBatchingControl().setIsBatching(false);
					} else {
						this.getReceiptBatchingControl().addValidationMessage(this.getCreateADIJournal().getResult().getValidationMessage());
				    	this.getValidationMessagesProvider().refresh();				
					}
				} 									
			}
			
		} else {			
			this.getReceiptBatchingControl().addValidationMessage("The total value of all receipts in the batch does not match the batch total.");
			this.getValidationMessagesProvider().refresh();
		}		
	    				
		return null;
	}

	/**
	 * Reset Success - Action: called by the 'OK' button in the Success Modal Dialog. 
	 * Initializes all boolean control values  
	 * @return - String
	 */
	public String resetSuccess() {
		//this.getBatchDetails().release();
		this.initialiseControl();		
		return null;
	}

	/**
	 * Cancel batch - Action: called by the 'Yes' button in the clearBatchReceiptsModalDialog box 
	 * Initializes all boolean control values. 
	 * @return - String
	 */
	public String cancelBatch() {
		this.initialiseControl();
	    this.getReceiptBatchingControl().setIsPosting(false);	    
		return null;
	}

	public java.lang.String getRunReceiptBatchScript()  {		
		return runReceiptBatchScript;
	}

	public void setRunReceiptBatchScript(java.lang.String runReceiptBatchScript)  {
		this.runReceiptBatchScript = runReceiptBatchScript;
	}

	/**
	 * Updates labels of a Payment object 
	 * @param editPayment - Payment object
	 */
	private void updateLabels(Payment editPayment){							
		if (!editPayment.getAward_type_value().equals("")){			
			editAwardTypeLabel(editPayment);
		}	
		addPayeeTypeLabel(editPayment);	
		addMethodLabel(editPayment);
		 
	}

	/**
	 * Adds labels to a Payment object
	 * @param addPayment - Payment object
	 */
	private void addLabels(Payment addPayment)  {			
		addReceiptLabel(addPayment);				
		if (this.getBatchDetails().getReceiptType().equals("4")){
			addAwardTypeLabel(addPayment);						
		}					
		addPayeeTypeLabel(addPayment);
		addMethodLabel(addPayment);				
	}

	/**
	 * Sets the award type label description on a Payment object to the same as defined in Add Receipt
	 * @param addPayment - Payment object
	 */
	private void addAwardTypeLabel(Payment addPayment) {			
		AwardType[] awards = this.getBatchReceiptMenu().getResult().getDropDownValues().getAwardType();
		for (int k = 0; k <awards.length; k++){
			if (awards[k].getKey().equals(this.getAddReceipt().getPayment().getAward_type_value())){
				addPayment.setAward_type(awards[k].getLabel()); 	
				break;
			}								
		}							
	}

	/**
	 * Sets the award type label description on a Payment object to the same as defined in Edit Receipt
	 * @param editPayment - Payment object 
	 */
	private void editAwardTypeLabel(Payment editPayment) {
		// Set award type			
		AwardType[] awards = this.getBatchReceiptMenu().getResult().getDropDownValues().getAwardType();
		for (int k = 0; k <awards.length; k++){
			if (awards[k].getKey().equals(this.getEditReceipt().getReceipt().getAward_type_value())){
				editPayment.setAward_type(awards[k].getLabel()); 	
				break;
			}								
		}							
	}

	/**
	 * Adds a payment to the batch receipt bean
	 * @param paymnt - Payment object
	 */
	private void addToBatchReceipt(Payment paymnt) {
		if (this.getBatchReceipts().addPayment(paymnt, this.getBatchDetails().getReceiptType())) {
		    this.getAddReceipt().release();
		    this.getSearchCriteria().release();
		    this.getBatchReceipts().sortBatchReceipts();			    
		    this.getBatchreceiptsProvider().refresh();
		    this.getReceiptBatchingControl().setIsPosting(true);		
			if (!this.getBatchDetails().getReceiptType().equals("4")){
			    this.getReceiptBatchingControl().setIsAddButton(false);			
			}					
		} else {	
			this.getReceiptBatchingControl().addValidationMessage("Unable to add payment to batch. ");
			this.getValidationMessagesProvider().refresh();
		}
	}

	/**
	 * Generates a new batch reference
	 * @return new batch Reference
	 */
	private String generateBatchReference() {		
		this.getGetBatchReference().refresh();
		return this.getGetBatchReference().getResult().getBatch_reference();
	}

	/**
	 * The next batch reference in the sequence
	 * @return next batch reference
	 */
	private String getNextBatchReference()
	{
		this.getGetNextBatchRef_WSC().refresh();
		return this.getGetNextBatchRef_WSC().getResult().getBatch_reference();
	}
	/**
	 * Validates payment. 
	 * @param addPay - Payment object
	 * @return - Boolean 
	 */
	private Boolean validatePayment(Payment addPay) {
		
		Boolean retVal = true;
		
		this.getValidateAddReceipt().getParameters().getValidateAddReceipt().setAmount(addPay.getAmount());
		this.getValidateAddReceipt().getParameters().getValidateAddReceipt().setAward_type(addPay.getAward_type_value());
		this.getValidateAddReceipt().getParameters().getValidateAddReceipt().setBatch_date(this.convertDateToString(addPay.getBatch_date()));
		this.getValidateAddReceipt().getParameters().getValidateAddReceipt().setBatch_reference(addPay.getBatch_reference());
		this.getValidateAddReceipt().getParameters().getValidateAddReceipt().setMethod(addPay.getMethod_value());
		this.getValidateAddReceipt().getParameters().getValidateAddReceipt().setPayer(addPay.getPayer());
		this.getValidateAddReceipt().getParameters().getValidateAddReceipt().setPayer_payment_id(addPay.getPayer_payment_id());
		this.getValidateAddReceipt().getParameters().getValidateAddReceipt().setPayer_reference(addPay.getPayer_ref());
		this.getValidateAddReceipt().getParameters().getValidateAddReceipt().setPayer_type(addPay.getPayer_value());
		this.getValidateAddReceipt().getParameters().getValidateAddReceipt().setReceipt_type(addPay.getReceipt_type_value());
		this.getValidateAddReceipt().getParameters().getValidateAddReceipt().setPayment_date(this.convertDateToString(addPay.getPayment_date()));
		this.getValidateAddReceipt().getParameters().getValidateAddReceipt().setBatch_total(this.getBatchDetails().getBatchTotal());			
		this.getValidateAddReceipt().refresh();
		if (!this.getValidateAddReceipt().getResult().isError_boolean()){
			if (this.getValidateAddReceipt().getResult().getIsValid().equalsIgnoreCase("true")){
				retVal = checkExistingBatchReceipts(addPay); 								
			} else {
				String[] validationMsgs = this.getValidateAddReceipt().getResult().getValidationMessage();
				for (int i =0; i < validationMsgs.length; i++){
					retVal = false;
					this.getReceiptBatchingControl().addValidationMessage(this.getValidateAddReceipt().getResult().getValidationMessage()[i]);
				}	
				this.getValidationMessagesProvider().refresh();
			}
		} else { // Error occurred validating the payment
			retVal = false;
		}
		
		return retVal;
	}

	/**
	 * Checks if payment already exists in the batch
	 * @param addPay - Payment object
	 * @return - Boolean
	 */
	private Boolean checkExistingBatchReceipts(Payment addPay) {
		Boolean retVal = true;
		
		if ( !"".equals(addPay.getPayer_payment_id())) {		
			ArrayList<Payment> pymnts =  this.getBatchReceipts().getPayments();					
				Iterator<Payment> pymntsIt = pymnts.iterator();
				while(pymntsIt.hasNext()){
					if (pymntsIt.next().getPayer_payment_id().equals(addPay.getPayer_payment_id())){		
						this.getReceiptBatchingControl().addValidationMessage("This payment has already been added to the batch.");
				    	this.getValidationMessagesProvider().refresh();
						this.getAddReceipt().release();
						retVal = false;
						break;
					}
				}				
		}		
		return retVal;
	}

	/**
	 * Initializes all boolean control values
	 */
	private void initialiseControl() {		
		this.getReceiptBatchingControl().release();		
	    this.getBatchReceipts().release();
	    this.getBatchreceiptsProvider().refresh();
	    this.getAddReceipt().release();
	    this.getPaymentsProvider().refresh();
	    this.getBatchDetails().release();		
	}
	
	/**
	 * Sets the method label description on a Payment object 
	 * @param addPayment - Payment object
	 */
	private void addMethodLabel(Payment addPayment) {
		Method[] methods = this.getBatchReceiptMenu().getResult().getDropDownValues().getMethod();
		for (int l = 0; l < methods.length; l++){
			if (methods[l].getKey().equals(addPayment.getMethod_value())){			
				addPayment.setMethod(methods[l].getLabel());					
				break;
			}
		}
	}

	/**
	 * Sets the payee type label description on a Payment object 
	 * @param addPayment - Payment object
	 */
	private void addPayeeTypeLabel(Payment addPayment) {
		// Set student type
		PayeeType[] payeeTypes = this.getBatchReceiptMenu().getResult().getDropDownValues().getPayeeType();
		for (int j = 0; j < payeeTypes.length; j++){
			if(payeeTypes[j].getKey().equals(addPayment.getPayer_value())){
				addPayment.setPayer_type(payeeTypes[j].getLabel()); 
				break;
			}
		}
	}

	/**
	 * Sets the receipt type label description on a Payment object
	 * @param addPayment - Payment object
	 */
	private void addReceiptLabel(Payment addPayment) {
		// Set receipt type	
		ReceiptType[] receipts = this.getBatchReceiptMenu().getResult().getDropDownValues().getReceiptType();				
		for (int i = 0; i < receipts.length; i++){					
			if (receipts[i].getKey().equals(this.getBatchDetails().getReceiptType())){
				addPayment.setReceipt_type(receipts[i].getLabel()); 	
				addPayment.setReceipt_type_value(receipts[i].getKey());
				break;
			}
		}
	}
	
	/**
	 * Generates todays date
	 * @return todays date
	 * @throws ParseException
	 */
	private Date getTodaysDate() throws ParseException {
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss z");	        
		Date today = df.parse(df.format(new Date()));
		return today;
	}

	/**
	 * Converts a string date to a date
	 * @param dateString - String
	 * @return - Date
	 */
	private Date convertStringToDate(String dateString){
		
		Date returnDate = null;		
		try {
			if (dateString != null && !dateString.equals("")){
				SimpleDateFormat formatDate = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss z"); 	
				returnDate = formatDate.parse(dateString);
			}			
		} catch (Exception e){
			log(e);
		}		
		return returnDate;		
	}

	/**
	 * Converts a date to a string
	 * @param date - Date
	 * @return - String
	 */
	private String convertDateToString(Date date) {
		
		String stringDate =  "";
		
		if (date != null) {			
			SimpleDateFormat formatDate = new SimpleDateFormat("dd/MM/yyyy"); 		
			stringDate = formatDate.format(date);			
		} 				
		return stringDate;		
	}

	/**
	 * Converts from PayerPayments object to Payment object
	 * @param - payerPayments object
	 * @return - Payment object
	 */
	private Payment convertToPayment(payerPayments payments) {
		
		Payment payment = new Payment();
		
		payment.setAmount(payments.getAmount());
		payment.setAward_type(payments.getAward_type());
		payment.setBatch_date(null);
		payment.setBatch_reference(null);
		payment.setMethod(payments.getMethod());
		payment.setMethod_value(payments.getMethod_value());
		payment.setPayer(payments.getPayer());
		payment.setPayer_payment_id(payments.getPayer_payment_id());
		payment.setPayer_ref(payments.getPayer_ref());
		payment.setPayer_type(payments.getType());
		payment.setPayer_value(payments.getType_value());
		payment.setPayment_date(this.convertStringToDate(payments.getPayment_date() + " 12:00:00 GMT"));
		payment.setReceipt_type(null);
		payment.setReceipt_type_value(null);
		
		return payment;
	}

	/**
	 * This method resets the CreateErrorTag service parameters and output and sets the portlet flag to false
	 */
	private void resetSharedMessaging() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.getReceiptBatchingControl().setIsClientSideMessageRequested(false);	
	}

	/**
	 * This method invokes the CreateErrorTag service with the passed parameters
	 * @param title
	 * @param style
	 * @param message
	 */
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(title);
	    this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(style);
	    this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(message);
	    this.getCreateErrorTag().refresh();
	}


	/**
	 * Checks if refresh script has been created already
	 * If not creates the refresh script 
	 */
	private void checkRefreshRunReceiptBatch() {
		if(this.getRunReceiptBatchScript() == null || this.getRunReceiptBatchScript().equalsIgnoreCase("")) {
			this.createRefershRunReceiptBatchScript();
		}
	}

	/**
	 * Creates a piece of  java script for refreshing another port-let
	 * @return String - refresh port-let java script
	 */
	private String createRefershRunReceiptBatchScript() {
		String script = "var displayportletinclude = CAF.model('";
		script += this.getClientIds().getValue(runReceiptBatchPortlet + "#runReceiptBatchForm").toString();
		script += "'); if(displayportletinclude!=null){displayportletinclude.refresh();}";
		
		this.setRunReceiptBatchScript(script);
	
		return null;
	}


	/**
	 * Find Payer - Action: called when searching for payer name (stud name) using payer ref (stud ref)
	 * 
	 * @return - String
	 */
	public String findPayer() {
		this.getReceiptBatchingControl().setIsValidationMessagesPresent(false);
		this.getReceiptBatchingControl().clearValidationMessage();
		this.getGetStudName().getParameters().getGetStudName().setStud_ref_no_in(this.getAddReceipt().getPayment().getPayer_ref());
		this.getGetStudName().getParameters().getGetStudName().setPayee_type_in(this.getAddReceipt().getPayment().getPayer_value());
		this.getGetStudName().refresh();
		
		if (this.getGetStudName().getResult().getError_boolean().equalsIgnoreCase("false")){
			this.getAddReceipt().getPayment().setPayer(this.getGetStudName().getResult().getStudent_name());
			// Find the award types to display for this student
			
			this.getGetStudAwardType().getParameters().getGetStudAwardType().setStud_ref_no_in(this.getAddReceipt().getPayment().getPayer_ref());
			this.getGetStudAwardType().refresh();
			if (this.getGetStudAwardType().getResult().getError_boolean().equalsIgnoreCase("false")){
				// award type initially set by BatchReceiptMenu() to award type provider
				this.getReceiptBatchingControl().setIsAllAwardTypes(false);
			} else {
				this.getReceiptBatchingControl().addValidationMessage(this.getGetStudAwardType().getResult().getError_text());
				this.getReceiptBatchingControl().setIsValidationMessagesPresent(true);
				this.getValidationMessagesProvider().refresh();
			}
		} else {
			this.getReceiptBatchingControl().addValidationMessage(this.getGetStudName().getResult().getError_text());	
			this.getReceiptBatchingControl().setIsValidationMessagesPresent(true);
			this.getValidationMessagesProvider().refresh();
		}
	    
		return null;
	}

	public java.lang.String getBatchTotal()  {
		
		return batchTotal;
	}

	public void setBatchTotal(java.lang.String batchTotal)  {
		this.batchTotal = batchTotal;
	}

	public java.lang.String getValidateAddReceiptRenderCheck()  {
		
		return validateAddReceiptRenderCheck;
	}

	public void setValidateAddReceiptRenderCheck(java.lang.String validateAddReceiptRenderCheck)  {
		this.validateAddReceiptRenderCheck = validateAddReceiptRenderCheck;
	}

	/**
	 * This utility method returns if the current request is an asynchronous request
	 * @return boolean
	 */
	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}


			
}