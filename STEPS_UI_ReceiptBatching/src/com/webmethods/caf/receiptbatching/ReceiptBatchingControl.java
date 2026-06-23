package com.webmethods.caf.receiptbatching;

/**
 * ReceiptBatchingControl - bean that holds all Boolean values and validation messages 
 * for controlling the Receipt batching Port-let.  
 * @author John Wynne
 */
public class ReceiptBatchingControl extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean isReceipt = false;
	private java.lang.Boolean isBatching = false;
	private java.lang.Boolean isAddReceipt = false;
	private java.lang.Boolean isBatchDetails = false;
	private java.lang.Boolean isPosting = false;
	private java.lang.Boolean isValidationMessagesPresent = false;
	private java.lang.Boolean isAddButton = false;
	private java.lang.Boolean isClientSideMessageRequested = false;
	private java.lang.String userId;
	private java.util.ArrayList<java.lang.String> validationMessages = new java.util.ArrayList<java.lang.String>();
	private static final String[][] VALIDATIONMESSAGES_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.Boolean isSearched = false;
	private java.lang.Boolean isPaymentOkay = true;
	private java.lang.Boolean isSuccess = false;
	private java.lang.Boolean isPostBatchLocked;
	private java.lang.Boolean isAllAwardTypes;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
       isBatching = false;
    	isReceipt = false;
    	isAddReceipt = false;
    	isBatchDetails = false;
    	isPosting = false;
    	
    	isAddButton = false;
    	isClientSideMessageRequested = false;
    	isSearched = false;
    	isPaymentOkay = true;
    	isSuccess = false;
    	isValidationMessagesPresent = false;
    	validationMessages.clear();  
    }

    /**
     * Get is receipt
     * @return Boolean - isReceipt
     */
	public java.lang.Boolean getIsReceipt()  {		
		return isReceipt;
	}

	/**
	 * Set is receipt
	 * @param Boolean - isReceipt
	 */
	public void setIsReceipt(java.lang.Boolean isReceipt)  {
		this.isReceipt = isReceipt;
	}

	/**
	 * Get is batching
	 * @return Boolean - isBatching
	 */
	public java.lang.Boolean getIsBatching()  {		
		return isBatching;
	}

	/**
	 * Set is batching
	 * @param Boolean - isBatching
	 */
	public void setIsBatching(java.lang.Boolean isBatching)  {
		this.isBatching = isBatching;
	}

	/**
	 * Get is add receipt
	 * @return Boolean - isAddReceipt
	 */
	public java.lang.Boolean getIsAddReceipt()  {		
		return isAddReceipt;
	}

	/**
	 * Set is add receipt
	 * @param Boolean - isAddReceipt 
	 */
	public void setIsAddReceipt(java.lang.Boolean isAddReceipt)  {
		this.isAddReceipt = isAddReceipt;
	}

	/**
	 * Get is batch details
	 * @return Boolean - isBatchDetails
	 */
	public java.lang.Boolean getIsBatchDetails()  {		
		return isBatchDetails;
	}

	/**
	 * Set is batch details
	 * @param Boolean - isBatchDetails
	 */
	public void setIsBatchDetails(java.lang.Boolean isBatchDetails)  {
		this.isBatchDetails = isBatchDetails;
	}

	/**
	 * Get is posting
	 * @return Boolean - isPosting
	 */
	public java.lang.Boolean getIsPosting()  {		
		return isPosting;
	}

	/**
	 * Set is posting
	 * @param Boolean - isPosting
	 */
	public void setIsPosting(java.lang.Boolean isPosting)  {
		this.isPosting = isPosting;
	}

	/**
	 * Get is validation messages present
	 * @return Boolean - isValidationMessagesPresent
	 */
	public java.lang.Boolean getIsValidationMessagesPresent()  {		
		return isValidationMessagesPresent;
	}

	/**
	 * Set is validation messages present
	 * @param Boolean - isValidationMessagesPresent
	 */
	public void setIsValidationMessagesPresent(java.lang.Boolean isValidationMessagesPresent)  {
		this.isValidationMessagesPresent = isValidationMessagesPresent;
	}

	/**
	 * Get is add button
	 * @return Boolean - isAddButton
	 */
	public java.lang.Boolean getIsAddButton()  {		
		return isAddButton;
	}

	/**
	 * Set is add button
	 * @param Boolean - isAddButton
	 */
	public void setIsAddButton(java.lang.Boolean isAddButton)  {
		this.isAddButton = isAddButton;
	}

	/**
	 * Get user id
	 * @return String - userId
	 */
	public java.lang.String getUserId()  {		
		return userId;
	}

	/**
	 * Set user id
	 * @param String - userId
	 */
	public void setUserId(java.lang.String userId)  {
		this.userId = userId;
	}

	/**
	 * Returns all validation messages
	 * @return ArrayList - validationMessages
	 */
	public java.util.ArrayList<java.lang.String> getValidationMessages()  {
		if (validationMessages == null) {
			validationMessages = new java.util.ArrayList<java.lang.String>();
		}
	
	    resolveDataBinding(VALIDATIONMESSAGES_PROPERTY_BINDINGS, validationMessages, "validationMessages", false, false);
		return validationMessages;
	}

	/**
	 * Clears all validation messages 
	 */
	public void clearValidationMessage(){	
		this.validationMessages.clear();
		this.isValidationMessagesPresent = false;		
	}
	
	/**
	 * Adds a single validation message
	 * @param String - message
	 */
	public void addValidationMessage(String message){
		this.validationMessages.add(message);
		this.isValidationMessagesPresent = true;
	}
	
	/**
	 * Set all validation messages
	 * @param ArrayList - validationMessages
	 */
	public void setValidationMessages(java.util.ArrayList<java.lang.String> validationMessages)  {
		this.validationMessages = validationMessages;
	}

	/**
	 * Get is client side message
	 * @return Boolean - isClientSideMessagePresent
	 */
	public java.lang.Boolean getIsClientSideMessageRequested()  {		
		return isClientSideMessageRequested;
	}

	/**
	 * Set is client side message requested
	 * @param Boolean - setIsClientSideMessageRequested
	 */
	public void setIsClientSideMessageRequested(java.lang.Boolean setIsClientSideMessageRequested)  {
		this.isClientSideMessageRequested = setIsClientSideMessageRequested;
	}

	/**
	 * Get is searched
	 * @return Boolean - isSesrched
	 */
	public java.lang.Boolean getIsSearched()  {
		
		return isSearched;
	}

	/**
	 * Set is searched
	 * @param Boolean - isSearched
	 */
	public void setIsSearched(java.lang.Boolean isSearched)  {
		this.isSearched = isSearched;
	}

	/**
	 * Get is payment okay
	 * @return Boolean - isPaymentOkay
	 */
	public java.lang.Boolean getIsPaymentOkay()  {		
		return isPaymentOkay;
	}

	/**
	 * Set is payment okay 
	 * @param Boolean - isPaymentOkay
	 */
	public void setIsPaymentOkay(java.lang.Boolean isPaymentOkay)  {
		this.isPaymentOkay = isPaymentOkay;
	}

	/**
	 * Get is success
	 * @return Boolean - isSuccess
	 */
	public java.lang.Boolean getIsSuccess()  {
		
		return isSuccess;
	}

	/**
	 * Set is success
	 * @param Boolean - isSuccess
	 */
	public void setIsSuccess(java.lang.Boolean isSuccess)  {
		this.isSuccess = isSuccess;
	}

	/**
	 * Get is post batch locked
	 * @return Boolean - isPostBatchLocked
	 */
	public java.lang.Boolean getIsPostBatchLocked()  {
		
		return isPostBatchLocked;
	}

	/**
	 * Set is post batch locked
	 * @param Boolean isPostBatchLocked
	 */
	public void setIsPostBatchLocked(java.lang.Boolean isPostBatchLocked)  {
		this.isPostBatchLocked = isPostBatchLocked;
	}

	public java.lang.Boolean getIsAllAwardTypes()  {
		
		return isAllAwardTypes;
	}

	public void setIsAllAwardTypes(java.lang.Boolean isAllAwardTypes)  {
		this.isAllAwardTypes = isAllAwardTypes;
	};
}