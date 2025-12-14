package edu.chdtu.group.artem.laba;

import java.util.*;

// ЛАБОРАТОРНА РОБОТА №1
// КЛАСИ, ІНТЕРФЕЙСИ, МАТЕМАТИЧНІ МЕТОДИ

// Інтерфейс для обʼєктів, які можуть нараховувати відсотки
interface Interestable {
    double calculateInterest();
}

// Інтерфейс для виводу інформації
interface Printable {
    void printInfo();
}

// Клас з математичними методами
class MathUtils {

    // Сума елементів масиву
    static int sum(int[] array) {
        int result = 0;
        for (int x : array) {
            result += x;
        }
        return result;
    }

    // Мінімум і максимум
    static int[] minMax(int[] array) {
        int min = array[0];
        int max = array[0];

        for (int x : array) {
            min = Math.min(min, x);
            max = Math.max(max, x);
        }
        return new int[]{min, max};
    }

    // Рекурсивний факторіал
    static long factorialRec(int n) {
        if (n <= 1) return 1;
        return n * factorialRec(n - 1);
    }
}

// ЛАБОРАТОРНІ РОБОТИ №2–3
// НАСЛІДУВАННЯ, ПОЛІМОРФІЗМ, ІНКАПСУЛЯЦІЯ

// Базовий клас
class Person {
    protected String name;

    public Person(String name) {
        this.name = name;
    }
}

// Клієнт банку
class Customer extends Person {
    public Customer(String name) {
        super(name);
    }
}

// VIP клієнт
class VIPCustomer extends Customer {
    public VIPCustomer(String name) {
        super(name);
    }
}

// Банківський рахунок
class Account implements Interestable, Printable {

    // Інкапсульоване поле
    private double balance;

    // Поповнення
    public void deposit(double amount) {
        balance += amount;
    }

    // Отримання балансу
    public double getBalance() {
        return balance;
    }

    // Нарахування відсотків
    @Override
    public double calculateInterest() {
        return balance * 0.05;
    }

    // Вивід інформації
    @Override
    public void printInfo() {
        System.out.println("Account balance: " + balance);
    }
}

// ЛАБОРАТОРНА РОБОТА №4
// ПОРОДЖУВАЛЬНІ ПАТЕРНИ

// Singleton сервіс банку
class BankService {

    private static volatile BankService instance;

    private BankService() {}

    // Потокобезпечний Singleton
    public static BankService getInstance() {
        if (instance == null) {
            synchronized (BankService.class) {
                if (instance == null) {
                    instance = new BankService();
                }
            }
        }
        return instance;
    }

    // Factory Method
    public Account createAccount() {
        return new Account();
    }
}

// ЛАБОРАТОРНА РОБОТА №5
// ПОВЕДІНКОВІ ПАТЕРНИ

// Strategy
interface PaymentStrategy {
    void pay(double amount);
}

// Оплата готівкою
class CashPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid cash: " + amount);
    }
}

// Оплата карткою
class CardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid by card: " + amount);
    }
}

// Контекст стратегій
class PaymentContext {
    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void execute(double amount) {
        strategy.pay(amount);
    }
}

// Observer
interface Observer {
    void update(String message);
}

// Логер
class BankLogger implements Observer {
    @Override
    public void update(String message) {
        System.out.println("[LOG]: " + message);
    }
}


// ЛАБОРАТОРНА РОБОТА №6
// СТРУКТУРНІ ПАТЕРНИ

// Facade
class BankFacade {
    private final Account account = new Account();

    public void deposit(double amount) {
        account.deposit(amount);
    }

    public double balance() {
        return account.getBalance();
    }
}

// Decorator
interface AccountDecorator {
    double getBalance();
}

// Базовий декоратор
class BasicAccount implements AccountDecorator {
    protected Account account;

    public BasicAccount(Account account) {
        this.account = account;
    }

    @Override
    public double getBalance() {
        return account.getBalance();
    }
}

// Декоратор з бонусом
class BonusAccount extends BasicAccount {

    public BonusAccount(Account account) {
        super(account);
    }

    @Override
    public double getBalance() {
        return super.getBalance() + 100;
    }
}

// Proxy
class AccountProxy {
    private final Account account;

    public AccountProxy(Account account) {
        this.account = account;
    }

    public double getBalance() {
        System.out.println("Proxy access to account");
        return account.getBalance();
    }
}

// =====================================================
// MAIN
// =====================================================

public class Main {

    public static void main(String[] args) {

        System.out.println("=== LAB 1 ===");
        int[] arr = {1, 2, 3, 4};
        System.out.println("Sum = " + MathUtils.sum(arr));
        System.out.println("Factorial(5) = " + MathUtils.factorialRec(5));

        System.out.println("\n=== LAB 2–3 ===");
        Customer customer = new VIPCustomer("Artem");
        Account account = new Account();
        account.deposit(500);
        account.printInfo();

        System.out.println("\n=== LAB 4 ===");
        BankService bank = BankService.getInstance();
        Account acc2 = bank.createAccount();
        acc2.deposit(300);
        acc2.printInfo();

        System.out.println("\n=== LAB 5 ===");
        PaymentContext context = new PaymentContext();
        context.setStrategy(new CashPayment());
        context.execute(200);
        context.setStrategy(new CardPayment());
        context.execute(400);

        System.out.println("\n=== LAB 6 ===");
        BankFacade facade = new BankFacade();
        facade.deposit(600);
        System.out.println("Facade balance: " + facade.balance());

        AccountDecorator decorated = new BonusAccount(account);
        System.out.println("Decorated balance: " + decorated.getBalance());

        AccountProxy proxy = new AccountProxy(account);
        System.out.println("Proxy balance: " + proxy.getBalance());
    }
}
