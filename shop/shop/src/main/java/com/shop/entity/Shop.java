	package com.shop.entity;
	
	import jakarta.persistence.Entity;
	import jakarta.persistence.Id;
	
	@Entity
	public class Shop {
		
		@Id
	    public int productId;
		public String itemName;
		public int itemPrice;
		public String type;
		
		public Shop() {}
	
		public Shop(String itemName, int itemPrice, String type) {
			super();
			this.itemName = itemName;
			this.itemPrice = itemPrice;
			this.type = type;
		}
	
		public String getItemName() {
			return itemName;
		}
	
		public void setItemName(String itemName) {
			this.itemName = itemName;
		}
	
		public int getItemPrice() {
			return itemPrice;
		}
	
		public void setItemPrice(int itemPrice) {
			this.itemPrice = itemPrice;
		}
	
		public String getType() {
			return type;
		}
	
		public void setType(String type) {
			this.type = type;
		}
		
	}
