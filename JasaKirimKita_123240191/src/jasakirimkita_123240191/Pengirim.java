/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jasakirimkita_123240191;

/**
 *
 * @author Lab Informatika
 */
public class Pengirim {
	
	private static int counter = 1;
	private String idPengirim;
	private String nama;
	private String nomor;
	
	public Pengirim(String nama, String nomor){
		this.idPengirim = String.format("C%03d", counter++);
		this.nama = nama;
		this.nomor = nomor;
		}
	public String getIdPengirim(){
		return idPengirim;
	}
	
	public String getNama(){
		return nama;
	}
	public String getNomor(){
		return nomor;
	}
}


