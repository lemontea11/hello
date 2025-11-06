// import java.util.*;

// class Process {
// 	final int id;
// 	boolean alive = true;
// 	boolean coordinator = false;
// 	Process(int id) {
// 		this.id = id;
// 	}
// }

// public class Election {
// 	static void bully(List<Process> ps) {
// 		// Highest-ID alive becomes coordinator
// 		System.out.println("\nBully Election");
// 		// Assume initiator notices leader failure and starts election
// 		int initiatorId = ps.get(0).id; // arbitrary
// 		System.out.println("Initiator: P" + initiatorId);
// 		int winner = -1;
// 		for (Process p : ps)
// 			if (p.alive)
// 				winner = Math.max(winner, p.id);
// 		for (Process p : ps)
// 			p.coordinator = (p.id == winner);
// 		System.out.println("Coordinator: P" + winner);
// 	}

// 	static void ring(List<Process> ps) {
// 		System.out.println("\nRing Election");
// 		// Arrange by ID as ring order for simplicity
// 		List<Process> alive = new ArrayList<>();
// 		for (Process p : ps)
// 			if (p.alive)
// 				alive.add(p);
// 		alive.sort(Comparator.comparingInt(p -> p.id));
// 		// Token circulates; collect highest ID
// 		int maxId = -1;
// 		for (Process p : alive) {
// 			maxId = Math.max(maxId, p.id);
// 			System.out.println("Token at P" + p.id + ", maxSeen=" + maxId);
// 		}
// 		for (Process p : ps)
// 			p.coordinator = (p.id == maxId);
// 		System.out.println("Coordinator: P" + maxId);
// 	}

// 	public static void main(String[] args) {
// 		// Create processes with IDs 1..5
// 		List<Process> ps = new ArrayList<>();
// 		for (int i = 1; i <= 5; i++)
// 			ps.add(new Process(i));
// 		// Simulate a failure
// 		ps.get(4 - 1).alive = false; // P4 down
// 		System.out.println("Alive processes:");
// 		for (Process p : ps)
// 			System.out.println("P" + p.id + " -> " + (p.alive ? "alive" : "down"));

// 		bully(ps);
// 		ring(ps);
// 	}
// }
