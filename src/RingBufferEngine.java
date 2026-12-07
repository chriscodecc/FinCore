public class RingBufferEngine {
    long[] timestamp;
    int[] instrument;
    long[] prices;
    int[] volumes;
    int capacity;
    int pointer;

    public RingBufferEngine(int capacity){
        this.capacity = capacity;
        pointer = 0;
        timestamp = new long[capacity];
        instrument = new int[capacity];
        prices = new long[capacity]; 
        volumes = new int[capacity];
        }
    
    public void insert(long timestamp, int instrument, long price, int volume){
        this.timestamp[pointer] = timestamp;
        this.instrument[pointer] = instrument;
        this.prices[pointer] = price;
        this.volumes[pointer] = volume;

        pointer = (pointer + 1 ) % capacity;
    }
}
