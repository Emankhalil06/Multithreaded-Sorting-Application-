package sorting;

public class Merge {

	public static void main(String[] args) {
	
	
	}
	public static int[] merge(int[] left, int[] right) {
		int [] result=new int[left.length +right.length];
		int i=0,j=0,k=0;
		while(i<left.length && j<right.length) {
			if(left[i]<right[j]) {
				result[k]=left[i];
				i++;
			}
			else {
				result[k]=right[j];
				j++;
			}
			k++;
		}
		while(i<left.length) {
			result[k]=left[i];
			i++;
			k++;
		}
		while(j<right.length) {
			result[k]=right[j];
			j++;
			k++;
		}
		return result;
	}

}
