package com.java.problems.greedy;

public class FeedTheHamsters {
    public static void main(String[] args) {
        String hamsters = "..HH";
        System.out.println(minimumBuckets(hamsters));
    }

    public static int minimumBuckets(String hamsters) {

        char[] hams = hamsters.toCharArray();
        int minBucks = 0;

        for(int i = 0; i < hams.length; i++){
            if(hams[i]!='H'){
                continue;
            }
            if(i > 0 && hams[i-1] == 'B'){
                continue;
            }
            if(i + 1 < hams.length && hams[i + 1] == '.'){
                minBucks++;
                hams[ i + 1] = 'B';
            }
            else if( i > 0 && hams[i-1] == '.'){
                minBucks++;
                hams[ i - 1] = 'B';
            }else {
                return -1;
            }
        }
        System.out.println(String.valueOf(hams));
        return minBucks;
    }
}
