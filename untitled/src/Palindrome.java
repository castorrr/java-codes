void main() {
    Integer number = 121;

    if (isPalindrome(number))
        IO.println("Palindrome");
}

private boolean isPalindrome(Integer number) {
    String parseNumber = Integer.toString(number);
    String reversed = new StringBuilder(number).reverse().toString();

    return parseNumber.equals(reversed);
}
