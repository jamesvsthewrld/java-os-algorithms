package operatingSystem;
import java.util.*;

class Job {
	char id;
	int aTime, bTime, rbTime, cTime, taTime, wTime, priority; 
	
	public Job(char id, int aTime, int bTime, int priority) {
		this.id = id;
		this.aTime = aTime;
		this.bTime = bTime;
		this.rbTime = bTime;
		this.cTime = 0;
		this.taTime = 0;
		this.wTime = 0;
		this.priority = priority;
	}	
}

class preEmptive	{
	Job[] jobArr;
	private int n;
	
	public preEmptive(int n) {
		jobArr = new Job[n];
		this.n = n;
	}
	
	void userInput(Scanner sc) {
		for (char i = 'A'; i < 'A' + n; i++) {
			System.out.print("Input details for Job " + i + ": ");
			System.out.print("Arrival Time	: ");
			int aTime = sc.nextInt();
			System.out.print("Burst Time	: ");
			int bTime = sc.nextInt();
			System.out.print("Priority		: ");
			int priority = sc.nextInt();
			jobArr[i-'A'] = new Job(i, aTime, bTime, priority);
			
			System.out.println();
		}
	}
	
	void Algorithm() {
		Arrays.sort(jobArr, Comparator.comparingInt(p -> p.aTime));
		
		int currentTime = 0;

		for (int i = 0; i < n; i++) {
			int ppIndex = -1;
			int prio = Integer.MAX_VALUE;
			for (int j = 0; j < 6; j++) {
				if(jobArr[j].aTime <= currentTime && jobArr[j].cTime == 0 && jobArr[j].priority <= prio) {
					if(jobArr[j].priority == prio && jobArr[j].bTime < jobArr[ppIndex].bTime ){
						prio = jobArr[j].priority;
						ppIndex = j;
					}else if(jobArr[j].priority < prio){
						prio = jobArr[j].priority;
						ppIndex = j;
					}
				}
			}
		
			if(ppIndex == -1){
				currentTime++;
				i--;
				continue;
			}	
			
			for (int k = 1; k < 6; currentTime++) {
				if (i >= 5) {
					jobArr[ppIndex].cTime = currentTime + jobArr[ppIndex].rbTime;
					jobArr[ppIndex].taTime = jobArr[ppIndex].cTime - jobArr[ppIndex].aTime;
					jobArr[ppIndex].wTime = jobArr[ppIndex].taTime - jobArr[ppIndex].bTime;
					currentTime = jobArr[ppIndex].cTime;
					break;
				}else if(currentTime < jobArr[i + k].aTime && i <= 4) {
					jobArr[ppIndex].rbTime--;
					if(jobArr[ppIndex].rbTime == -1) {
						jobArr[ppIndex].cTime = currentTime;
						jobArr[ppIndex].taTime = jobArr[ppIndex].cTime - jobArr[ppIndex].aTime;
						jobArr[ppIndex].wTime = jobArr[ppIndex].taTime - jobArr[ppIndex].bTime;
						currentTime = jobArr[ppIndex].cTime;
						i--;
						break;
					}
				}else if(currentTime == jobArr[i + k].aTime && i <= 4) {
					if(jobArr[i + k].aTime == jobArr[ppIndex].aTime) {
						currentTime--;
						i++;
					}else {
						break;
					}
				}else if(currentTime > jobArr[i + k].aTime && i <= 4) {
					k++;
				}
			}
			
			if (i == 5) {
				for (int l = 0; l < 6; l++) {
					if(jobArr[l].aTime <= currentTime && jobArr[l].cTime == 0) {
					n++;
					}
				}
			}
		}
	}
	void printResult() {
		Arrays.sort(jobArr, Comparator.comparingInt(p -> p.id));
		
		System.out.println("\n| Job \t\t| Arrival \t| Burst \t| Priotity \t|  Turnaround \t| Waiting \t|");
		for (Job jobs : jobArr) {
			System.out.println("| " + jobs.id + "\t\t| " + jobs.aTime + "\t\t| " + jobs.bTime + "\t\t| " + jobs.priority + "\t\t| "  + jobs.taTime + "\t\t| " + jobs.wTime + "\t\t|");
		}
	}
}

public class prePrio {	
	public static void main(String[] args) {
		
		preEmptive pp = new preEmptive(6);
		Scanner scanner = new Scanner(System.in);

	    pp.userInput(scanner);
	    scanner.close();
	    pp.Algorithm();
	    pp.printResult(); 
	}
}