package tekstschermen;
import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Buffer extends Tekstscherm {
	/**
	 * @representationObject tekst
	 * @representationObjects Arrays.asList(tekst)
	 * @invar | tekst != null
	 * @invar | Stream.of(tekst).allMatch(l -> l != null && l.length == 10)
	 * @invar | Stream.of(tekst).allMatch(l -> IntStream.range(0,10).allMatch(i -> (int)l[i] >= 32))
	 */
	private char[][] tekst;
	
	/**
	 * 
	 * @pre | tekst != null
	 * @pre | Stream.of(tekst).allMatch(l -> l != null && l.length == 10)
	 * @pre | Stream.of(tekst).allMatch(l -> IntStream.range(0,10).allMatch(i -> (int) l[i] >= 32))
	 * @post | getTekst().length == tekst.length
	 * @post | IntStream.range(0,tekst.length).allMatch(i -> Arrays.equals(tekst[i],getTekst()[i]))
	 * @post | 0 == getRang()
	 * @inspects | tekst, ...tekst
	 */
	public Buffer(char[][] tekst) {
		super(0);
		this.tekst = new char[tekst.length][];
		for(int i = 0; i < tekst.length; ++i) {
			this.tekst[i] = Arrays.copyOf(tekst[i], 10);
		}
	}

	@Override
	public char[][] getTekst() {
		char[][] result = new char[tekst.length][];
		for(int i = 0; i < tekst.length; ++i) {
			result[i] = Arrays.copyOf(tekst[i], 10);
		}
		return result;
	}

	@Override
	public boolean setTeken(int rij, int kolom, char c) {
		tekst[rij][kolom] = c;
		return true;
	}
	
	public Iterator<char[]> getLines() {
		return Arrays.asList(getTekst()).iterator();
	}

	@Override
	public void foreachBuffer(Consumer<? super Buffer> c) {
		c.accept(this);
	}
}
