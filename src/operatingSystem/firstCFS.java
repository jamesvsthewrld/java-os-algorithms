package operatingSystem;

import java.util.*;

public class firstCFS {
	
	static class job {
		char jobId;
		int arTime, brTime, prio, cmpTime, trnTime, wtTime;
		
		public job (char jobId, int arTime, int brTime, int prio) {
			this.jobId = jobId;
			this.arTime = arTime;
			this.brTime = brTime;
			this.prio = prio;
		}
	}
	
	public static void main (String [] args) {
		
		Scanner get = new Scanner (System.in);
		
		int numJob = 9;
		List<job> jobs = new ArrayList<>();
		
		for (char i = 'A'; i < 'A' + numJob; i++) {
			System.out.println("Enter details for job "+i);
			System.out.print("Arrival Time	:");
			int arTime = get.nextInt();
			System.out.print("Burst Time	:");
			int brTime = get.nextInt();
			System.out.print("Priority	:");
			int prio = get.nextInt();
			System.out.println(" ");
			
			jobs.add(new job(i, arTime, brTime, prio));
		}
		
		Collections.sort(jobs, Comparator.comparingInt((job p) -> p.arTime).thenComparingInt(p -> p.prio).thenComparingInt(p -> p.brTime));
		
		jobs.get(0).cmpTime = jobs.get(0).brTime;
		jobs.get(0).trnTime = jobs.get(0).cmpTime - jobs.get(0).arTime;
		jobs.get(0).wtTime = 0;
		
		for (int i = 1; i < numJob; i++) {
		Collections.sort(jobs, Comparator.comparingInt((job p) -> p.arTime));
		
		Collections.sort(jobs, Comparator.comparingInt((job p) -> p.prio).thenComparingInt(p -> p.brTime));
		
			jobs.get(i).cmpTime = jobs.get(i - 1).cmpTime + jobs.get(i).brTime;
			jobs.get(i).trnTime = jobs.get(i).cmpTime - jobs.get(i).arTime;
			jobs.get(i).wtTime = jobs.get(i).trnTime - jobs.get(i).brTime;
		}
		
		jobs.sort(Comparator.comparingInt(obj -> obj.jobId));
		System.out.println("");
		
		for (job job : jobs) {
			System.out.println(job.jobId + "\t" + job.arTime + "\t\t" + job.brTime + "\t\t" + job.cmpTime + "\t\t" + job.trnTime+ "\t\t" + job.wtTime);
		}
	}
}