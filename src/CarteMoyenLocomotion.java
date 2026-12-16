public class CarteMoyenLocomotion extends Carte {

	private String type;

	public CarteMoyenLocomotion(){
		this.type = "DEFAULT";
	}

	public CarteMoyenLocomotion(String type){
		this.type = type;
	}

	@Override
	public void afficher(){
		System.out.println(type);
	}

	public String obtType() {
		return this.type;
	}

}
