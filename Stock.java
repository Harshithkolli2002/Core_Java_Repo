import java.math.BigInteger;
import java.util.Objects;
import java.util.Optional;
public class Stock {
    private static String junkvar="What the ..";

    public Stock(String tickerSymbol, String tickerName) {
    }


    public static String someJunkmtd(String someInput)
    {return junkvar+someInput;}
    // These are Instance Variables (Living on the Heap)
    private String tickerSymbol;
    private String tickerName;
    private BigInteger marketCap;
    private int sector_id;
    private int subsector_id;
    private double currentRatio;
    public Stock() {

    }
    /**
     * in this method I used the instance variables to print all instance values
     *
     */
    public void printAllVariables()
{
    System.out.println(this.tickerSymbol="AAPL");
    System.out.println(this.tickerName="Apple Inc.");
    System.out.println(this.sector_id=34);
    System.out.println(this.subsector_id=176);
    System.out.println(this.marketCap=new BigInteger("23445567"));
    System.out.println(this.currentRatio=42324.233);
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
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Stock stock = (Stock) o;
        return Objects.equals(tickerSymbol, stock.tickerSymbol) && Objects.equals(tickerName, stock.tickerName);
    }
    @Override
    public int hashCode() {
        return Objects.hash(tickerSymbol, tickerName);
    }
    public void setCurrentRatio(double currentRatio) {
        this.currentRatio = currentRatio;
    }
    public static void main(String[] args) {

    }
}