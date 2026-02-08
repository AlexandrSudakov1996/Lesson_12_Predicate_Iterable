package inter;

import java.util.Iterator;

public class MyString implements Iterable<Character> {
	private StringBuilder str;

	public MyString(String str) {

		this.str = new StringBuilder(str);
	}

	public StringBuilder getStr() {
		return str;
	}

	public void setStr(StringBuilder str) {
		this.str = str;
	}

	@Override
	public String toString() {
		return "MyString [str=" + str + "]";
	}

	public static void main(String[] args) {
		MyString myStr = new MyString("two beer or not two beer");
		System.out.println(myStr);
		System.out.println("111111111111111111111111");
		for (Character ch : myStr) {
			System.out.print("[" + ch + "]");
		}
		System.out.println("\n222222222222222222222222");
		for (Character ch : myStr) {
			System.out.print("[" + ch + "]");
		}
		System.out.println("\n===========================");
		Iterator<Character> it = myStr.iterator();
		while (it.hasNext()) {
			System.out.print("[" + it.next() + "]");

		}
		System.out.println("\n@@@@===========================");
		while (it.hasNext()) {
			System.out.print("[" + it.next() + "]");

		}
		Iterator<Character> it1 = myStr.iterator();
		System.out.println("\n!!!!!!!!!===========================");
		while (it1.hasNext()) {
			System.out.print("[" + it1.next() + "]");

		}
	}

	@Override
	public Iterator<Character> iterator() {

		return new MyStringIterator(str);
	}
}
