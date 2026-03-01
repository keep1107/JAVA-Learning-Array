
import java.util.Arrays;

public class Array_send {

	public static void main(String[] args) {
		//System.out.println(Arrays.toString(args));->用java Main.java a後的a就是輸入
		//public static void main(String...args)=int...i
		int[] iex = {12,8,91,55,64,18};
		Arrays.sort(iex);
		arraysall(iex);
		send(1,10,80,10,50);
		arrayssend(12,14,15,16,17,18);
	}
    private static void arraysall(int[] xx) {
    	int io = xx[0];
    	for(int iiexs:xx) {
    		if(io<iiexs) {
    			io=iiexs;
    		}
    	}
    	System.out.println("最大值："+io);
    	for(int i=0;i<xx.length;i++) {
    		if(io>xx[i]) {
    			io=xx[i];
    		}
    	
    	}
    	System.out.println("最小值："+io);
    }
    private static void send(int i,int...x) {
    	
    	System.out.println(i+""+Arrays.toString(x));
    	int sun=0;
    	for(int a=0;a<x.length;a++) {
    		sun+=x[a];
    	}
    	System.out.println(sun);
    }
    private static void arrayssend(int...x2) {
    	//不確定要多少個 =>int[] x2{看你放多少數}
    	System.out.println(Arrays.toString(x2));
    }
    
    
}
