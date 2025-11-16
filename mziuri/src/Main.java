import java.util.Random;
import java.util.Scanner;
public class Main {
 public static void main(String[] args){

     Scanner sc=new Scanner(System.in);
     Random r = new Random();
int[] b=new int[12];
for(int i=0; i<12;i++){
    b[i]=r.nextInt(100);
}

int some=0;
     int some1=0;
     int some2=0;
     for(int i=0; i<12;i++){
         some+=b[i];
         some1*=b[i];
         some2+=b[i];
     }
some2/=12;

     int[] v=new int[20];
     for(int i=0; i<20;i++){
         v[i]=r.nextInt(100);
       System.out.println(v[i]);
     }

int a=v[0];
     int b1=v[0];
     for(int i=0; i<20;i++){
        if(a<v[i]) {
            a = v[i];

        }


     }

     for(int i=0; i<20;i++){
        // if(b > v[i]){
      //       b=v[i];
       //  }

     }



     int some12=0;
     int some113=0;
     int some22=0;

     int[] ll=new int[15];
     for(int i=0; i<15; i++){
         ll[i]=i+1;
     some12+=ll[i];
         some113*=ll[i];
         some22+=ll[i];
     }
some22/=15;




     int[] dzebna={1,2,3,4,5,6,7,8};
     int x=12;
     for(int i=0; i<dzebna.length;i++){
         if(dzebna[i]==x){
             System.out.println("x aris masivshi");
         break;
         }
     else{
             System.out.println("x ar aris masivshi");
             break;
     }


     }

     //int xx= sc.nextInt();
//int[] ar={3,7,4};
 //    int[] bb=new int[ar.length+1 ];
 //    for(int i=0; i<ar.length;i++){
  //       bb[i]=ar[i];
//
   //   }

  //   bb[bb.length-1]=xx;
//ar=bb;
  //   for(int i=0; i<bb.length;i++){
  //      System.out.println(ar[i]);
//
   //  }

    // int l1=10;
  //  int[] tk={1,2,3,4,5,6,7,8};
 //  for(int i=0;i<tk.length;i++){
  //      if(tk[i]+tk[i]==l1&&tk[i]!=tk[i]){
  //          System.out.println(tk[i]);
  //     }
  //  }



int[] arr={3,8,4,2,9,23,12};
     int ricxvi=sc.nextInt();
for(int i=0;i<arr.length;i++){
    if(arr[i]==ricxvi){
        arr[i]=0;
    }

}
     for(int i=0;i<arr.length;i++){
         System.out.println(arr[i]);

     }

int some25=0;
     int[] arr1={3,8,4,2,9,23,12};
     int ricxvi1=sc.nextInt();








}