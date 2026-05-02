package ExceptionHandling;

public class Fianlly {
	public static int getNum(String name) {
		if (name.equals("amulrani")) {
			try {

				int marks = 90 / 0;
				return marks;

			} catch (ArithmeticException e) {
				return 40;
			}
			finally {
				return 10;
			}
		} else if (name.equals("siitha")) {
			return 100;
		} else {
			return 50;
		}

	}

	public static void main(String[] args) {
		System.out.println(getNum("amulrani"));
	}

}
