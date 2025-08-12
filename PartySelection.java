import java.util.*;
class Activity
{
    int start, finish;

    Activity(int start, int finish)
    {
        this.start = start;
        this.finish = finish;
    }
}
public class PartySelection {
    // very Important  question infosys and tcs acivity selection(task selection,party planner)
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        int[] input = new int[2 * n];

        for (int i = 0; i < 2 *n; i++)
        {
            input[i] = scn.nextInt();
        }
        
        
        Activity[] activities = new Activity[n];
        for (int i = 0; i < n; i++) {
            int start = input[2 * i];
            int finish = input[2 * i + 1];
            activities[i] = new Activity(start, finish);
        }

        Arrays.sort(activities, (a, b) -> a.finish - b.finish);
        int count = 1;
        int lastFinish = activities[0].finish;

        for (int i = 1; i < n; i++) {
            if (activities[i].start >= lastFinish) {
                count++;
                lastFinish = activities[i].finish;
            }
        }
        System.out.println(count);
        scn.close();
    }
}