package split;




public final class Split {
    

     
    public static long applyTip(long subtotalCents, int percent) {
        long tip=(subtotalCents/100)* percent+((subtotalCents%100)* percent+50)/100;
        return subtotalCents+tip;
    }

    public static long[] splitEvenly(long totalCents, int people) {
        long[] result=new long[people];
        long share = totalCents / people;
        long remainder =totalCents% people;
        for(int i=0;i<people;i++){
            result[i]=share;
            if(i<remainder){
                result[i]=result[i]+1;
            }
        }
        return result;
    }
}
