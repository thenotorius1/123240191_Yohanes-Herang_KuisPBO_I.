/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jasakirimkita_123240191;

/**
 *
 * @author Lab Informatika
 */
public abstract class KirimSameDay extends PaketKiriman{

	public KirimSameDay(double hargaDasar) throws DataKirimTidakValidException {
		super(hargaDasar);
		this.KirimSameDay = "SameDay";
	}
	@Override
	public double hitungTotalHarga(){
		return hargaDasar;

	
}
