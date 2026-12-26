package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

public abstract class myAbstractCrewMember implements CrewMember {

    private String name;
    private int age;
    private int yearsInService;

    protected myAbstractCrewMember(int age, int yearsInService, String name) {
        this.name = name;
        this.age = age;
        this.yearsInService = yearsInService;

    }

    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public int getAge() {
        return age;
    }

    @Override
    public int getYearsInService() {
        return yearsInService;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrewMember)) { // manage null and non-CrewMember instances
            return false;
        }
        CrewMember other = (CrewMember) obj;
        return Objects.equals(name, other.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
            
        

}
