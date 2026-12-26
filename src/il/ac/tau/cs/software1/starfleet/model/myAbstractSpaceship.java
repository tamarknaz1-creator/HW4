package il.ac.tau.cs.software1.starfleet.model;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship {
    
    protected static final int FIRE_POWER = 10;

    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private Set<? extends CrewMember> crewMembers;

    protected myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = new HashSet<>(crewMembers);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getCommissionYear() {    
        return commissionYear;
    }   

    @Override
    public float getMaximalSpeed() {
        return maximalSpeed;
    }   

    @Override   
    public Set<? extends CrewMember> getCrewMembers() {
        return new HashSet<>(crewMembers);
    }

    @Override
    public int getFirePower() {
        return FIRE_POWER;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        myAbstractSpaceship other = (myAbstractSpaceship) obj;
        return Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + "\n\tName=" + name
                + "\n\tCommissionYear=" + commissionYear
                + "\n\tMaximalSpeed=" + maximalSpeed
                + "\n\tFirePower=" + getFirePower()
                + "\n\tCrewMembers=" + crewMembers.size()
                + "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
    }
}
