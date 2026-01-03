public class Car{
	
	private String brand;
	private String color;
	private String make;
	private double price;

	
	//Car HAS-A Engine
	private Engine engine;
	
	public Car(String brand, String make, String color, double price,Engine engine){
		this.brand=brand;
		this.color=color;
		this.make=make;
		this.price=price;
		this.engine=engine;
	}
	
	//Car HAS-A MediaPlayer
	private MediaPlayer mediaPlayer;
	
	public String getBrand(){
		return brand;
	}
	public String getMake(){
		return make;
	}
	public double getPrice(){
		return price;
	}
	public void setPrice(double Price){
		this.price=price;
	}
	public String getColor(){
		return color;
	}
	public void setColor(String color){
		this.color=color;
	}
	//read only
	public Engine getEngine(){
		return engine;
	}
	//read only
	public MediaPlayer getMediaPlayer(){
		return mediaPlayer;
	}
	//Write Only
	public void setMediaPlayer(MediaPlayer mediaPlayer){
		this.mediaPlayer=mediaPlayer;
	}
	
	public void displayCarInfo(){
		System.out.println("Car Details:");
		System.out.println("------------");
		System.out.println("Brand: "+getBrand());
		System.out.println("Make: "+getMake());
		System.out.println("Color: "+getPrice());
		System.out.println("Price: "+getColor());
		System.out.println();
	}
}