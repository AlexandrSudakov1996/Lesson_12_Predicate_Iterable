import java.util.Arrays;
import java.util.function.Predicate;

public class PredicateAppl {

	public static void main(String[] args) {
		int[] array = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		int[] oddNumbers = getNumbers(array, new OddNumberPredicate());
		int[] evenNumbers = getNumbers(array, new EvenNumberPredicate());
		int[] numbersDivideBy3 = getNumbers(array, new DivideBy3Predicate());
		int[] rangeNumbers = getNumbers(array, new RangePredicate(2, 8)
//		{
//
//			@Override
//			public boolean test(Integer t) {
//
//				return t > 2 && t < 7;
//			}
//		}
		);
		
		int[] evenNumbers1 = getNumbers(array, new OddNumberPredicate().negate());
		displayNumbers("oddNumbers", oddNumbers);
		displayNumbers("evenNumbers", evenNumbers);
		displayNumbers("evenNumbers1", evenNumbers1);
		displayNumbers("numbersDivideBy3", numbersDivideBy3);
		displayNumbers("rangeNumbers", rangeNumbers);
		int[] rNumbers = getNumbers(array, new OddNumberPredicate().and(new RangePredicate(2, 8)));
		displayNumbers("rNumbers", rNumbers);
		int[] rNumbers1 = getNumbers(array, new OddNumberPredicate().or(new RangePredicate(2, 8)));
		displayNumbers("rNumbers1", rNumbers1);
	}

	private static int[] getNumbers(int[] array, Predicate<Integer> p) {
		int count = counter(array, p);
		int[] res = new int[count];
		if (count > 0) {
			int iRes = 0;
			for (int i : array) {
				if (p.test(i))
					res[iRes++] = i;
			}
		}
		return res;
	}

	private static int counter(int[] array, Predicate<Integer> p) {
		int count = 0;
		for (int i : array) {
			if (p.test(i))
				count++;
		}
		return count;
	}

	private static void displayNumbers(String string, int[] array) {
		System.out.println(string);
		System.out.println(Arrays.toString(array));
		System.out.println("=============================");

	}

}
