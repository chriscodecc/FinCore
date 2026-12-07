public class BloomFilter {
    

    public int hash(String ticker, int capacity){
        int hashValue = 0;

        for(int i=0; i<ticker.length(); i++ ){
            hashValue = (hashValue * 31) + (int) ticker.charAt(i);
        }

        return (hashValue & 0x7fffffff)  % capacity;
    }
}


