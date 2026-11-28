import java.util.*;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);
        String line;

        while (sc.hasNextLine()) {
            line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\|");
            for (int i = 0; i < parts.length; i++) {
                parts[i] = parts[i].trim();
            }

            try {
                switch (parts[0]) {
                    case "ADD_BOOK":
                        library.addItem(new Book(parts[1], parts[2], parts[3]));
                        System.out.println("OK");
                        break;

                    case "ADD_MAGAZINE":
                        library.addItem(new Magazine(parts[1], parts[2], parts[3]));
                        System.out.println("OK");
                        break;

                    case "ADD_REFERENCE":
                        library.addItem(new ReferenceBook(parts[1], parts[2], parts[3]));
                        System.out.println("OK");
                        break;

                    case "ADD_MEMBER":
                        Member member;
                        switch (parts[3]) {
                            case "STUDENT": member = new Student(parts[1], parts[2]); break;
                            case "STAFF":   member = new Staff(parts[1], parts[2]);   break;
                            case "FACULTY": member = new Faculty(parts[1], parts[2]); break;
                            default: throw new LibraryException("unknown member type " + parts[3]);
                        }
                        library.addMember(member);
                        System.out.println("OK");
                        break;

                    case "BORROW":
                        int dueDay = library.borrow(parts[1], parts[2]);
                        System.out.println("OK due on day " + dueDay);
                        break;

                    case "RETURN":
                        System.out.println(library.returnItem(parts[1]));
                        break;

                    case "RESERVE":
                        library.reserve(parts[1], parts[2]);
                        System.out.println("OK reserved");
                        break;
                        
                    case "ADVANCE":
                        int today = library.advance(Integer.parseInt(parts[1]));
                        System.out.println("OK today is day " + today);
                        break;

                    case "SEARCH":
                        for (String row : library.search(parts[1])) {
                            System.out.println(row);
                        }
                        break;

                    case "LOANS":
                        for (String row : library.loansOf(parts[1])) {
                            System.out.println(row);
                        }
                        break;

                    case "OVERDUE":
                        for (String row : library.overdue()) {
                            System.out.println(row);
                        }
                        break;

                    case "INVENTORY":
                        for (String row : library.inventory()) {
                            System.out.println(row);
                        }
                        break;
                }
            } catch (LibraryException e) {
                System.out.println("ERROR " + e.getMessage());
            }
        }
    }
}