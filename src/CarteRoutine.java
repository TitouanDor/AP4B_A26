public class CarteRoutine extends Carte {

	private Lieu lieu1;

	private Lieu lieu2;

	private int point;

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
		return 0;
	}

}
