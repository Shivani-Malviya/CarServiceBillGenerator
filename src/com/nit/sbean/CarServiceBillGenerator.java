package com.nit.sbean;

public class CarServiceBillGenerator {
	
	private double serviceCharge;
	 private double partsCost;
	 private double gstPercentage;
	 
	 
	 public CarServiceBillGenerator(double serviceCharge, double partsCost, double gstPercentage) {
		super();
		this.serviceCharge = serviceCharge;
		this.partsCost = partsCost;
		this.gstPercentage = gstPercentage;
	 }


	 public double getServiceCharge() {
		 return serviceCharge;
	 }


	 public void setServiceCharge(double serviceCharge) {
		 this.serviceCharge = serviceCharge;
	 }


	 public double getPartsCost() {
		 return partsCost;
	 }


	 public void setPartsCost(double partsCost) {
		 this.partsCost = partsCost;
	 }


	 public double getGstPercentage() {
		 return gstPercentage;
	 }


	 public void setGstPercentage(double gstPercentage) {
		 this.gstPercentage = gstPercentage;
	 }
	 
	 public  double generateFinalBill() {
		 double base = serviceCharge+partsCost;
		 double gst = (base*gstPercentage/100);
		 double total = base+gst;
		 return total;
	 }
	 
	 

}
