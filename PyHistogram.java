import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.Value;

public class PyHistogram {

    public static void BuildHistogram(Object[] values, String fname, boolean how) {

        // allowAllAccess(true) ii da voie lui Python sa acceseze clasele native de Java
        try (Context context = Context.newBuilder("python").allowAllAccess(true).build()) {

            // codu de python
            String src =
                    "import java\n" +
                            "from collections import Counter\n" +
                            "BufferedImage = java.type('java.awt.image.BufferedImage')\n" +
                            "Color = java.type('java.awt.Color')\n" +
                            "ImageIO = java.type('javax.imageio.ImageIO')\n" +
                            "File = java.type('java.io.File')\n" +
                            "\n" +

                            "def draw_plot(data, filename, is_barchart):\n" +
                            "    vals = []\n" +
                            "    labels = []\n" +
                            "    if not is_barchart:\n" +
                            "        vals = list(data)\n" +
                            "        labels = [str(i) for i in range(len(data))]\n" +
                            "    else:\n" +
                            "        counts = Counter(list(data))\n" +
                            "        labels = list(counts.keys())\n" +
                            "        vals = list(counts.values())\n" +
                            "\n" +
                            "    if len(vals) == 0:\n" +
                            "        return False\n" +
                            "\n" +
                            "    width = 1000\n" +
                            "    height = 500\n" +
                            "    image = BufferedImage(width, height, BufferedImage.TYPE_INT_RGB)\n" +
                            "    g = image.createGraphics()\n" +
                            "\n" +
                            "    g.setColor(Color.WHITE)\n" +
                            "    g.fillRect(0, 0, width, height)\n" +
                            "\n" +
                            "    max_val = max(vals)\n" +
                            "    if max_val == 0: max_val = 1\n" +
                            "    \n" +
                            "    bar_w = width // len(labels)\n" +
                            "    if bar_w == 0: bar_w = 1\n" +
                            "\n" +
                            "    for i in range(len(labels)):\n" +
                            "        h = int((vals[i] / max_val) * (height - 60))\n" +
                            "        x = i * bar_w\n" +
                            "        if is_barchart:\n" +
                            "            g.setColor(Color(70, 130, 180)) # SteelBlue\n" +
                            "            g.fillRect(x + 2, height - h - 30, max(1, bar_w - 4), h)\n" +
                            "            g.setColor(Color.BLACK)\n" +
                            "            g.drawString(str(labels[i]), x + 2, height - 10)\n" +
                            "        else:\n" +
                            "            g.setColor(Color(70, 130, 180))\n" +
                            "            g.drawOval(x + bar_w // 2, height - h - 30, 8, 8)\n" +
                            "\n" +
                            "    g.dispose()\n" +
                            "    ImageIO.write(image, 'png', File(filename + '.png'))\n" +
                            "    return True\n";

            context.eval("python", src);
            Value drawPlotFunc = context.getBindings("python").getMember("draw_plot");

            // executam programu si transmitem argumentele
            drawPlotFunc.execute(values, fname, how);
            System.out.println("SUCCESS : [" + fname + ".png]");

        } catch (Exception e) {
            System.err.println("Eroare la execuția codului Python din GraalVM:");
            e.printStackTrace();
        }
    }
}