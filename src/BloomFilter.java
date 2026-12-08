public class BloomFilter {

    boolean[] bitArray ;
    int capacity;

    public BloomFilter(int capacity){
        this.capacity = capacity;
        bitArray  = new boolean[capacity];
    }
    

    public int getHash(String ticker, int multiplier){
        int hashValue = 0;

        for(int i=0; i<ticker.length(); i++ ){
            hashValue = (hashValue * multiplier) + (int) ticker.charAt(i);
        }
        return (hashValue & 0x7fffffff)  % capacity;
    }

    public void insert(String ticker){
        int hash1 = getHash(ticker,31);
        int hash2 = getHash(ticker,37);
        int hash3 = getHash(ticker,53);

        bitArray[hash1] = true;
        bitArray[hash2] = true;
        bitArray[hash3] = true;
    }

    public boolean mightContain(String ticker){
        if (!bitArray[getHash(ticker,31)]) {return false;} 
        if (!bitArray[getHash(ticker,37)]) {return false;}     
        if (!bitArray[getHash(ticker,53)]) {return false;} 

        return true;
    }
}


