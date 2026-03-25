package com.tracker;

public class Stock {

	static int totalstocks;
	String tickerSymbol;
	double currentPrice;

	Stock(String tickerSymbol, double currentPrice) {
		this.tickerSymbol = tickerSymbol;
		this.currentPrice = currentPrice;
		Stock.totalstocks++;
	}

	static int getTotalStocks() {
		return totalstocks;
	}

	void updatePrice(double price) {
		System.out.println("******");
		System.out.println("price get updated by " + price);
		this.currentPrice = this.currentPrice + price;
		System.out.println("*******");
	}

	void displayStockInfo() {
		System.out.println(this.tickerSymbol + " " + this.currentPrice);
	}

	public static void main(String[] args) {
		Stock s = new Stock("infy", 567);
		Stock s1 = new Stock("TCS", 1200);

		s.displayStockInfo();
		s1.updatePrice(100);
		s1.displayStockInfo();
		System.out.println("Total available Stock = " + Stock.getTotalStocks());

	}

}
