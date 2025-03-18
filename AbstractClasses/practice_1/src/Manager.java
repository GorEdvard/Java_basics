class Manager implements Employee {
  private double fixedSalary;
  private double companyEarnings;

  public Manager(double fixedSalary) {
    this.fixedSalary = fixedSalary;
    this.companyEarnings = 115000 + Math.random() * 25000;
  }

  public double getCompanyEarnings() {
    return companyEarnings;
  }

  @Override
  public double getMonthSalary() {
    return fixedSalary + companyEarnings * 0.05;
  }
}