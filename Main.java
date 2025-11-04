package week08.adhityo.id.ac.umn;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Item> ListOfItems = new ArrayList<Item>();
    static ArrayList<Payment> ListOfPayments = new ArrayList<Payment>();
    static Scanner s = new Scanner(System.in);

    public static void seedData() {
        ListOfItems.add(new Item("Kulkas", "Elektronik", 4800000));
        ListOfItems.add(new Item("TV", "Elektronik", 1280000));
        ListOfItems.add(new Item("Laptop", "Komputer", 6000000));
        ListOfItems.add(new Item("PC", "Komputer", 12000000));
    }

    public static void printItem(Item item) {
        System.out.println("Nama : " + item.getName());
        System.out.println("Tipe : " + item.getType());
        System.out.println("Harga : " + item.getPrice());
    }

    public static void main(String[] args) {
        int opt = 0;
        seedData();
        
        do {
            System.out.println("--Program Toko Elektronik--");
            System.out.println("1. Pesan Barang");
            System.out.println("2. Lihat Pesanan");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            opt = s.nextInt();
            s.nextLine(); //

            if (opt == 1) {
                System.out.println("---Daftar Barang---");
                for (int i = 0; i < ListOfItems.size(); i++) {
                    System.out.println("No: " + (i + 1));
                    printItem(ListOfItems.get(i));
                    System.out.println("");
                }
                System.out.print("Pilih : ");
                int itemChoice = s.nextInt() - 1;
                s.nextLine(); 

                if (itemChoice < 0 || itemChoice >= ListOfItems.size()) {
                    System.out.println("Pilihan tidak valid.");
                    continue;
                }

                Item selectedItem = ListOfItems.get(itemChoice);
                System.out.println("Nama : " + selectedItem.getName());
                System.out.println("Tipe : " + selectedItem.getType());
                System.out.println("Harga: " + selectedItem.getPrice());

                System.out.println("---Tipe pembayaran---");
                System.out.println("1. Cash");
                System.out.println("2. Credit");
                System.out.print("Pilih : ");
                int paymentType = s.nextInt();
                s.nextLine(); 

                if (paymentType == 1) {
                    System.out.print("Bayar (Y/N): ");
                    String payNow = s.nextLine();
                    Cash cashPayment = new Cash(selectedItem);
                    if (payNow.equalsIgnoreCase("Y")) {
                        int amount = cashPayment.pay();
                        System.out.println("Harga Pembayaran: " + amount);
                        System.out.print("Bayar: ");
                        int paid = s.nextInt();
                        s.nextLine(); 
                        if (paid >= amount) {
                            System.out.println("Transaksi telah dibayar lunas");
                        } else {
                            System.out.println("Pembayaran kurang");
                        }
                    } else {
                        System.out.println("Transaksi telah disimpan");
                    }
                    ListOfPayments.add(cashPayment);

                } else if (paymentType == 2) {
                    int installmentDuration = 0;
                    while (true) {
                        System.out.print("Lama Cicilan (3/6/9/12): ");
                        installmentDuration = s.nextInt();
                        s.nextLine(); 
                        if (installmentDuration == 3 || installmentDuration == 6 || installmentDuration == 9 || installmentDuration == 12) {
                            break;
                        } else {
                            System.out.println("Pilihan cicilan tidak valid.");
                        }
                    }

                    Credit creditPayment = new Credit(selectedItem, installmentDuration);
                    int amount = creditPayment.pay(); 
                    System.out.println("Harga Pembayaran: " + amount);
                    System.out.print("Bayar: ");
                    int paid = s.nextInt();
                    s.nextLine(); 

                    if (paid >= amount) {
                        System.out.println("Transaksi telah dibayar");
                    } else {
                        System.out.println("Pembayaran kurang");
                    }
                    ListOfPayments.add(creditPayment);
                }

            } else if (opt == 2) {
                if (ListOfPayments.isEmpty()) {
                    System.out.println("Belum ada pesanan.");
                    continue;
                }

                for (int i = 0; i < ListOfPayments.size(); i++) {
                    Payment p = ListOfPayments.get(i);
                    System.out.println("No : " + (i + 1));
                    System.out.println("Nama : " + p.getItemName());
                    System.out.println("Tipe : " + p.getItem().getType());
                    System.out.println("Status : " + p.getStatus());
                    System.out.println("Sisa Pembayaran : " + p.getRemainingAmount());
                    System.out.println("");
                }

                System.out.print("Pilih No Transaksi: ");
                int transChoice = s.nextInt() - 1;
                s.nextLine(); 

                if (transChoice < 0 || transChoice >= ListOfPayments.size()) {
                    System.out.println("Pilihan tidak valid.");
                    continue;
                }

                Payment selectedPayment = ListOfPayments.get(transChoice);

                System.out.println("Nama : " + selectedPayment.getItemName());
                System.out.println("Tipe : " + selectedPayment.getItem().getType());
                System.out.println("Status : " + selectedPayment.getStatus());
                System.out.println("Sisa Pembayaran : " + selectedPayment.getRemainingAmount());

                if (selectedPayment.isPaidOff()) {
                    System.out.println("Harga Pembayaran: 0");
                    System.out.println("Transaksi telah lunas");
                } else {
                    int amountToPay;
                    if (selectedPayment instanceof Credit) {
                        int duration = ((Credit) selectedPayment).getMaxInstallmentAmount();
                        amountToPay = selectedPayment.getItem().getPrice() / duration;
                    } else {
                        amountToPay = selectedPayment.getRemainingAmount();
                    }

                    System.out.println("Harga Pembayaran: " + amountToPay);
                    System.out.print("Bayar: ");
                    int paid = s.nextInt();
                    s.nextLine(); 

                    if (paid >= amountToPay) {
                        selectedPayment.pay();
                        if (selectedPayment.isPaidOff()) {
                            System.out.println("Transaksi telah dibayar lunas");
                        } else {
                            System.out.println("Transaksi telah dibayar");
                        }
                    } else {
                        System.out.println("Jumlah uang tidak mencukupi");
                    }
                }
            } else if (opt == 0) {
                System.out.println("Terima Kasih");
            } else {
                System.out.println("Salah Input");
            }
            System.out.println(""); //
        } while (opt != 0);
    }
}