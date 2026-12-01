Code Review Findings - BankingSystem.java

Reviewer: retrospect123

Total Issues: 10



1\. Unclear Parameter and Scanner Names (Naming Conventions)

&#x20;  - Issue: Single-letter parameter 'a' in deposit(double a) and withdraw(double a), plus 'sc' for Scanner, are unclear.

&#x20;  - Fix: Rename 'a' to 'amount' and 'sc' to 'scanner'. Also rename display() to displayAccount().



2\. Poor Spacing and Missing Comments (Code Formatting)

&#x20;  - Issue: Methods and variables have no blank lines between them, and there are no comments explaining what each method does.

&#x20;  - Fix: Add blank lines between fields and methods, and add brief comments.



3\. Negative Withdrawal Allows Free Money (Logical Error)

&#x20;  - Issue: In withdraw(double a), if a user enters a negative number (like -500), 'a <= balance' is true and 'balance - (-500)' actually adds money to the account.

&#x20;  - Fix: Reject any withdrawal amount that is less than or equal to 0.



4\. No Validation on Deposit Amount (Input Validation)

&#x20;  - Issue: deposit(double a) allows 0 or negative amounts (like -200), which reduces the user's balance during a deposit.

&#x20;  - Fix: Only allow deposit amounts greater than 0.



5\. Program Crashes on Non-Numeric Input (Exception Handling)

&#x20;  - Issue: Entering letters or symbols into sc.nextInt() or sc.nextDouble() throws an InputMismatchException and crashes the program. Also, the Scanner is never closed.

&#x20;  - Fix: Validate input using hasNextInt() / hasNextDouble() (or try-catch) and close the Scanner on exit.



6\. Unprotected Account Variables (Encapsulation)

&#x20;  - Issue: accountName and balance do not have the 'private' modifier, allowing other classes in the same package to modify them directly without validation.

&#x20;  - Fix: Declare accountName and balance as 'private'.



7\. Sensitive Account Data Exposed Without Masking or PIN (Security)

&#x20;  - Issue: Account details and balance can be viewed or withdrawn immediately without any PIN/authentication check, and account info is exposed directly.

&#x20;  - Fix: Add a simple PIN verification check before allowing access or transactions, and restrict direct field access.



8\. Tight Coupling Between Logic and Console Output (Maintainability)

&#x20;  - Issue: deposit() and withdraw() mix balance calculations with System.out.println() statements and return void, making the methods hard to reuse or test.

&#x20;  - Fix: Have deposit() and withdraw() return a boolean (true/false) to indicate success or failure.



9\. Balance Can Become NaN or Infinite (Software Reliability)

&#x20;  - Issue: If Double.NaN or Double.POSITIVE\_INFINITY is passed into deposit() or withdraw(), the account balance becomes corrupted into an invalid state.

&#x20;  - Fix: Check Double.isNaN(amount) and Double.isInfinite(amount) before updating the balance.



10\. Missing Automated Test Cases (Testing)

&#x20;   - Issue: The program relies purely on manual Scanner menu input and has no test cases verifying deposits, withdrawals, overdrafts, or invalid inputs.

&#x20;   - Fix: Add a test method (or test cases) that verifies valid transactions, negative amounts, and overdraft attempts.

