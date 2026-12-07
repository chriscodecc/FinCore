public class MaxHeap {
    int[] heap;
    int size;
    int capacity;

    public MaxHeap(int capacity){
        this.capacity = capacity;
        size = 0;
        heap = new int[capacity];
    }
    // Left Child 2*i + 1
    // Right Child 2*i + 2
    // Parent (i-1) / 2
    public void insert(int price){
        if (size == capacity) throw new IndexOutOfBoundsException();
        int index_child = size;
        int index_parent;

        heap[size] = price;
        while (index_child > 0) {
            index_parent = (index_child - 1 ) / 2;
            if(heap[index_parent] < heap[index_child]){
                int val = heap[index_parent];
                heap[index_parent] = heap[index_child];
                heap[index_child] = val;
                index_child = index_parent;
            } else { break;}
        }
        size++;
    }

    public int extractMax(){
        if(size <= 0 ) throw new IllegalStateException();

        int max = heap[0];
        int index=0;
        int left_child = 2 * index + 1;
        int right_child = 2 * index + 2;
        int larger_child = 0;
        size--;
        heap[0] = heap[size];
        

        while (left_child<size) {
            // get the smaller child
            larger_child = left_child;
            if(right_child < size && heap[right_child] > heap[left_child]){
                larger_child = right_child;
            }

            int num = heap[index];
            if(num < heap[larger_child]){
                heap[index] = heap[larger_child];
                heap[larger_child] = num;
            } else {break;}

            index = larger_child;
            left_child = 2 * index + 1;
            right_child = 2 * index + 2;
        }
        return max;
    }
}
