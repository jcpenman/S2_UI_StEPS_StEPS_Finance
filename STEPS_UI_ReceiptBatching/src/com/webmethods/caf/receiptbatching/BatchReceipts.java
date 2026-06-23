package com.webmethods.caf.receiptbatching;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;

import com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.insertbatchpayments_wsd.Receipts;
import com.webmethods.caf.receiptbatching.Payment;

/**
 * Holds an array list of Payment objects representing re-payments, the batch receipts total 
 * and a selected receipt number. 
 * Represents the whole batch receipt to be posted. 
 * Relates to the batch receipts panel on the portlet
 * @author John Wynne
 */
public class BatchReceipts extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String selected_receipt_no = "";
	private java.lang.String batchReceiptsTotal = "0.00";
	private ArrayList<Payment> payments = new ArrayList<Payment>();

	/**
	 * Gets all payments in the batch 
	 * @return ArrayList<Payment> - list of repayments
	 */
	public ArrayList<Payment> getPayments() {
		return payments;
	}

	/**
	 * Gets the number of payments imn the batch
	 * @return String - number of payments 
	 */
	public String getNumberOfReceipts(){
		return String.valueOf(payments.size());
	}	
	
	/**
	 * Gets the number of receipt that has been selected 
	 * in the batch receipts table for deleting or editing
	 *  
	 * @return - String, selected_receipt_no 
	 */
	public java.lang.String getSelectedReceipt_no()  {		
		return selected_receipt_no;
	}

	/**
	 * Gets all receipts in batch (receipt same as payment just a different object)
	 * 
	 * @return Receipts[] - all payments in batch
	 */
	public Receipts[] getBatchReceipts(){
		
		Receipts[] receipts = new Receipts[payments.size()];		

		int receiptNo = 0;
		Iterator<Payment> paymntIt = payments.iterator();		
		while(paymntIt.hasNext()){
			
			Payment paymnt = paymntIt.next();					
			Receipts rec = new Receipts();			
	
			rec.setAmount(paymnt.getAmount());
			rec.setAward_type(paymnt.getAward_type());
			rec.setAward_type_value(paymnt.getAward_type_value());
			rec.setBatch_date(convertDateToString(paymnt.getBatch_date()));						
			rec.setBatch_reference(paymnt.getBatch_reference());
			rec.setMethod(paymnt.getMethod());
			rec.setMethod_value(paymnt.getMethod_value());			
			rec.setPayer(paymnt.getPayer());								
			rec.setPayer_payment_id(paymnt.getPayer_payment_id());			
			rec.setPayer_ref(paymnt.getPayer_ref());			
			rec.setPayer_type(paymnt.getPayer_type());
			rec.setPayer_value(paymnt.getPayer_value());			
			rec.setPayment_date(convertDateToString(paymnt.getPayment_date()));			
			rec.setReceipt_no(paymnt.getReceipt_no());
			rec.setReceipt_type(paymnt.getReceipt_type());			
			rec.setReceipt_type_value(paymnt.getReceipt_type_value());					
			
			receipts[receiptNo] = rec;								
			receiptNo++;
		}				
	
		return receipts;				
	}	
	
	/**
	 * Adds a Payment object array list payments
	 * Returns true if successful otherwise false 
	 * @param Payment - Payment object
	 * @param String -  receiptType
	 * @return Boolean - added payment successfully to batch
	 */
	public Boolean addPayment(Payment payment, String receiptType){

		payment.setReceipt_no(String.valueOf(payments.size() + 1));					
		
		Boolean retVal = true;
		
		if (receiptType.equals("4")){ // validate if receipt type is receipt			
			if (!isValidPayment(payment)){
				retVal = false;
			}						
		}
		
		if (retVal){
			payments.add(payment);		
			batchReceiptsTotal = addTotal(this.getBatchReceiptsTotal(), payment.getAmount());			
		}
		
		return retVal;
	}

	/**
	 * Sets the value of array list payments
	 * 
	 * @param ArrayList<Payment> - payments 
	 */
	public void setPayments(ArrayList<Payment> payments) {
		this.payments = payments;
	}

	/**
	 * Sets the receipt number of a payment that is to be edited or deleted
	 * 
	 * @param - String, selected_receipt_no 
	 */
	public void setSelectedReceipt_no(java.lang.String receipt_no)  {
		this.selected_receipt_no = receipt_no;
	}

	/**
	 * Removes a payment from array list payments
	 * @param String - receiptNo
	 * @return Boolean - true if successful otherwise false
	 */
	public boolean removePayment(String receiptNo){	
					
		if (payments.size() > 0){

			Iterator<Payment> paymntIt = payments.iterator();
			
			while(paymntIt.hasNext()){				
				Payment paymnt = paymntIt.next();					
				if (paymnt.getReceipt_no().equals(selected_receipt_no)){
					batchReceiptsTotal = subTotal(batchReceiptsTotal, paymnt.getAmount());
					payments.remove(paymnt);
					break;
				} 
			}
			
			return true;			
		} else {
			return false;
		}
	}

	/**
	 * Sorts the array list payments
	 */
	public void sortBatchReceipts(){
		Collections.sort(payments);
	}

	/**
	 * Updates the amount value of a Payment object 
	 * @param Payment - chngPymnt
	 * @param String -  oldAmnt
	 */
	public void updateBatchReceipt(Payment chngPymnt, String oldAmnt) {
				
		Iterator<Payment> paymntIt = payments.iterator();						
			
		while(paymntIt.hasNext()){
			Payment paymnt = paymntIt.next();
			if (paymnt.getReceipt_no().equals(selected_receipt_no)){											
				batchReceiptsTotal = subTotal(batchReceiptsTotal, oldAmnt);
				batchReceiptsTotal = addTotal(batchReceiptsTotal, chngPymnt.getAmount());				
			    try{
					DecimalFormat df = new DecimalFormat("0.00");			
					paymnt.setAmount(df.format(Double.valueOf(chngPymnt.getAmount())));              
			    }catch(NumberFormatException e){
			    	paymnt.setAmount(oldAmnt);
			    }							
				paymnt.setPayer(chngPymnt.getPayer());
				paymnt.setAward_type(chngPymnt.getAward_type());
				paymnt.setAward_type_value(chngPymnt.getAward_type_value());
				paymnt.setMethod(chngPymnt.getMethod());
				paymnt.setMethod_value(chngPymnt.getMethod_value());				
			}
		}
			
		this.sortBatchReceipts();
	}
		
	/**
	 * Checks if total is a valid value
	 * @param String - btchTot
	 * @return Boolean - if valid returns true otherwise false
	 */
	public Boolean IsTotalValid(String btchTot){
				
		Double batchTotal = Double.valueOf(batchReceiptsTotal);
		Double expectedBatchTotal = Double.valueOf(btchTot);
		
		if ( batchTotal.equals(expectedBatchTotal)){
			return true;
		} else {
			return false;
		}
				
	}
	/**
	 * Gets the batch receipts total
	 * @return String - batch receipts total value
	 */
	public String getBatchReceiptsTotal() {
		return batchReceiptsTotal;
	}

	/**
	 * Sets the batch receipts total
	 * @param String - batchReceiptsTotal
	 */
	public void setBatchReceiptsTotal(String batchReceiptsTotal) {
		this.batchReceiptsTotal = batchReceiptsTotal;
	}

	/**
	 * Checks if the Payment is valid
	 * @param Payment - paymnt 
	 * @return Boolean - true if valid otherwise false
	 */
	private Boolean isValidPayment(Payment paymnt) {
		
		Boolean retVal = true;
		if ( paymnt.getAmount().equals("") || paymnt.getPayer_value().equals("") || paymnt.getAward_type_value().equals("") || paymnt.getMethod_value().equals("") )
		{
			retVal = false;
		} 
		
		return retVal;
	}

	/**
	 * Adds values together, formats and returns total. 
	 * @param String - oldTot
	 * @param String - val
	 * @return String - formatted total value
	 */
	private String addTotal(String oldTot, String val){		
		return String.format("%.2f", Double.valueOf(oldTot) + Double.valueOf(val));
	}

	/**
	 * Subtracts one value from another, formats and returns result.
	 * @param String - oldTot
	 * @param String - val
	 * @return String - formatted total value
	 */
	private String subTotal(String oldTot, String val){		
		return String.format("%.2f", Double.valueOf(oldTot) - Double.valueOf(val));
	}
	
	/**
	 * Converts date to String
	 * @param Date - date 
	 * @return String - date as a String
	 */
	private String convertDateToString(Date date) {
		
		String stringDate =  "";
		
		if (date != null) {
			SimpleDateFormat formatDate = new SimpleDateFormat("dd/MM/yyyy"); 		
			stringDate = formatDate.format(date);			
		} else {
			
		}
				
		return stringDate;		
	}		

	/**
	 * Gets the selected receipt from payments arrayList 
	 * @param String - rec_no
	 * @return Payment - the selected payment
	 */
	public Payment getSelectedReceipt(String rec_no) {
		
		Payment retVal = null;
		
		Iterator<Payment> paymntIt = payments.iterator();		
		while(paymntIt.hasNext()){
			Payment paymnt = paymntIt.next();
			if (paymnt.getReceipt_no().equals(rec_no)){					
				retVal = paymnt;
				break;
			}
		}		
				
		return retVal;
	}	
	
	/**
	 * Releases and clears all old values 
	 */
    protected void release() {
    	payments.clear();
    	selected_receipt_no = "";
    	batchReceiptsTotal = "0.00"; 
    };
}