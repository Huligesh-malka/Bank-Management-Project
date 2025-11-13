import java.sql.*;
import java.util.Scanner;

// you want to undesratnd just below go

public class BankOperations {
    private Scanner sc = new Scanner(System.in);

    public void createAccount() {
        System.out.print("Enter Account No: ");
        String accNo = sc.next();
        System.out.print("Enter Name: ");
        String name = sc.next();
        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO accounts (accNo, name, balance) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, accNo);
            ps.setString(2, name);
            ps.setDouble(3, balance);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Account created successfully!");
            } else {
                System.out.println("❌ Failed to create account!");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("❌ Account already exists!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void depositMoney() {
        System.out.print("Enter Account No: ");
        String accNo = sc.next();
        System.out.print("Enter Deposit Amount: ");
        double amount = sc.nextDouble();

        try (Connection con = DBConnection.getConnection()) {
            String query = "UPDATE accounts SET balance = balance + ? WHERE accNo = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setDouble(1, amount);
            ps.setString(2, accNo);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Deposit successful!");
            } else {
                System.out.println("❌ Account not found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void withdrawMoney() {
        System.out.print("Enter Account No: ");
        String accNo = sc.next();
        System.out.print("Enter Withdrawal Amount: ");
        double amount = sc.nextDouble();

        try (Connection con = DBConnection.getConnection()) {
            // First check balance
            String checkQuery = "SELECT balance FROM accounts WHERE accNo = ?";
            PreparedStatement psCheck = con.prepareStatement(checkQuery);
            psCheck.setString(1, accNo);
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                double balance = rs.getDouble("balance");
                if (balance >= amount) {
                    String query = "UPDATE accounts SET balance = balance - ? WHERE accNo = ?";
                    PreparedStatement ps = con.prepareStatement(query);
                    ps.setDouble(1, amount);
                    ps.setString(2, accNo);
                    ps.executeUpdate();
                    System.out.println("✅ Withdrawal successful!");
                } else {
                    System.out.println("❌ Insufficient balance!");
                }
            } else {
                System.out.println("❌ Account not found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void checkBalance() {
        System.out.print("Enter Account No: ");
        String accNo = sc.next();

        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT balance FROM accounts WHERE accNo = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, accNo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Current Balance: " + rs.getDouble("balance"));
            } else {
                System.out.println("❌ Account not found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewAccountDetails() {
        System.out.print("Enter Account No: ");
        String accNo = sc.next();

        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM accounts WHERE accNo = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, accNo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Account No: " + rs.getString("accNo"));
                System.out.println("Name      : " + rs.getString("name"));
                System.out.println("Balance   : " + rs.getDouble("balance"));
            } else {
                System.out.println("❌ Account not found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}







































































































































































































































/*public class BankOperations {
    private HashMap<String, Account> accounts = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    public void createAccount() {
        System.out.print("Enter Account No: ");
        String accNo = sc.next();
        if (accounts.containsKey(accNo)) {
            System.out.println("❌ Account already exists!");
            return;
        }
        System.out.print("Enter Name: ");
        String name = sc.next();
        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        Account account = new Account(accNo, name, balance);
        accounts.put(accNo, account);
        System.out.println("✅ Account created successfully!");
    }

    public void depositMoney() {
        System.out.print("Enter Account No: ");
        String accNo = sc.next();
        Account account = accounts.get(accNo);
        if (account != null) {
            System.out.print("Enter Deposit Amount: ");
            double amount = sc.nextDouble();
            account.deposit(amount);
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    public void withdrawMoney() {
        System.out.print("Enter Account No: ");
        String accNo = sc.next();
        Account account = accounts.get(accNo);
        if (account != null) {
            System.out.print("Enter Withdrawal Amount: ");
            double amount = sc.nextDouble();
            account.withdraw(amount);
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    public void checkBalance() {
        System.out.print("Enter Account No: ");
        String accNo = sc.next();
        Account account = accounts.get(accNo);
        if (account != null) {
            System.out.println("Current Balance: " + account.getBalance());
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    public void viewAccountDetails() {
        System.out.print("Enter Account No: ");
        String accNo = sc.next();
        Account account = accounts.get(accNo);
        if (account != null) {
            account.displayAccount();
        } else {
            System.out.println("❌ Account not found!");
        }
    }
} */
