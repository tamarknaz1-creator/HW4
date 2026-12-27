package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A Cylon raider: a fast battleship whose crew members are all Cylons.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class CylonRaider extends myAbstractBattleship {

	public static final int BASE_COST = 3500;
	public static final int CREW_MEMBER_COST = 500;
	public static final int ENGINE_COST_FACTOR = 1200;

	public CylonRaider(String name, int commissionYear, float maximalSpeed, Set<Cylon> crewMembers,
			List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}


	@Override
	public int getAnnualMaintenanceCost() {
		return BASE_COST + getWeaponsCost() + getCrewMembers().size() * CREW_MEMBER_COST + (int) (getMaximalSpeed() * ENGINE_COST_FACTOR);
	}


}
