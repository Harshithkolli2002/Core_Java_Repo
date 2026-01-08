import java.math.BigInteger;

public class Stock {

    public Stock() {

    }

    /**
     * constructing a glorified set method.
     * @param tickerSymbol
     * @param tickerName
     * @param sector_id
     * @param subsector_id
     */
    public Stock(String tickerSymbol, String tickerName, int sector_id, int subsector_id) {
        this.tickerSymbol = tickerSymbol;
        this.tickerName = tickerName;
        this.sector_id = sector_id;
        this.subsector_id = subsector_id;
    }

    // These are Instance Variables (Living on the Heap)
    private String tickerSymbol;
    private String tickerName;
    private BigInteger marketCap;
    private int sector_id;
    private int subsector_id;
    private double currentRatio;
//getter and setter method
    public String getTickerSymbol() {
        return tickerSymbol;
    }
    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;//this keyword referse to the current mtd
    }
    public String getTickerName() {
        return tickerName;
    }
    public void setTickerName(String tickerName) {
        this.tickerName = tickerName;
    }
    public BigInteger getMarketCap() {
        return marketCap;
    }
    public void setMarketCap(BigInteger marketCap) {
        this.marketCap = marketCap;
    }
    public int getSector_id() {
        return sector_id;
    }
    public void setSector_id(int sector_id) {
        this.sector_id = sector_id;
    }
    public int getSubsector_id() {
        return subsector_id;
    }
    public void setSubsector_id(int subsector_id) {
        this.subsector_id = subsector_id;
    }
    public double getCurrentRatio() {
        return currentRatio;
    }
    public void setCurrentRatio(double currentRatio) {
        this.currentRatio = currentRatio;
    }
    public static void main(String[] args) {
    }
}