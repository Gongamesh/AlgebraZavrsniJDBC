package hr.algebra;

import hr.algebra.model.Polaznik;
import hr.algebra.model.ProgramObrazovanja;
import hr.algebra.model.Upis;
import hr.algebra.util.HibernateUtil;
import jakarta.persistence.Query;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

        try(Session session = sessionFactory.openSession()) {
            System.out.println("Uspjesno spojeno na bazu!");
            menu(session);
        } catch (HibernateException e) {
            System.err.println("Greska pri spajanju na bazu!");
            e.printStackTrace();
        }
    }

    private static void menu(Session session) {
        Scanner input = new Scanner(System.in);

        int opcija = 0;

        try {

            do {
                System.out.println("Odaberite opciju.\n");
                System.out.println("1 - novi polaznik\n2 - novi program obrazovanja\n3 - upis polaznika\n" +
                        "4 - prebacivanje polaznika na drugi program\n5 - ispis polaznika za zadani program\n6 - kraj");

                opcija = input.nextInt();
                input.nextLine();

                switch (opcija) {
                    case 1:
                        createPolaznik(session, input);
                        break;
                    case 2:
                        createPo(session, input);
                        break;
                    case 3:
                        enrollPolaznik(session, input);
                        break;
                    case 4:
                        switchPolaznikProgram(session, input);
                        break;
                    case 5:
                        selectPolaznikOnPo(session, input);
                        break;
                    case 6:
                        input.close();
                        break;
                    default:
                        System.out.println("Pogresan unos!");
                }
            } while (opcija != 6);

        } catch(InputMismatchException e) {
            System.out.println("Unos mora biti broj.");
        }
    }

    public static void createPolaznik(Session session, Scanner input) {
        Transaction transaction = null;

        System.out.println("Upisite ime polaznika.");
        String name = input.nextLine();
        System.out.println("Upisite prezime polaznika.");
        String surname = input.nextLine();

        try {
            transaction = session.beginTransaction();

            Polaznik polaznik = new Polaznik(name, surname);
            session.persist(polaznik);

            transaction.commit();
            System.out.println("Polaznik uspljesno spremljen!");

        } catch (Exception e) {
            if(transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }

    }

    public static void createPo(Session session, Scanner input) {
        Transaction transaction = null;

        System.out.println("Upisite naziv programa.");
        String name = input.nextLine();
        System.out.println("Upisite koliko CSVET nosi program.");
        int csvet = input.nextInt();
        input.nextLine();

        try{
            transaction = session.beginTransaction();

            ProgramObrazovanja po = new ProgramObrazovanja(name, csvet);
            session.persist(po);

            transaction.commit();
            System.out.println("Program uspjesno spremljen.");

        } catch (Exception e) {
            if(transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }

    }

    public static void enrollPolaznik(Session session, Scanner input) {
        Transaction transaction = null;

        System.out.println("Upisite id polaznika.");
        int polaznikId = input.nextInt();
        input.nextLine();
        System.out.println("Upisite id programa.");
        int programId = input.nextInt();
        input.nextLine();

        try{
            transaction = session.beginTransaction();

            Polaznik polaznik = session.get(Polaznik.class, polaznikId);
            ProgramObrazovanja programObrazovanja = session.get(ProgramObrazovanja.class, programId);

            if(polaznik == null || programObrazovanja == null) {
                throw new IllegalArgumentException("Polaznik ili Program nepostoji");
            }

            Upis upis = new Upis();
            upis.setProgramObrazovanja(programObrazovanja);
            upis.setPolaznik(polaznik);
            session.persist(upis);

            polaznik.getUpisi().add(upis);
            programObrazovanja.getUpisi().add(upis);

            transaction.commit();
            System.out.println("Polaznik uspjesno upisan.");

        } catch (IllegalArgumentException e) {
            if(transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public static void switchPolaznikProgram(Session session, Scanner input) {
        Transaction transaction = null;

        System.out.println("Upisite id polaznika.");
        int polaznikId = input.nextInt();
        input.nextLine();
        System.out.println("Upisite id trenutnog programa.");
        int oldPoId = input.nextInt();
        input.nextLine();
        System.out.println("Upisite id zeljenog programa.");
        int toPoId = input.nextInt();
        input.nextLine();

        try {
            transaction = session.beginTransaction();

            Polaznik polaznik = session.get(Polaznik.class, polaznikId);
            ProgramObrazovanja newProgram = session.get(ProgramObrazovanja.class, toPoId);
            ProgramObrazovanja oldProgram = session.get(ProgramObrazovanja.class, oldPoId);

            for (Upis u : polaznik.getUpisi() ) {
                if (u.getProgramObrazovanja().getId().equals(oldPoId)) {
                    oldProgram.getUpisi().remove(u);
                    u.setProgramObrazovanja(newProgram);
                    newProgram.getUpisi().add(u);
                }
            }

            transaction.commit();
            System.out.println("Polaznik uspjesno prebacen na novi program!");
        } catch (Exception e) {
            if(transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public static void selectPolaznikOnPo(Session session, Scanner input) {
        System.out.println("Upisite id trazenog programa.");
        int poId = input.nextInt();
        input.nextLine();


        ProgramObrazovanja program = session.get(ProgramObrazovanja.class, poId);

        for(Upis upis : program.getUpisi()) {
            System.out.println(upis.getPolaznik().getName());
        }
    }
}
