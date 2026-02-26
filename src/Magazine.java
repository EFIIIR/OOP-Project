import java.util.Objects;

class Magazine extends Publication{
    private int issueNumber;

    public Magazine(String title, String author, int year, int issueNumber) {
        super(title, author, year);
        this.issueNumber = issueNumber;
    }
@Override
    public String type(){
        return "Журнал";
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    @Override
    public void printDetails() {
        System.out.println(type());
        System.out.println(toString());
    }
    @Override
    public String toString(){
       return super.toString() + " Номер выпуска: " + getIssueNumber();
    }
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj == null || obj.getClass() != getClass()) return false;

        Magazine magazine = (Magazine) obj;

        return getYear() == magazine.getYear() &&
                Objects.equals(getAuthor(),magazine.getAuthor()) &&
                Objects.equals(getTitle(),magazine.getTitle()) &&
                getIssueNumber() == magazine.getIssueNumber();

    }
    @Override
    public int hashCode(){
        return Objects.hash(getAuthor(),getIssueNumber(),getTitle(),getYear());
    }

}