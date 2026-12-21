package placementportal.model;

public class Company {
    private int companyId;
    private String companyName;
    private double minimumCgpa;
    private double minimumAptitudePercentage;
    private String requiredDepartment;

    public Company(int companyId, String companyName, double minimumCgpa, double minimumAptitudePercentage, String requiredDepartment) {
        this.companyId = companyId;
        this.companyName = companyName;
        this.minimumCgpa = minimumCgpa;
        this.minimumAptitudePercentage = minimumAptitudePercentage;
        this.requiredDepartment = requiredDepartment;
    }

    public int getCompanyId() { return companyId; }
    public void setCompanyId(int companyId) { this.companyId = companyId; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public double getMinimumCgpa() { return minimumCgpa; }
    public void setMinimumCgpa(double minimumCgpa) { this.minimumCgpa = minimumCgpa; }
    public double getMinimumAptitudePercentage() { return minimumAptitudePercentage; }
    public void setMinimumAptitudePercentage(double minimumAptitudePercentage) { this.minimumAptitudePercentage = minimumAptitudePercentage; }
    public String getRequiredDepartment() { return requiredDepartment; }
    public void setRequiredDepartment(String requiredDepartment) { this.requiredDepartment = requiredDepartment; }
}
