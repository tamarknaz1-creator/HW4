package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceship {

    private List<Weapon> weapons;

    protected myAbstractBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = new ArrayList<>(weapons);
    }

    // helper method to calculate the total fire power of the weapons installed on the battleship
    private int getWeaponsFirePower() {
        int totalFirePower = 0;
        for (Weapon weapon : weapons) {
            totalFirePower += weapon.getFirePower();
        }
        return totalFirePower;
    }

    @Override
    public int getFirePower() {
        return super.getFirePower() + getWeaponsFirePower();
    }

    public List<Weapon> getWeapons() {
        return new ArrayList<>(weapons);
    }


    protected int getWeaponsCost() {
        int totalCost = 0;
        for (Weapon weapon : weapons) {
            totalCost += weapon.getAnnualMaintenanceCost();
        }
        return totalCost;
    }

    @Override
    public String toString() {
        return super.toString() + "\n\tWeaponArray=" + weapons;
    }

}
