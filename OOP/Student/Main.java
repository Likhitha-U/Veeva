import java.util.*;
public class Main {
    public static void main(String args[])
    {
        HashMap<String,HashMap<Integer,Student>> hm=new HashMap<>(); 
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter no of studnets: ");
        int n=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            String course=sc.next();
            System.out.println("Enter id,name,branch: ");
            int id=sc.nextInt();
            String name=sc.next();
            String branch=sc.next();
            if(!hm.containsKey(course))
            {
                hm.put(course,new HashMap<>());
            }
            if(!hm.get(course).containsKey(id))
            {
                hm.get(course).put(id,new Student(id,name,branch));
            }
            else
            {
                System.out.println("Already Student with the id exsists");
            } 
        }
        int max=0;
        ArrayList<String> m=new ArrayList<>();
        for(String course:hm.keySet())
        {
            System.out.println("Course: " + course);
            int c=0;
            for(Integer id:hm.get(course).keySet())
            {
               System.out.println(hm.get(course).get(id)); 
               c++;  
            }
            System.out.println("No of studnets in "+course+":"+c );
            if(c>max)
            {
                max=c;
                m.clear();
                m.add(course);
            }
            else if(c==max)
            {
                m.add(course);
            }
        }
        System.out.println("Courses with highest no of studnets:"+Arrays.toString(m.toArray()));

    }
}
