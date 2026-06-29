package test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

import tekstschermen.Buffer;

class BufferTest {

	@Test
	void testCreateBuffer() {
		char[] l = new char[] { 'a','b','c','d','e','f','g','h','i','j'};
		char[][] ls = new char[][] { l };
		Buffer b = new Buffer(ls);
		assertEquals(0, b.getRang());
		assertEquals(1, b.getTekst().length);
		assertArrayEquals(b.getTekst()[0],l);
	}
	
	@Test
	void testCreateBufferRE() {
		char[] l = new char[] { 'a','b','c','d','e','f','g','h','i','j'};
		char[][] ls = new char[][] { l };
		Buffer b = new Buffer(ls);
		l[3] = 'r';
		assertEquals('d', b.getTeken(0,3));
	}
	@Test
	void testCreateBufferRE2() {
		char[] l = new char[] { 'a','b','c','d','e','f','g','h','i','j'};
		char[][] ls = new char[][] { l };
		Buffer b = new Buffer(ls);
		ls[0] = null;
		assertNotNull(b.getTekst()[0]);
	}

	@Test
	void testGetTekstRE() {
		char[] l = new char[] { 'a','b','c','d','e','f','g','h','i','j'};
		char[][] ls = new char[][] { l };
		Buffer b = new Buffer(ls);
		b.getTekst()[0][0] = 'r';
		assertEquals('a',b.getTeken(0,0));
	}

	
	@Test void testSetTeken() {
		char[] l = new char[] { 'a','b','c','d','e','f','g','h','i','j'};
		char[][] ls = new char[][] { l };
		Buffer b = new Buffer(ls);
		b.setTeken(0,4,'r');
		assertEquals('r', b.getTeken(0, 4));
	}
	
	@Test
	void testGetLines() {
		Buffer b = new Buffer(new char[][] { { 'a','b','c','d','e','f','g','h','i','j' },
											 { 'b','b','c','d','e','f','g','h','i','j' } } );
		var i = b.getLines();
		assertTrue(i.hasNext());
		assertTrue(Arrays.equals(new char[] { 'a','b','c','d','e','f','g','h','i','j' }, i.next()));
		assertTrue(i.hasNext());
		assertTrue(Arrays.equals(new char[] { 'b','b','c','d','e','f','g','h','i','j' }, i.next()));
		assertFalse(i.hasNext());
	}
	
	@Test
	void testGetLinesRE() {
		Buffer b = new Buffer(new char[][] { { 'a','b','c','d','e','f','g','h','i','j' },
											 { 'b','b','c','d','e','f','g','h','i','j' } } );
		var i = b.getLines();
		i.next()[4] = 'r';
		assertEquals('e', b.getTeken(0,4));
	}

}
