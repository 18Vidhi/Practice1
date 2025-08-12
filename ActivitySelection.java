//Very Very Important Code

import java.util.*;

class Activity{
    int start;
    int finish;

    Activity(int start, int finish){
        this.start = start;
        this.finish = finish;
    }
}

public class ActivitySelection {
    public static void main(String[] args) {
        Integer[] start = {3, 3, 1, 5};
        Integer[] finish = {7, 4, 2, 9};
        int n = start.length;
        Activity[] activities = new Activity[n];
        for (int i = 0; i < n; i++)
        {
            activities[i] = new Activity(start[i], finish[i]);
        }
        //                s f    s f    s f    s f
        // activities = {(3,7), (3,4), (1,2), (5,9)};
        //                 0      1      2      3

        Arrays.sort(activities, (a, b) -> a.finish - b.finish);
        //                s f    s f    s f    s f
        // activities = {(1,2), (3,4), (3,7), (5,9)};
        //                 0      1      2      3

        List<Activity> selected = new ArrayList<>();
        selected.add(activities[0]);
        int lastFinish = activities[0].finish;

        for (int i = 1; i < n; i++)
        {
            if (activities[i].start >= lastFinish)
            {
                selected.add(activities[i]);
                lastFinish = activities[i].finish;
            }
        }

        int totalActivities = selected.size();
        System.out.println("Total Activities: " + totalActivities);

        for (Activity activity : selected)
        {
            System.out.println("Start: " + activity.start + ", Finish: " + activity.finish);
        } 
        
    }
    
    
}
