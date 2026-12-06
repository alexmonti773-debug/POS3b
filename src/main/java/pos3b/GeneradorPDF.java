package pos3b;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Generador nativo de PDF (estandar PDF 1.4) sin librerias externas.
 * Genera un comprobante / ticket termico descargable listo para imprimir.
 */
public class GeneradorPDF {

    public static void crearTicketPDF(String rutaArchivo, int folio, String cajero,
                                      List<ItemTicket> items, double subtotal,
                                      double iva, double total, double pagoCon,
                                      double cambio, String metodoPago) throws IOException {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        String fechaHora = sdf.format(new Date());

        List<String> lineas = new ArrayList<>();
        lineas.add("==========================================");
        lineas.add("          TIENDAS 3B - SUCURSAL 042       ");
        lineas.add("      BBB - BUENO, BONITO Y BARATO        ");
        lineas.add("       RFC: T3B040209ABC - REGIMEN GRAL   ");
        lineas.add("==========================================");
        lineas.add("FOLIO TICKET : #" + String.format("%06d", folio));
        lineas.add("FECHA/HORA   : " + fechaHora);
        lineas.add("CAJA         : CAJA 01");
        lineas.add("CAJERO       : " + limpiarTexto(cajero));
        lineas.add("METODO PAGO  : " + limpiarTexto(metodoPago));
        lineas.add("------------------------------------------");
        lineas.add("CANT  DESCRIPCION              IMPORTE");
        lineas.add("------------------------------------------");

        int totalArticulos = 0;
        for (ItemTicket item : items) {
            totalArticulos += item.getCantidad();
            String desc = limpiarTexto(item.getProducto().getNombre());
            if (desc.length() > 22) {
                desc = desc.substring(0, 22);
            }
            String lineaProd = String.format("%-5d %-22s $%8.2f",
                    item.getCantidad(), desc, item.getSubtotal());
            lineas.add(lineaProd);
            lineas.add(String.format("      Cod:%s  ($%.2f c/u)",
                    item.getProducto().getCodigo(), item.getProducto().getPrecio()));
        }

        lineas.add("------------------------------------------");
        lineas.add(String.format("ARTICULOS TOTALES : %d", totalArticulos));
        lineas.add(String.format("SUBTOTAL          : $%10.2f", subtotal));
        lineas.add(String.format("IVA (16%%)         : $%10.2f", iva));
        lineas.add(String.format("TOTAL A PAGAR     : $%10.2f", total));
        lineas.add("------------------------------------------");
        lineas.add(String.format("SU PAGO           : $%10.2f", pagoCon));
        lineas.add(String.format("CAMBIO            : $%10.2f", cambio));
        lineas.add("==========================================");
        lineas.add("       GRACIAS POR SU COMPRA EN 3B!       ");
        lineas.add("    CONSERVE SU TICKET PARA ACLARACIONES  ");
        lineas.add("==========================================");

        int pageWidth = 320;
        int lineHeight = 14;
        int marginTop = 30;
        int marginBottom = 30;
        int pageHeight = Math.max(420, marginTop + marginBottom + (lineas.size() * lineHeight));

        StringBuilder contentStream = new StringBuilder();
        contentStream.append("BT\n");
        contentStream.append("/F1 9 Tf\n");
        int y = pageHeight - marginTop;

        for (String linea : lineas) {
            String escaped = escapePdfString(linea);
            contentStream.append(String.format("1 0 0 1 20 %d Tm (%s) Tj\n", y, escaped));
            y -= lineHeight;
        }
        contentStream.append("ET\n");

        byte[] streamBytes = contentStream.toString().getBytes(StandardCharsets.ISO_8859_1);

        List<Integer> offsets = new ArrayList<>();
        StringBuilder pdf = new StringBuilder();
        pdf.append("%PDF-1.4\n");

        offsets.add(pdf.length());
        pdf.append("1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n");

        offsets.add(pdf.length());
        pdf.append("2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n");

        offsets.add(pdf.length());
        pdf.append(String.format(
                "3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 %d %d] /Contents 4 0 R /Resources << /Font << /F1 5 0 R >> >> >>\nendobj\n",
                pageWidth, pageHeight));

        offsets.add(pdf.length());
        pdf.append(String.format("4 0 obj\n<< /Length %d >>\nstream\n", streamBytes.length));
        pdf.append(contentStream);
        pdf.append("endstream\nendobj\n");

        offsets.add(pdf.length());
        pdf.append("5 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Courier >>\nendobj\n");

        int xrefPos = pdf.length();
        pdf.append("xref\n");
        pdf.append(String.format("0 %d\n", offsets.size() + 1));
        pdf.append("0000000000 65535 f \n");
        for (int offset : offsets) {
            pdf.append(String.format("%010d 00000 n \n", offset));
        }

        pdf.append("trailer\n");
        pdf.append(String.format("<< /Size %d /Root 1 0 R >>\n", offsets.size() + 1));
        pdf.append("startxref\n");
        pdf.append(xrefPos).append("\n");
        pdf.append("%%EOF");

        try (FileOutputStream fos = new FileOutputStream(rutaArchivo)) {
            fos.write(pdf.toString().getBytes(StandardCharsets.ISO_8859_1));
        }
    }

    private static String limpiarTexto(String s) {
        if (s == null) return "";
        return s.replace("á", "a").replace("é", "e").replace("í", "i")
                .replace("ó", "o").replace("ú", "u").replace("ñ", "n")
                .replace("Á", "A").replace("É", "E").replace("Í", "I")
                .replace("Ó", "O").replace("Ú", "U").replace("Ñ", "N");
    }

    private static String escapePdfString(String s) {
        return s.replace("\\", "\\\\")
                .replace("(", "\\(")
                .replace(")", "\\)");
    }
}
