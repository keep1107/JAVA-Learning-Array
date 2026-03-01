
import java.util.Arrays;
import java.util.List;

public class Array_Base {

	public static void main(String[] args) {
		int[] i = {18,9,30,14,90,80};
		int[][] ix = {{12,34,5},{60,67,70}};
        int[][][] ixx = {{{1,2,3,4},
        	              {4,5,7,8}},
        		          {{12,15,16,17},
        	                {12,13,16,19}}};
        
        
        for(int x=0;x<ixx.length;x++) {
        	for(int y=0;y<ixx[x].length;y++) {
        		for(int z=0;z<ixx[x][y].length;z++) {
        			System.out.print(ixx[x][y][z]+" ");
        		}
        		    System.out.println();
        	}
        	        if(x==0) {
        	        System.out.println("第一★★★★★★★★★★★★");
        	        }
        	        if(x==1) {
        	        	System.out.println("第二★★★★★★★★★★★★");
        	        }
        }//end 三維---1
        
        for(int[][] x1:ixx) {
        	for(int[] x2:x1) {
        		for(int x3:x2) {
        			System.out.printf(x3+" ");
        		}
        		System.out.println();
        	}
        	System.out.println("★★★★★★★★★★★★");
        }//end 三維---2
  //------------------------------------------------------------
  //Arrays（工具）
        Arrays.sort(i);
        System.out.println(Arrays.toString(i));
        int sortArray=Arrays.binarySearch(i,18);
        System.out.println(sortArray);
        
        int[] base1= {12,5,8,17,6};
        int[] base2= {12,5,8,17,6};
        boolean baseequal=Arrays.equals(base1,base2);
        System.out.println(baseequal);
        Arrays.fill(base2,100);
        System.out.println(Arrays.toString(base2));
        int[][] dep = {{1,2,8},{99,64,110}};
        int[][] dep2 = {{1,2,8},{99,64,100}};
        System.out.println(Arrays.deepToString(dep));
        System.out.println(Arrays.deepEquals(dep, dep2));
        System.out.println(Arrays.deepHashCode(dep2));
        int[] com1 = {100,50,90,88,79};
        int[] com2 = {100,50,90,88,70};
       int comparecom = Arrays.compare(com1, com2);
       System.out.println(comparecom);
       int miscom = Arrays.mismatch(com1, com2);
       System.out.println(miscom);//--->找出不一樣的index
        
	}
	
	

}
