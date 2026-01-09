package app.ui;

import app.model.Book;
import app.model.Loan;
import app.model.Member;
import app.service.LibraryService;

import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class ConsoleMenu {
    private final LibraryService libraryService = new LibraryService();
    private final Scanner sc = new Scanner(System.in);

    public void start() {
        int running = 1;

        while (running == 1) {
            printMenu();
            System.out.print("Que souhaitez-vous faire ? : ");
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {System.out.println("Entrez un nombre valide."); continue;}

            switch (choice) {
                case 1:
                    handleListBooks();
                    break;
                case 2:
                    handleAddBook();
                    break;
                case 3:
                    handleSearchBooks();
                    break;
                case 4:
                    handleListMember();
                    break;
                case 5:
                    handleAddMember();
                    break;
                case 6:
                    handleDeleteMember();
                    break;
                case 7:
                    handleLoanBook();
                    break;
                case 8:
                    handleReturnLoan();
                    break;
                case 9:
                    handleOverdues();
                    break;
                case 10:
                    System.out.println("En maintenance.");
                    break;
                case 0:
                    System.out.println("Au revoir.");
                    running = 0;
                    break;
                default:
                    break;
            }
        }
    }

    private void handleOverdues() {
        System.out.println("Liste des livres en retard.");
        List<Loan> loans = libraryService.getOverdueLoans();

        if (loans.isEmpty()) {System.out.println("Aucun livre en retard");}
        else {
            for (Loan l: loans) {
                System.out.printf("%d | %s | %s | %s | %s%n", l.getId(), l.getBook().getTitle(), l.getMember().getName(), l.getLoanDate(), l.getDueDate());
            }
        }
    }

    private void handleReturnLoan() {
        System.out.println("==== Retourner un livre ====");
        List<Loan> loans = libraryService.listLoans();

        for (Loan l: loans) {
            System.out.printf("%d | %s | %s | %s | %s%n", l.getId(), l.getBook().getTitle(), l.getMember().getName(), l.getLoanDate(), l.getDueDate());
        }
        while (true) {
            System.out.print("ID de l'emprunt (-1 pour quitter): ");
            int id;
            try {
                id = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Merci d'entrer un nombre entier");
                continue;
            }
            if (id == -1) break;
            try {
                libraryService.returnLoan(id);
            } catch(IllegalStateException | IllegalArgumentException e) {System.out.println(e.getMessage()); continue;}

            System.out.println("Livre rendu. Merci !");
            break;
        }
    }

    private void handleLoanBook() {
        while (true) {
            handleListMember();
            System.out.print("ID de l'utilisateur (-1 pour quitter): ");
            int id_m;
            try {
                id_m = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Merci d'entrer un nombre entier");
                continue;
            }
            if (id_m == -1) break;

            handleListBooks();
            System.out.print("ID du livre : ");
            int id_b;
            try {
                id_b = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Merci d'entrer un nombre entier");
                continue;
            }
            try {
                libraryService.loanBook(id_b, id_m);
            } catch (IllegalArgumentException e) {System.out.println(e.getMessage()); continue;}
            catch (IllegalStateException e) {System.out.println("Le stock est épuisé"); continue;}
            break;

        }
    }

    private void handleDeleteMember() {
        System.out.println("==== Supprimer un membre ====");
        handleListMember();
        while (true) {
            System.out.print("ID (-1 pour quitter): ");
            int id;
            try {
                id = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {System.out.println("Merci d'entrer un nombre entier"); continue;}
            if (id == -1) break;
            try {
                libraryService.deleteMember(id);
            } catch (IllegalArgumentException e) {System.out.println("Ce membre n'existe pas, merci de réessayer."); continue;}
            catch (IllegalStateException e) {System.out.println("Ce membre a des livres empruntés. Il faut les rendre avant de supprimer le compte."); continue;}
            break;
        }
    }

    private void handleListMember() {
        System.out.println("=== Liste des membres ====");

        List<Member> members = libraryService.listMembers();
        if (members.isEmpty()) System.out.println("Aucun membre existant.");

        for (Member m: members) {
            System.out.printf("%d %s%n", m.getId(), m.getName());
        }
    }

    private void handleSearchBooks() {
        System.out.println("==== Recherche de livres ====");
        while (true) {
            System.out.print("Titre, auteur ou genre : ");
            String keyword = sc.nextLine();
            if (keyword.isBlank()) {System.out.println("Le champ ne doit pas être vide"); continue;}

            List<Book> books = libraryService.searchBooks(keyword);
            if (books.isEmpty()) {System.out.println("Aucun livre trouvé."); break;}

            for (Book b: books) {
                System.out.printf("%d | %s | %s | %s | Stock %d%n", b.getId(), b.getTitle(), b.getAuthor(), b.getGenre(), b.getStock());
                System.out.println("---------------------------");
            }
            break;
        }
    }

    private void handleAddBook() {
        System.out.println("==== Ajouter un livre ====");
        while (true) {
            System.out.print("Titre (0 pour quitter) :  ");
            String title = sc.nextLine();
            if (Objects.equals(title, "0")) break;
            if (title.isBlank()) {System.out.println("Entrez un titre"); continue;}
            System.out.print("Auteur : ");
            String author = sc.nextLine();
            if (author.isBlank()) {System.out.println("Entrez un auteur"); continue;}
            System.out.print("Genre : ");
            String genre = sc.nextLine();
            if (genre.isBlank()) {System.out.println("Entrez un genre"); continue;}
            int stock;
            try {
                System.out.print("Stock : ");
                stock = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {System.out.println("Merci d'entrer un nombre entier"); continue;}
            if (stock < 0) {System.out.println("Pas de valeur négative."); continue;}

            title = title.trim();
            author = author.trim();
            genre = genre.trim();

            Book b = libraryService.addBook(title, author, genre, stock);
            System.out.printf("Livre ajouté (id %d)%n", b.getId());
            break;
        }
    }

    private void handleAddMember() {
        System.out.println("AJOUT D'UN UTILISATEUR");
        while (true) {
            System.out.print("Nom (0 pour quitter) : ");
            String name = sc.nextLine();

            if (Objects.equals(name, "0")) break;
            if (name == null || name.isBlank()) {
                System.out.println("Entrez un nom valide.");
                continue;
            }
            libraryService.addMember(name);
            System.out.println("Utilisateur créé.");
            break;
        }
    }

    private void handleListBooks()  {
        List<Book> books = libraryService.listBooks();

        if (books.isEmpty()) {System.out.println("Aucun livre dans la librairie.");}
        else {
            for (Book b: books) {
                System.out.printf("%d | %s | %s | %s | Stock %d%n", b.getId(), b.getTitle(), b.getAuthor(), b.getGenre(), b.getStock());
            }
        }
    }

    private void printMenu() {
        System.out.println("\n===== MENU BIBLIOTHÈQUE =====");
        System.out.println("1. Lister les livres");
        System.out.println("2. Ajouter un livre");
        System.out.println("3. Rechercher un livre");
        System.out.println("4. Lister les membres");
        System.out.println("5. Ajouter un membre");
        System.out.println("6. Supprimer un membre");
        System.out.println("7. Emprunter un livre");
        System.out.println("8. Rendre un livre");
        System.out.println("9. Voir les emprunts en retard");
        System.out.println("10. Top livres empruntés");
        System.out.println("0. Quitter");
        System.out.print("Votre choix : ");
    }

}
