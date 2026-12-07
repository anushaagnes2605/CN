import java.util.*; 
class CRC{ 
    static String xor(String a,String b){ 
        String res=""; 
        for(int i=1;i<b.length();i++){ 
            if(a.charAt(i)==b.charAt(i)){  res+="0";  } 
            else{  res+="1";  } 
        } 
        return res; 
    } 
    static String mod2(String div,String divs){ 
        int n=div.length(); 
        int pick=divs.length(); 
        String tmp=div.substring(0,pick); 
        while(pick<n){ 
            if(tmp.charAt(0)=='1'){ 
                tmp=xor(divs,tmp)+div.charAt(pick); 
            }else{ 
                tmp=xor("0".repeat(divs.length()),tmp)+div.charAt(pick); } 
            pick++; 
        } 
        if(tmp.charAt(0)=='1'){   tmp=xor(divs,tmp);  } 
        else{  tmp=xor("0".repeat(divs.length()),tmp);  } 
        return tmp; 
    } 
    static String encode(String data,String key){ 
        String str=data+"0".repeat(key.length()-1); 
        String rem=mod2(str,key); 
        return data+rem; 
    } 
 
 
    static String decode(String code,String key){ 
        String remi=mod2(code,key); 
        if(remi.contains("1")){  return "1"; } 
        return "0"; 
    } 
 
    public static void main(String args[]){ 
        Scanner sc = new Scanner(System.in); 
        System.out.print("Enter Data: "); 
        String data = sc.next(); 
        System.out.print("Enter Key: "); 
        String key = sc.next(); 
        System.out.println("\nSender Side"); 
        System.out.println("Data: " + data); 
        System.out.println("Key: " + key); 
        String code = encodeData(data, key); 
        System.out.println("Encoded Data: " + code); 
        System.out.println("\nReceiver Side"); 
        if (receiver(code, key) == 1) 
            System.out.println("Data is correct (No errors detected)"); 
        else 
            System.out.println("Data is incorrect (Error detected)"); 
        sc.close();    } 
}