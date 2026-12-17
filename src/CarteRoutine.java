public class CarteRoutine{

	private Lieu lieu1;

	private Lieu lieu2;

	private int point;

	public CarteRoutine(Lieu lieu1, Lieu lieu2, int point) throws Exception{
		if(lieu1 == lieu2 || lieu1 == null || lieu2 == null){
			throw new Exception("Lieu invalides");
		}
		this.lieu1 = lieu1;
		this.lieu2 = lieu2;
		if(point < 5){
			point = 5;
		}
		this.point = point;
	}

	public Lieu obtLieu1() {
		return this.lieu1;
	}

	public Lieu obtLieu2() {
		return this.lieu2;
	}

	public boolean estCompletee() {
		return false;
	}

	public int obtPoint() {
		return this.point;
	}

	public void afficher(){
		System.out.println(this.lieu1.obtNom() + " " + this.lieu2.obtNom() + " " + this.point);
	}

}
