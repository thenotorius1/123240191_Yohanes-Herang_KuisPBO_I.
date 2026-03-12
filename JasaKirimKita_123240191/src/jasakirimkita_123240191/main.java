/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jasakirimkita_123240191;

/**
 *
 * @author Lab Informatika
 */
import java.util.ArrayList;
import java.util.Scanner;
public class main {

	/**
	 * @param args the command line arguments
	 */
	public static void main(String[] args) {
		// TODO code application logic here
		Scanner input = newScanner(System.in);
		ArrayList<Pengirim> pengirimList = new ArrayList<>();
		ArrayList<Pesanan> pesananList = new ArrayList<>();
		
		int menu;
		
		do{
			System.out.println("===System Pengiriman Paket===");
			System.out.println("1. Melakukan pemesanan");
			System.out.println("2. Keluar dari menu");
			System.out.println("Pilih Menu :");
			
			menu = input.nextlnt();
			
			if(menu == 1){
				System.out.println("Masukan nama :");
				String nama = input.nextLine();
				
				System.out.println("Masukan Harga paket :");
				String paket = input.nextLine();
				
				System.out.println("Ongkos Dasar paket :");
				String ongkos = input.nextLine();

				System.out.println("Jenis pengiriman hanya bisa di lakukan input menggunkan angka");
				continue;
				}
					System.out.println("---Data pengiriman---");
					System.out.println("Harag Dasar :");
					double harga = input.nextDouble();
					
					if (harga <= 0){
						System.out.println("Harga Dasar harus lebih dari 0");
						continue;
					}
					System.out.println("Jenis Pengiriman(1. Regular / 2. Ekspres / 3. SameDay ) :");
					int jenis = input.nextInt();
					
					Pengirim p = new Pengirim(nama, paket);
					PaketKiriman k;
					
					try {
						if (jenis == 1 ){
							k = KirimRegular(harga);
						}else(jenis == 2) {
							k == KirimEkspres(harga);
						}else(jenis == 3){
							k == KirimSameDay(harga);
					}
					PengirimList.add(p);
					PaketKirimanan.add(k)
					System.out.println("Pesanan berhasil di tambahkan");	
			}catch (Exceprion e){
				System.out.println("{ERROR}" + E.getMessage());
			}
		}
	}
	
}
