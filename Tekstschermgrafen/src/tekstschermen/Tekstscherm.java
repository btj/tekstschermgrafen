package tekstschermen;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * @invar | getDeelschermPosities().stream().allMatch(p -> p != null && p.ouder() != null && 
 * 		  |                  p.pos() >= 0 && p.pos() < p.ouder().getDeelschermen().size() &&
 * 		  |                  p.ouder().getDeelschermen().get(p.pos()) == this)
 */
public abstract class Tekstscherm {
	private int rang;
	/**
	 * @representationObject
	 * @peerObjects | posities.stream().map(p -> p.ouder())
	 * @invar | posities.stream().allMatch(p -> p != null && p.ouder().deelschermen.get(p.pos()) == this)
	 */
	HashSet<DeelschermPositie> posities = new HashSet<>();
	
	/**
	 * @post | getRang() == rang
	 */
	Tekstscherm(int rang) {
		this.rang = rang;
	}
	
	public int getRang() {
		return rang;
	}
	
	/**
	 * 
	 * @post | result != null
	 * @post | Stream.of(result).allMatch(l -> l != null && l.length == 10)
	 * @post | Stream.of(result).allMatch(l -> IntStream.range(0,10).allMatch(i -> (int) l[i] >= 32))
	 * @creates | result, ...result
	 */
	public abstract char[][] getTekst();
	
	/**
	 * 
	 * @pre | 0 <= rij
	 * @pre | rij < getTekst().length
	 * @pre | 0 <= kolom
	 * @pre | kolom < getTekst()[rij].length 
	 * @post | result == getTekst()[rij][kolom]
	 */
	public char getTeken(int rij, int kolom) {
		return getTekst()[rij][kolom];
	};
	
	/**
	 * 
	 * @pre | 0 <= rij
	 * @pre | rij < getTekst().length
	 * @pre | 0 <= kolom
	 * @pre | kolom < getTekst()[rij].length 
	 * @pre | (int) c >= 32
	 * @mutates_properties | getTekst()
	 * @post | c == getTekst()[rij][kolom]
	 * @post | getTekst().length == old(getTekst()).length
	 * @post | IntStream.range(0,getTekst().length).allMatch(i -> IntStream.range(0,getTekst()[i].length).allMatch(j -> getTekst()[i][j] == (i == rij && j == kolom && result ? c : old(getTekst())[i][j])))   
	 */
	public abstract boolean setTeken(int rij, int kolom, char c);
	
	/**
	 * @creates | result
	 */
	public Set<DeelschermPositie > getDeelschermPosities() {
		return (Set<DeelschermPositie>) posities.clone();
	}
	
	public abstract void foreachBuffer(Consumer<? super Buffer> c);
	
	public IntStream getNbSpacesPerLine() {
		return Arrays.asList(getTekst()).stream().mapToInt(l -> (int) new String(l).chars().filter(c -> c == ' ').count());
	}
}
