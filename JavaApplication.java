class JavaApplication{
	public static void execution(){
		Engine engine=new Engine(1200,4,1000);
		MediaPlayer mediaPlayer=new MediaPlayer("Boat","India",650000);
		
		//Dependency Injection - Constructor
		Car car=new Car("Hyundai","Crimson","India",989898.698,engine);
		
		car.displayCarInfo();
		car.getEngine().displayEngineInfo();
		
		//Dependency Injection   - Setter Method
		car.setMediaPlayer(mediaPlayer);
		
		car.getMediaPlayer().displayMediaPlayerInfo();
	}
}