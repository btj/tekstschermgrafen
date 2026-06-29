package tekstschermen;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.IntStream;

import logicalcollections.LogicalList;
import logicalcollections.LogicalSet;


/**
 * @invar | IntStream.range(0,getDeelschermen().size()).allMatch(i -> getDeelschermen().get(i).getDeelschermPosities().contains(new DeelschermPositie(this,i)))
 */
public class SamengesteldScherm extends Tekstscherm {
	/**
	 * @invar | deelschermen != null
	 * @invar | deelschermen.stream().allMatch(s -> s != null)
	 * @invar | IntStream.range(0,deelschermen.size()).allMatch(i -> deelschermen.get(i).posities.contains(new DeelschermPositie(this,i)))
	 * @representationObject deelschermen
	 * @peerObjects deelschermen..
	 */
	ArrayList<Tekstscherm> deelschermen = new ArrayList<>();
	
	/**
	 * 
	 * @post | rang == getRang()
	 * @post | getDeelschermen().isEmpty()
	 */
	public SamengesteldScherm(int rang) {
		super(rang);
	}
	
	/**
	 * @post | result != null
	 * @post | result.stream().allMatch(i -> i != null)
	 * @creates | result
	 */
	public List<Tekstscherm> getDeelschermen() {
		return (List<Tekstscherm>) deelschermen.clone();
	}

	/**
	 * 
	 * @creates | result, Stream.of(result)
	 */
	@Override
	public char[][] getTekst() {
		ArrayList<char[]> result = new ArrayList<>();
		deelschermen.stream().forEach(s -> {
			result.addAll(Arrays.asList(s.getTekst()));
			result.add(new char[] { '-', '-', '-', '-', '-', '-', '-', '-', '-', '-'});
		});
		if(!result.isEmpty()) { result.removeLast(); }
		return result.toArray(new char[][] {});
	}
	

	/**
	 * @throws IllegalStateException | getDeelschermen().isEmpty()
	 * @mutates_properties | getDeelschermen(), old(getDeelschermen()).get(getDeelschermen().size()).getDeelschermPosities()
	 * @post | getDeelschermen().equals(LogicalList.minusAt(old(getDeelschermen()),old(getDeelschermen()).size()-1))
	 * @post | old(getDeelschermen()).get(getDeelschermen().size()).getDeelschermPosities().equals(
	 * 	     |     LogicalSet.minus(old(getDeelschermen()).get(getDeelschermen().size()).getDeelschermPosities(),new DeelschermPositie(this,getDeelschermen().size())))
	 */
	public void verwijderLaatsteDeelscherm() {
		if(getDeelschermen().isEmpty()) { throw new IllegalStateException(); }
		Tekstscherm s = deelschermen.removeLast();
		s.posities.remove(new DeelschermPositie(this,deelschermen.size()));
	}
	
	/**
	 * 
	 * @mutates_properties | getDeelschermen(), s.getDeelschermPosities()
	 * @throws IllegalArgumentException | s == null
	 * @throws IllegalArgumentException | s.getRang() >= getRang()
	 * @post | getDeelschermen().size() == old(getDeelschermen().size()) + 1
	 * @post | IntStream.range(0,getDeelschermen().size()-1).allMatch(i -> getDeelschermen().get(i) == old(getDeelschermen()).get(i))
	 * @post | getDeelschermen().get(getDeelschermen().size() - 1) == s
	 * @post | s.getDeelschermPosities().equals(
	 * 	     |     LogicalSet.plus(old(s.getDeelschermPosities()),new DeelschermPositie(this,getDeelschermen().size()-1)))
	 */
	public void voegTekstschermToe(Tekstscherm s) {
		if(s == null) { throw new IllegalArgumentException(); }
		if(s.getRang() >= getRang()) { throw new IllegalArgumentException(); }
		deelschermen.add(s);
		s.posities.add(new DeelschermPositie(this,deelschermen.size() - 1));
	}
	
	/**
	 * @mutates_properties | getTekst()
	 * @post | getTekst().length == old(getTekst()).length
	 * @post | IntStream.range(0,getTekst().length).allMatch(i -> IntStream.range(0,getTekst()[i].length).allMatch(j -> getTekst()[i][j] == (i == rij && j == kolom && result ? c : old(getTekst())[i][j])))   
	 * @throws IllegalArgumentException | rij < 0
	 * @throws IllegalArgumentException | rij >= getTekst().length
	 * @throws IllegalArgumentException | 0 > kolom
	 * @throws IllegalArgumentException | kolom >= getTekst()[rij].length 
	 * @throws IllegalArgumentException | c < 32
	 */
	@Override
	public boolean setTeken(int rij, int kolom, char c) {
		if(rij < 0 || rij >= getTekst().length) {
			throw new IllegalArgumentException();
		}
		if(kolom < 0 || kolom >= getTekst()[rij].length) {
			throw new IllegalArgumentException();
		}
		if( c < 32 ) {
			throw new IllegalArgumentException();
		}
		for( Tekstscherm s : deelschermen ) {
			char[][] st = s.getTekst();
			if(rij < st.length) {
				return s.setTeken(rij, kolom, c);
			}
			if(rij == st.length) {
				return false;
			}
			rij -= st.length + 1;
		}
		// unreachable
		return false;
	}

	@Override
	public void foreachBuffer(Consumer<? super Buffer> c) {
		deelschermen.forEach(s -> s.foreachBuffer(c));
	}
}
