class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int n = image.length;
        for(int i = 0;i<n;i++){
            rev(image[i]);
        }
        for(int i = 0;i<n;i++){
            flip(image[i]);
        }
        return image;
    }
    static void rev(int [] arr){
        int front = 0;
        int rear = arr.length - 1;
        while(front<rear){
            int temp = arr[front];
            arr[front] = arr[rear];
            arr[rear] = temp;
            front++;
            rear--;
        }
    } 
    static void flip(int[] arr){
        for(int i = 0;i<arr.length;i++){
            if(arr[i] == 0){
                arr[i] = 1;
            }else{
                arr[i] = 0;
            }
        }
    }
}