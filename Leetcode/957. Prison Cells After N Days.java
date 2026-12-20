class Solution {
    public int[] prisonAfterNDays(int[] cells, int n) {
        if(n==0){
            return cells;
        }
        int[] firstState = cells.clone();
        changeState(firstState);
        int[] temp = firstState.clone();
        changeState(temp);


        
        int modulo = 1;

        while(!Arrays.equals(firstState, temp)){
            modulo++;
            changeState(temp);

        }
        int x = 0;

        if(n%modulo==0){
            x = modulo;
        }
        else{
           x = n%modulo;
        }

        for(int i=0;i<x;i++){
            changeState(cells);
        }

        

        return cells;
    }

    public void changeState(int arr[]){
        int temp[] = arr.clone();
        arr[0]=0;
        arr[7]=0;
        for(int i=1;i<7;i++){
            if(temp[i-1]==temp[i+1]){
                arr[i] = 1;
            }
            else{
                arr[i]=0;
            }
        }

    }
}