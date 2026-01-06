import java.util.Scanner;
public class capitalizeTheTitle {
    public static void main(String[] args) {
        Scanner al=new Scanner(System.in);
        System.out.print("Enter the String: ");
        String title=al.nextLine();
        char[] exp=title.toCharArray();
        int i=0;
        int j=0;
        int cnt=0;
        while(j<title.length()){
            if(Character.isLetter(exp[j])){
                exp[j]=Character.toLowerCase(exp[j]);
                cnt++;
            }
            else if(Character.isWhitespace(exp[j])){
                if(cnt>=3){
                    exp[i]=Character.toUpperCase(exp[i]);
                }
                i=j+1;
                cnt=0;
            }
            j++;
        }
        if(cnt>=3){
            exp[i]=Character.toUpperCase(exp[i]);
        }
        System.out.print("The correct for is: "+new String(exp));
    }
}
