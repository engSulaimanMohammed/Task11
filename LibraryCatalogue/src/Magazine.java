public class Magazine implements LibraryItem {
    private String name;
    private int issueNumber;
    private String month;

    public String getName() {
        return name;
    }


    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            IO.println("Name cannot be empty.");
        } else {
            this.name = name;
        }
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        if (issueNumber < 1 || issueNumber > 500) {
            IO.println("Invalid issue.");
        } else {
            this.issueNumber = issueNumber;
        }
    }


    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    @Override
    public void printAllInfo() {
            IO.println("Magazine: " + name + " Issue " +
                    issueNumber + " (" + month + ") [" + getShelfCode() + "]");
        }


    @Override
    public String getLabel() {
        return name;
    }

    @Override
    public String getShelfCode() {
        return "M-01";
    }
}
