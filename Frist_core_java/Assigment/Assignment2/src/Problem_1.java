

class Problem_1 {
	public static void main (String[] args) {
//		Print Prime Numbers from Array
		 int[] arr = new int [5];
		 arr[0] = 1;
			arr[1] = 2;
			arr[2] = 3;
			arr[3] = 4;
			arr[4] = 5;
			int Flag;
			for (int i = 0; i < arr.length; i++) {
				Flag = 0;
			for (int j = 2; j < arr[i]; j++) {
				if (arr[i] % j == 0 ) {
					Flag = 1;
					break;
				}
			}
			
			if (Flag  == 0 && arr[i] > 1) {
				System.out.println(arr[i]);
			}
			}
				
			
	}
	
	 public static void main5 (String[] args) {
//		 Print Alternate Elements
		 int[] arr = new int [10];
		 arr[0] = 10;
			arr[1] = 20;
			arr[2] = 30;
			arr[3] = 40;
			arr[4] = 50;
				arr[5] = 20;
				arr[6] = 30;
				arr[7] = 40;
				arr[8] = 50;
					arr[9] = 20;
					
			
	
			System.out.print("Alternate Elements : " );
			for(int i = 1; i <= arr.length-1; i++) {
				if (i % 2 != 0) {
					System.out.print(arr[i] + " ");
				}
					
				}
			}
 
	 
	
	 public static void main4 (String[] args) {
//		 Separate Odd and Even Numbers
		 int[] arr = new int [5];
		 arr[0] = 1;
			arr[1] = 2;
			arr[2] = 3;
			arr[3] = 4;
			arr[4] = 5;
//			
//		System.out.print("This is a even number : " );
//			for(int i = 0; i<arr.length; i++) {
//				if (arr[i] % 2 == 0) {
//					System.out.print(arr[i] + " ");
//					
//				}
//			}
			
			System.out.print("This is a odd number : " );
				for(int i = 0; i<arr.length; i++) {
					if (arr[i] % 2 != 0) {
						System.out.print(arr[i] + " ");
						
					}
				}
	 }
	 
	 
	 public static void main3 (String[] args) {
//		 Find the Sum of All Elements
		 int[] arr = new int [5];
		 arr[0] = 10;
			arr[1] = 20;
			arr[2] = 30;
			arr[3] = 40;
			arr[4] = 50;
			
			int sum = 0;
			for(int i = 0; i<arr.length; i++) {
				sum = sum + arr[i];
			}
			System.out.println(sum);
		 
	 }
	 
	
	 public static void main2 (String[] args) {
//	Find First Minimum and First Maximum Element
		 int[] arr = new int [5];
		 arr[0] = 10;
			arr[1] = 20;
			arr[2] = 30;
			arr[3] = 40;
			arr[4] = 50;
			
			int max = arr[0];
			for(int i = 0; i<arr.length; i++) {
				if (arr[i] > max) {
					max = arr[i];
				}
				
			}
			System.out.println(max);
		 
	 }

	public static void main1(String[] args) {
		int[] arr = new int [3];
		int flag = 0;
		arr[0] = 10;
		arr[1] = 20;
		arr[2] = 30;
		
		 for(int i = 0; i<arr.length; i++) {
			 if(arr[i] == 30) {
			flag = 1;
			 }
		 }
		 
		 if (flag == 1) {
			System.out.println("array find your no");
		}else {
			System.out.println("array dont find your no");
		}
			 
		

	}

}
