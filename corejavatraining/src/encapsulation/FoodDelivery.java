package encapsulation;

 class Order {
	private int orderId;
	private String customerName;
	private double totalAmount;
	private String orderStatus;
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getOrderId() {
		return orderId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public void setTotalAmount(double totalAmount) {
		if(totalAmount>=0)
		{
		this.totalAmount = totalAmount;
		}
		else
		{
			System.out.println("Total Amount cannot be negative");
		}
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setOrderStatus(String orderStatus) {
		if((orderStatus.equals("Pending"))||(orderStatus.equals("Preparing"))||(orderStatus.equals("Delivered"))||(orderStatus.equals("Cancelled")))
				{
		this.orderStatus = orderStatus;
				}
	}
	public String getOrderStatus() {
		return orderStatus;
	}
 }
	 class FoodDelivery {
		 public static void main(String[] args) {
			Order o =new Order();
			o.setOrderId(100);
			System.out.println(o.getOrderId());
			o.setCustomerName("Raghu");
			System.out.println(o.getCustomerName());
			o.setOrderStatus("Pending");
			System.out.println(o.getOrderStatus());
			o.setTotalAmount(1000);
			System.out.println(o.getTotalAmount());
		}
	 }
	


