package defi.ticketsupport.model.enumeration;


public enum TicketStatus {
    IN_PROGRESS(2),
    RESOLVED(3),
    CLOSED(4),
    OPEN(1);

    private int statusId;


    public int getId() {
        return this.statusId;
    }

    TicketStatus(int statusId) {
        this.statusId = statusId;
    }

}
