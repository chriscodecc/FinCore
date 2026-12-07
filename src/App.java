public class App {
    public static void main(String[] args) throws Exception {
        BloomFilter filter = new BloomFilter();
        int i = filter.hash("TSLA", 10000);
        
        System.out.println(i);

    }
}
