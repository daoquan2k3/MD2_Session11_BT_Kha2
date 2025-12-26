package ss11;

import java.util.Scanner;

public class ss11_kha2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Payment[] payments = new Payment[3];
        payments[0] = new CasPayment(1000.0);
        payments[1] = new CreditCardPayment(2000.0);
        payments[2] = new EWalletPayment(3000.0);

        for(Payment p : payments) {
            p.printAmount();
            p.pay();
            if (p instanceof Refundable) {
                ((Refundable)p).refund();
            } else {
               return;
            }
        }
    }

    abstract static class Payment {
        private double amount;
        public Payment(double amount) {
            this.amount = amount;
        }

        abstract void pay();
        void printAmount() {
            System.out.println(this.amount);
        }
    }

    interface Refundable {
        void refund();
    }

    static class CasPayment extends Payment {
        public CasPayment(double amount) {
            super(amount);
        }
        @Override
        void pay() {
            System.out.println("Thanh toán bằng tiền mặt");
        }
    }

    static class CreditCardPayment extends Payment implements Refundable {
        public CreditCardPayment(double amount) {
            super(amount);
        }
        @Override
        public void refund() {
            System.out.println("Đã hoàn tiền");
        }

        @Override
        void pay() {
            System.out.println("Đang thanh toán");
        }
    }

    static class EWalletPayment extends Payment implements Refundable {
        public EWalletPayment(double amount) {
            super(amount);
        }
        @Override
        public void refund() {
            System.out.println("Đã hoàn tiền vào ví điện tử");
        }

        @Override
        void pay() {
            System.out.println("Đang thanh toán");
        }
    }
}
