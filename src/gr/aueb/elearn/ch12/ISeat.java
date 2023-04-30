package gr.aueb.elearn.ch12;

public interface ISeat {
    boolean reserve() throws IsReservedException;
    boolean cancel() throws  IsNotReservedException;

}
