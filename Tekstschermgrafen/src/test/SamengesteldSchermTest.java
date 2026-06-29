package test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

import org.junit.jupiter.api.Test;

import tekstschermen.Buffer;
import tekstschermen.DeelschermPositie;
import tekstschermen.SamengesteldScherm;

class SamengesteldSchermTest {

	@Test
	void testVoegToe() {
		Buffer b = new Buffer(new char[][] { { 'a','b','c','d','e','f','g','h','i','j' } } );
		SamengesteldScherm s = new SamengesteldScherm(1);
		s.voegTekstschermToe(b);
		assertEquals(1, s.getDeelschermen().size());
		assertEquals(b, s.getDeelschermen().get(0));
		assertEquals(1, b.getDeelschermPosities().size());
		assertTrue(b.getDeelschermPosities().contains(new DeelschermPositie(s,0)));
	}
	
	@Test
	void testGetTekstRE() {
		Buffer b = new Buffer(new char[][] { { 'a','b','c','d','e','f','g','h','i','j' } } );
		SamengesteldScherm s = new SamengesteldScherm(1);
		s.voegTekstschermToe(b);
		s.getTekst()[0][0] = 'r';
		assertEquals('a',s.getTeken(0,0));
	}

	@Test
	void testSetTeken() {
		Buffer b1 = new Buffer(new char[][] { { 'a','b','c','d','e','f','g','h','i','j' } } );
		Buffer b2 = new Buffer(new char[][] { { 'a','b','c','d','e','f','g','h','i','j' } } );
		SamengesteldScherm s = new SamengesteldScherm(1);
		s.voegTekstschermToe(b1);
		s.voegTekstschermToe(b2);
		assertEquals('-', s.getTeken(1,5));
		assertEquals('e', s.getTeken(2,4));
		assertEquals('e', s.getTeken(0,4));
		assertEquals(true, s.setTeken(0, 4, 'r'));
		assertEquals('r', s.getTeken(0,4));
		assertEquals('e', s.getTeken(2,4));	
		assertEquals(false, s.setTeken(1, 4, 'r'));
		assertEquals(true, s.setTeken(2, 4, 'r'));
	}
	
	@Test
	void testVerwijder() {
		Buffer b = new Buffer(new char[][] { { 'a','b','c','d','e','f','g','h','i','j' } } );
		SamengesteldScherm s = new SamengesteldScherm(1);
		s.voegTekstschermToe(b);
		s.verwijderLaatsteDeelscherm();
		assertEquals(0, s.getDeelschermen().size());
		assertEquals(0, b.getDeelschermPosities().size());
	}

	@Test
	void testGetNbSpacesPerLine() {
		Buffer b1 = new Buffer(new char[][] { { 'a','b',' ','d','e','f','g','h','i','j' } } );
		Buffer b2 = new Buffer(new char[][] { { 'a','b','c','d','e','f','g','h','i','j' } } );
		SamengesteldScherm s = new SamengesteldScherm(1);
		s.voegTekstschermToe(b1);
		s.voegTekstschermToe(b2);
		int[] spaces = s.getNbSpacesPerLine().toArray();
		assertTrue(Arrays.equals(spaces, new int[] {1,0,0}));
	}
	
	@Test
	void testForeachBuffer() {
		Buffer b1 = new Buffer(new char[][] { { 'a','b',' ','d','e','f','g','h','i','j' } } );
		Buffer b2 = new Buffer(new char[][] { { 'a','b','c','d','e','f','g','h','i','j' } } );
		SamengesteldScherm s = new SamengesteldScherm(1);
		s.voegTekstschermToe(b1);
		s.voegTekstschermToe(b2);
		ArrayList<Buffer> bufs = new ArrayList<Buffer>();
		s.foreachBuffer(b -> {
			bufs.add(b);
		});
		assertEquals(bufs, Arrays.asList(b1,b2));
	}
	
}
