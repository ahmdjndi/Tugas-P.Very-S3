public class Motor { 
    public String tipeMesin; 
    public String merek; 
    public String sistemPengapian; 
    public double volumeLangkah; 
    public double dayaMaksimum; 
    public double torsiMaksimum; 
    
    public double akselerasi(){ 
        double aksel; 
        aksel = (dayaMaksimum + torsiMaksimum)*1000; 
        return aksel; 
    } 
    public double topSpeed(){ 
        double topS; 
        topS = volumeLangkah + dayaMaksimum + torsiMaksimum; 
        return topS; 
    } 
}
