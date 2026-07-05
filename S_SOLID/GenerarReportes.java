/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejemplo_Practico;

import java.io.File;
import java.util.ArrayList;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;


/**
 *
 * @author PC
 */
public class GenerarReportes {
    public void mostrarVehiculo(Vehiculo vehiculo){
    CalcularCosto calculo = new CalcularCosto();
    System.out.println("----- DATOS DEL VEHICULO -----");
    System.out.println(
            "Propietario: " + vehiculo.getPropietario()
            + "\nMarca: " + vehiculo.getMarca()
            + "\nCosto Reparacion: $" + calculo.calcular(vehiculo));
    }
    
    public void generarPDF(ArrayList<Vehiculo> vehiculos) {

        try {
            
            
        PDDocument documento = new PDDocument();
        PDPage pagina = new PDPage();
        CalcularCosto costo = new CalcularCosto();
        
        File archivo = new File("Vehiculos.pdf");

        if(archivo.exists()){
            archivo.delete();
        }

       

        documento.addPage(pagina);

        PDPageContentStream contenido =
                new PDPageContentStream(documento, pagina);

        contenido.beginText();

        contenido.setFont(
            new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD),
            16);

        contenido.newLineAtOffset(100, 700);

        contenido.showText("REPORTE DE VEHICULOS");

        int y = 40;

        contenido.setFont(
            new PDType1Font(Standard14Fonts.FontName.HELVETICA),
            12);

        for (Vehiculo v: vehiculos) {

            contenido.newLineAtOffset(0, -y);
            contenido.showText("Propietario: "
                    + v.getPropietario());

            contenido.newLineAtOffset(0, -20);
            contenido.showText("Marca: "
                    + v.getMarca());
            contenido.newLineAtOffset(0, -20);
            contenido.showText("Horas de Reparación: "
                    + v.getHorasReparacion());

            contenido.newLineAtOffset(0, -20);
            contenido.showText("Costo por Hora: $"
                    + v.getCostoHora());
            
            contenido.newLineAtOffset(0, -20);
            contenido.showText("Costo Total: $"
                    + costo.calcular(v));

            contenido.newLineAtOffset(0, -30);
            contenido.showText("--------------------------------");

            y = 30;
        }

        contenido.endText();
        contenido.close();

        documento.save("Vehiculos.pdf");
        documento.close();

        System.out.println("PDF generado correctamente.");
        } catch (Exception ex) {

            System.out.println("Error al generar PDF: "
                    + ex.getMessage());
        }
    }
}
