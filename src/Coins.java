
public class Coins {
	public static int Solution(int[] A) {
	    int n = A.length;
	    int base = 0;
	    for (int i = 0; i < n - 1; i++) {
	        if (A[i] == A[i + 1]) base++;
	    }

	    int best = -1;

	    for (int i = 0; i < n; i++) {
	        int adjBeforeFlip = 0;
	        if (i > 0 && A[i] == A[i - 1])  adjBeforeFlip++;
	        if (i < n - 1 && A[i] == A[i + 1])  adjBeforeFlip++;

	        int newVal = 1 - A[i];

	        int adjAfterFlip = 0;
	        if (i > 0 && newVal == A[i - 1]) adjAfterFlip++;
	        if (i < n - 1 && newVal == A[i + 1]) adjAfterFlip++;

	        int gain = adjAfterFlip -  adjBeforeFlip;
	        best = Math.max(best, base + gain);
	    }

	    return best;
	}


	public static void main(String[] args) {
		int[] A = { 1, 1, 0, 1, 0, 0, 1, 1 };
		int [] B= {1,1,1,1,1};
		System.out.println(Solution(A));
		System.out.println(Solution(B));

	}

}
