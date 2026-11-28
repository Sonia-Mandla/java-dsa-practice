public class LongestValidParentheses {

	public static int longestValidParentheses(String s) {

		int maxLength = 0;

		for (int i = 0; i < s.length(); i++) {
			int balance = 0;

			for (int j = i; j < s.length(); j++) {
				if (s.charAt(j) == '(') {
					balance++;
				} else {
					balance--;
				}

				if (balance < 0) {
					break;
				}
				if (balance == 0) {
					int length = j - i + 1;
					maxLength = Math.max(maxLength, length);
				}
			}
		}
		return maxLength;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Parentheses String :");
		String s = sc.nextLine();

		int result = longestValidParentheses(s);
		System.out.println("Length :" + result);

		sc.close();

	}
}
