package utng.gtid2.adcl.util;

import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import javafx.embed.swing.SwingFXUtils;
import javafx.scene.Node;
import javafx.scene.SnapshotParameters;
import javafx.scene.image.WritableImage;


public class GraficasUtil {
        public static String exportarNodoComoPng(Node nodo, String rutaSalida) throws IOException
        {
        WritableImage imagen = nodo.snapshot(new SnapshotParameters(), null);
        File archivo = new File(rutaSalida);
        ImageIO.write(SwingFXUtils.fromFXImage(imagen, null), "png", archivo);
        return archivo.getAbsolutePath();
        }
}
