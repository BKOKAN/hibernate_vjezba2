package hr.algebra.vjezba;
import hr.algebra.vjezba.modul.Account;
import hr.algebra.vjezba.modul.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        Long acc1 = createAccount("Ana", new BigDecimal("1000"));
        Long acc2 = createAccount("Ivan", new BigDecimal("500"));

        transfer(acc1, acc2, new BigDecimal("300"));

        checkBalance(acc1);
        checkBalance(acc2);

        HibernateUtil.shutdown();
    }

    public static Long createAccount(String username, BigDecimal initialBalance) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Transaction tx = session.beginTransaction();

            Account account = new Account(username, initialBalance);
            Long id = (Long) session.save(account);

            tx.commit();

            System.out.println("Account created with ID: " + id);
            return id;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void transfer(Long fromId, Long toId, BigDecimal amount) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Transaction tx = session.beginTransaction();

            Account from = session.get(Account.class, fromId);
            Account to = session.get(Account.class, toId);

            if (from.getBalance().compareTo(amount) >= 0) {

                from.setBalance(from.getBalance().subtract(amount));
                to.setBalance(to.getBalance().add(amount));

                session.update(from);
                session.update(to);

                tx.commit();
                System.out.println("Transfer successful!");

            } else {
                tx.rollback();
                System.out.println("Not enough balance!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void checkBalance(Long id) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Account account = session.get(Account.class, id);

            System.out.println("Account: " + account.getUsername() + " | Balance: " + account.getBalance());
        }
    }
}