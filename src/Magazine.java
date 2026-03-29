public class Magazine extends Library{
    int issueNumber;
    public Magazine(int issueNumber){
        this.issueNumber=issueNumber;

    }
    @Override
    void getInfo() {
        System.out.println("IssueNumber :" + issueNumber);
    }
}
