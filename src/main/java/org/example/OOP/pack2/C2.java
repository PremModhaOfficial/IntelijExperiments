package org.example.OOP.pack2;

import java.util.*;

import org.example.OOP.pack1.A1;


public class C2 extends A1 {
	public static void main(String[] args) {
		System.out.println(A1.publicMember);
		System.out.println(A1.protectedMember);

		ArrayList<Integer> integers = new ArrayList<>(Collections.nCopies(A1.publicMember,0));

		ListIterator listIterator = new ArrayList<Integer>(integers).listIterator();

		listIterator.add(A1.protectedMember);


	}

}
