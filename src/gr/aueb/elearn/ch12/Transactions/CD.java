package gr.aueb.elearn.ch12.Transactions;

public class CD implements ShoppingItem {

    private String cdID;
    private String cdTitle;
    private String cdProducer;

    public CD(){}

    public CD(String cdID, String cdTitle, String cdProducer) {
        this.cdID = cdID;
        this.cdTitle = cdTitle;
        this.cdProducer = cdProducer;
    }

    public String getCdID() {
        return cdID;
    }

    public void setCdID(String cdID) {
        this.cdID = cdID;
    }

    public String getCdTitle() {
        return cdTitle;
    }

    public void setCdTitle(String cdTitle) {
        this.cdTitle = cdTitle;
    }

    public String getCdProducer() {
        return cdProducer;
    }

    public void setCdProducer(String cdProducer) {
        this.cdProducer = cdProducer;
    }

    @Override
    public String toString() {
        return "CD{" +
                "cdID='" + cdID + '\'' +
                ", cdTitle='" + cdTitle + '\'' +
                ", cdProducer='" + cdProducer + '\'' +
                '}';
    }
}
