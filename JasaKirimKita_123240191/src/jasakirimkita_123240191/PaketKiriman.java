/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jasakirimkita_123240191;

/**
 *
 * @author Lab Informatika
 */
public abstract class PaketKiriman {
	
	protected String jenisPaket;
	protected double hargaDasar;
	
	public PaketKirim(double hargaDasar) throws DataKirimTidakValidException{
		id (hargaDasar <= 0){
		DataKirimTidakValidException("Harga Dasar tidak boleh 0 bang")
	} 
		this hargaDasar = hargaDasar;
	}
}
