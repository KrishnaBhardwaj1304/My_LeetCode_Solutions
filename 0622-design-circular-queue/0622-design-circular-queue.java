 class MyCircularQueue {

     public int [] arr;
     public int front ;
     public int rear ;
     public int elements ;
     public int capacity ;



     public MyCircularQueue(int k) {
         arr = new int[k];
         front = 0;
         rear = -1;
         elements = 0;
         capacity = k;

     }
    
     public boolean enQueue(int value) {
         if(isFull()){
             return false;
         }
         rear = (rear  + 1) % capacity;
         arr[rear] = value;
         elements++;
         
         return true;
     }
    
     public boolean deQueue() {
         if(isEmpty()){
             return false;
         }
         front = (front+1) % capacity;
         elements --;
         return true;
        
     }
    
     public int Front() {
         if(isEmpty()){
             return -1;
         }
        //  front = (front + 1) % capacity;
         return arr[front];
     }
    
     public int Rear() {
         if(isEmpty()){
             return -1;
         }
         return arr[rear];
        
     }
    
     public boolean isEmpty() {
         if(elements == 0){
             return true;
         }
         return false;
     }
    
     public boolean isFull() {
         if(elements == capacity){
             return true;
         }
         return false;
     }
 }

// /**
//  * Your MyCircularQueue object will be instantiated and called as such:
//  * MyCircularQueue obj = new MyCircularQueue(k);
//  * boolean param_1 = obj.enQueue(value);
//  * boolean param_2 = obj.deQueue();
//  * int param_3 = obj.Front();
//  * int param_4 = obj.Rear();
//  * boolean param_5 = obj.isEmpty();
//  * boolean param_6 = obj.isFull();
//  */