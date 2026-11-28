public class LibraryException extends Exception{
    public LibraryException(String message)
    {
        super(message);
    }
}

class ItemNotFoundException extends LibraryException{
    ItemNotFoundException(String itemId)
    {
        super("item " + itemId + " not found");
    }
}
class MemberNotFoundException extends LibraryException{
    MemberNotFoundException(String memberId)
    {
        super("member " + memberId + " not found");
    }
}
class ItemNotAvailableException extends LibraryException{
    ItemNotAvailableException(String message)
    {
        super(message);
    }
}
class ItemNotOnLoanException extends LibraryException {
    ItemNotOnLoanException(String itemId) {
        super(itemId + " is not on loan");
    }
}

class BorrowLimitExceededException extends LibraryException {
    BorrowLimitExceededException(String memberId, int max) {
        super(memberId + " has reached the limit of " + max);
    }
}

class ReservationNotAllowedException extends LibraryException 
{
    ReservationNotAllowedException(String message) 
    {
        super(message);
    }
}