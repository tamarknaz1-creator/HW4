package il.ac.tau.cs.software1.starfleet.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.Collections;
import java.util.HashMap;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		List <Spaceship> sortedFleet = new ArrayList<>(fleet);

		Collections.sort(sortedFleet, (ship1, ship2) -> {
			int firePowerComparison = Integer.compare(ship2.getFirePower(), ship1.getFirePower());
			if (firePowerComparison != 0) {
				return firePowerComparison;
			}

			int commissionYearComparison = Integer.compare(ship2.getCommissionYear(), ship1.getCommissionYear());
			if (commissionYearComparison != 0) {
				return commissionYearComparison;
			}

			return ship1.getName().compareTo(ship2.getName());
		});

		List<String> shipDescriptions = new ArrayList<>();
		for (Spaceship ship : sortedFleet) {
			shipDescriptions.add(ship.toString());
		}
		return shipDescriptions;

	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> instanceCountMap = new HashMap<>();
		for (Spaceship ship : fleet) {
			String className = ship.getClass().getSimpleName();
			instanceCountMap.put(className, instanceCountMap.getOrDefault(className, 0) + 1);
		}
		return instanceCountMap; 
		

	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		return fleet.stream()
				.mapToInt(Spaceship::getAnnualMaintenanceCost)
				.sum();


	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		return fleet.stream()
				.filter(myAbstractBattleship.class::isInstance)
				.map(myAbstractBattleship.class::cast)
				.flatMap(battleship -> battleship.getWeapon().stream())
				.map(Weapon::getName)
				.collect(Collectors.toSet());
				

	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return ((float) sumOfAges) / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> highestRankingOfficers  = new HashMap<>();
		for (Spaceship ship : fleet) {
			Officer highestRankingOfficer = null;
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					Officer currentOfficer = (Officer) crewMember;
					if (highestRankingOfficer == null || currentOfficer.getRank().ordinal() > highestRankingOfficer.getRank().ordinal()) {
						highestRankingOfficer = currentOfficer;
					}
				}
			}
			if (highestRankingOfficer != null) {
				highestRankingOfficers.put(highestRankingOfficer, ship);
			}
		}
		return highestRankingOfficers;

	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		
		return fleet.stream()
				.flatMap(s -> s.getCrewMembers().stream())
				.filter(Officer.class::isInstance)
				.map(Officer.class::cast)
				.collect(Collectors.groupingBy(
					Officer::getRank,
					Collectors.summingInt(officer -> 1)
				))
				.entrySet().stream()
				.sorted((entry1, entry2) -> {
					int countComparison = Integer.compare(entry1.getValue(), entry2.getValue());
					if (countComparison != 0) {
						return countComparison;
					}
					return entry1.getKey().compareTo(entry2.getKey());
				})
				.collect(Collectors.toList());
	}

}
