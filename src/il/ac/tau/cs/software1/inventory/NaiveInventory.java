package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] tokens;
	private int count;

	public NaiveInventory() {
		count = 0;
		tokens = new Collectible[INITIAL_CAPACITY];
	}

	@Override
	public void collect(Collectible collectible) {
		if (count == tokens.length){
			Collectible[] doubletokens = new Collectible[tokens.length*2];
			for (int i = 0; i < tokens.length; i++){
				doubletokens[i] = tokens[i];
			}
			tokens = doubletokens;
		}
		tokens[count] = collectible;
		count++;
	}

	@Override
	public float getTotalWeight() {	
		float weight = 0f;
		for (int i = 0; i < count; i++){
			weight = weight + tokens[i].getWeight();
		}
		return weight;
	}

	@Override
	public int getCurrentCount() {
		return count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return tokens;
	}
}
