public class MiniGame1 { 
public static void main(String[] args) { 
Pemain1 newbie = new Pemain1(); 
newbie.nama = "Super Dragon Destroyer and Killer"; 
newbie.kecepatan = 40.3; 
newbie.kesehatan = 98; 
newbie.vitalitas = 75; 
newbie.berlari(); 
          
         if(newbie.mati()){ 
             System.out.println("Permainan Selesai"); 
         } 
    } 
} 