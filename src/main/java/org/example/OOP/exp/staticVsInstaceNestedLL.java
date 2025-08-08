
package org.example.OOP.exp;

public class staticVsInstaceNestedLL {
	public static void main(String[] args) {
		System.out.println("staticVsInstaceNestedLL.main()");

		double d = 23.33d;
		if (d >= 23) {
			System.out.println(d);
		}
	}
}

class StaticVarInNestedClass {
	class NestedwithStatic {
		static int someData;
	}

}

class VarInClass {
	int someData;

	class NestedwithoutStatic {
	}
}
