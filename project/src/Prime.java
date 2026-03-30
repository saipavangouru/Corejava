public class Prime {

	public static void main(String[] args) {
		int arr[]= {12,5,3,7,8,13};
		System.out.print("{");

		for(int n:arr) {
			boolean status=true;
			if(n<=1) {
				status=false;
			}
			
			for(int i=2;i<n;i++) {
				if(n%i==0) {
					status=false;
					break;
				}
			}
			if(status) {
				System.out.print(n);
			}
			
		}
		System.out.println("}");

	}

}
