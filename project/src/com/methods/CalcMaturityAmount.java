package com.methods;

public class CalcMaturityAmount {
	static double simpleInterest(int p,int t,int r) {
		double si=(p*t*r)/100.0;
		double si_maturityamount=p+si;
		return si_maturityamount;
	}
	static double compoundInterest(int p,int t,int r) {
		double ci=p*Math.pow(1+r/100.0,t)-p;
		double ci_maturityamount=p+ci;
		return ci_maturityamount;
	}
	static void displayResults() {
		double simpleinterest=simpleInterest(100,6,4);
		double compoundinterest=compoundInterest(200,5,3);
		System.out.println("SI Maturity Amount:"+simpleinterest);
		System.out.println("CI Maturity Amount:"+compoundinterest);
	}

	public static void main(String[] args) {
		displayResults();
		
		

	}

}
