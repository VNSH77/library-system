import java.util.*;
public class Library {
    private int currentDay;
    private Map<String, LibraryItem> items = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();
    private Map<String, Loan> loans = new HashMap<>();
    private Map<String, List<Member>> reservations = new HashMap<>();
    void addItem(LibraryItem item)
    {
        items.put(item.getId(), item);
    }
    void addMember(Member member)
    {
        members.put(member.getId(), member);
    }
    int borrow(String memberId, String itemId) throws LibraryException
    {
        LibraryItem item = items.get(itemId);
        if(item == null)
        {
            throw new ItemNotFoundException(itemId);
        }
        Member member = members.get(memberId);
        if(member == null)
        {
            throw new MemberNotFoundException(memberId);
        }
        if(loans.get(itemId) != null)
        {
            throw new ItemNotAvailableException(itemId + " is on loan");
        }
        if(!(item instanceof Borrowable))
        {
            throw new ItemNotAvailableException(itemId + " cannot be borrowed");
        }
        if(member.getMaxItems() == member.getborrowed())
        {
            throw new BorrowLimitExceededException(memberId, member.getMaxItems());
        }
        Loan loan = new Loan(item, member, currentDay, ((Borrowable)item).getFinePerDay());
        member.addborrow(itemId, loan);
        loans.put(itemId, loan);
        List<Member> queue = reservations.get(itemId);
        if (queue != null) 
        {
            queue.remove(member);
        }
        return loan.getDueDate();
    }

    String returnItem(String itemId) throws LibraryException
    {
        if (!items.containsKey(itemId))
        {
            throw new ItemNotFoundException(itemId);
        }
        Loan loan = loans.get(itemId);
        if(loan == null)
        {
            throw new ItemNotOnLoanException(itemId);
        }
        loans.remove(itemId);
        Member member = loan.getMember();
        member.getReturn(itemId);
        int fine = loan.getFine(currentDay);
        LibraryItem item = items.get(itemId);
        List<Member> queue = reservations.get(itemId);
        if (queue != null) {
            Iterator<Member> it = queue.iterator();
            while (it.hasNext()) {
                Member next = it.next();
                if (next.getborrowed() < next.getMaxItems()) {
                    it.remove();
                    Loan newLoan = new Loan(item, next, currentDay, ((Borrowable) item).getFinePerDay());
                    next.addborrow(itemId, newLoan);
                    loans.put(itemId, newLoan);
                    return "OK fine " + fine + ", issued to " + next.getId() + " due on day " + newLoan.getDueDay();
                }
            }
        }

        return "OK fine " + fine;
    }

    int advance(int days)
    {
        currentDay += days;
        return currentDay;
    }

    List<String> loansOf(String memberId) throws LibraryException {
        Member member = members.get(memberId);
        if (member == null) 
        {
            throw new MemberNotFoundException(memberId);
        }

        List<Loan> memberLoans = new ArrayList<>(member.getBorrowedLoans());
        if (memberLoans.isEmpty()) 
        {
            return List.of("NONE");
        }

        memberLoans.sort(Comparator.comparingInt(Loan::getDueDay).thenComparing(loan -> loan.getItem().getId()));

        List<String> lines = new ArrayList<>();
        for (Loan loan : memberLoans) 
        {
            LibraryItem item = loan.getItem();
            lines.add(item.getId() + "|" + item.getTitle() + "|" + loan.getDueDay());
        }
        return lines;
    }

    List<String> overdue() 
    {
        List<Loan> overdueLoans = new ArrayList<>();
        for (Loan loan : loans.values()) 
        {
            if (loan.isOverDue(currentDay)) 
            {
                overdueLoans.add(loan);
            }
        }

        if (overdueLoans.isEmpty())
        {
            return List.of("NONE");
        }

        overdueLoans.sort(Comparator.comparingInt((Loan l) -> l.getDaysLate(currentDay)).reversed().thenComparing(l -> l.getItem().getId()));

        List<String> lines = new ArrayList<>();
        for (Loan loan : overdueLoans) 
        {
            lines.add(
                loan.getItem().getId() + "|" +
                loan.getMember().getId() + "|" +
                loan.getDaysLate(currentDay) + "|" +
                loan.getFine(currentDay)
            );
        }
        return lines;
    }

    List<String> search(String text) 
    {
        String query = text.toLowerCase();
        List<LibraryItem> matches = new ArrayList<>();
        for (LibraryItem item : items.values()) {
            if (item.getTitle().toLowerCase().contains(query)) {
                matches.add(item);
            }
        }

        if (matches.isEmpty()) {
            return List.of("NONE");
        }

        matches.sort(Comparator.comparing(LibraryItem::getTitle));

        List<String> lines = new ArrayList<>();
        for (LibraryItem item : matches) 
        {
            lines.add(item.getId() + "|" + item.getType() + "|" + item.getTitle());
        }
        return lines;
    }

    List<String> inventory() {
        if (items.isEmpty()) {
            return List.of("NONE");
        }

        List<LibraryItem> sorted = new ArrayList<>(items.values());
        sorted.sort(Comparator.comparing(LibraryItem::getId));

        List<String> lines = new ArrayList<>();
        for (LibraryItem item : sorted) {
            String status;
            if (!(item instanceof Borrowable)) {
                status = "NOT_BORROWABLE";
            } else {
                Loan activeLoan = loans.get(item.getId());
                if (activeLoan != null) {
                    status = "ON_LOAN|" + activeLoan.getMember().getId();
                } else {
                    status = "AVAILABLE";
                }
            }
            lines.add(item.getId() + "|" + item.getType() + "|" + status);
        }
        return lines;
    }

    void reserve(String memberId, String itemId) throws LibraryException 
    {
        LibraryItem item = items.get(itemId);
        if (item == null) {
            throw new ItemNotFoundException(itemId);
        }
        Member member = members.get(memberId);
        if (member == null) {
            throw new MemberNotFoundException(memberId);
        }
        if (!(item instanceof Borrowable)) {
            throw new ItemNotAvailableException(itemId + " cannot be borrowed");
        }
        Loan activeLoan = loans.get(itemId);
        if (activeLoan == null) {
            throw new ReservationNotAllowedException(itemId + " is available");
        }
        if (activeLoan.getMember().getId().equals(memberId)) {
            throw new ReservationNotAllowedException(memberId + " already has " + itemId);
        }
        List<Member> queue = reservations.computeIfAbsent(itemId, k -> new LinkedList<>());
        if (queue.contains(member)) {
            throw new ReservationNotAllowedException(memberId + " already reserved " + itemId);
        }
        queue.add(member);
    }
}
