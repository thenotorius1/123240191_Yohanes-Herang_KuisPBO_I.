/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jasakirimkita_123240191;

/**
 *
 * @author Lab Informatika
 */
public class KirimRegular extends PaketKiriman{
	
	public KirimRegular(double hargaDasar) throws DataKirimTidakValidException {
		super(hargaDasar);
				this.KirimRegular = "Regular";
	}
	@Override
	public double hitungTotalHarga(){
		return hargaDasar;
	}
}

