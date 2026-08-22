import java.util.*;

class Main
{
    public static void Check(String category,HashMap<String,ArrayList<Product>> hm)
    {
        if(hm.containsKey(category))
        {
            System.out.println(category+":");
            for(Product p:hm.get(category))
            {
                System.out.println(p);
            }
        }
    }
    public static void print(HashMap<String,ArrayList<Product>> hm)
    {
        for(String category:hm.keySet())
        {
            List<Product> al=hm.get(category);
            Collections.sort(al,(a,b)->b.price-a.price);
            System.out.print(al);
        }
    }
    public static void PrintCategory(HashMap<String,ArrayList<Product>> hm)
    {
        int max=0;
        String c="";
        for(String category:hm.keySet())
        {
            for(Product p:hm.get(category))
            {
                if(p.price>max)
                {
                    max=p.price;
                    c=category;
                }
            }
        }
        System.out.print(c);
    }
    public static void main(String arags[])
    {
        Scanner sc=new Scanner(System.in);
        HashMap<String,ArrayList<Product>> hm=new HashMap<>();
        int n=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            String category=sc.next();
            int id=sc.nextInt();
            String name=sc.next();
            int price=sc.nextInt();
            if(!hm.containsKey(category))
            {
                hm.put(category,new ArrayList<>());
            }
            hm.get(category).add(new Product(id,name,price));
            

        }
        String category1=sc.next();
            Check(category1, hm);

        PrintCategory(hm);
        print(hm);
    }
}