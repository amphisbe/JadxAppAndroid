package A0;

import android.graphics.Color;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f23a = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f24b = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f25c = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f26d;

    static {
        HashMap map = new HashMap();
        f26d = map;
        AbstractC4549a.n(-984833, -332841, "aliceblue", "antiquewhite", map);
        AbstractC4549a.q(map, "aqua", -16711681, -8388652, "aquamarine");
        AbstractC4549a.n(-983041, -657956, "azure", "beige", map);
        AbstractC4549a.n(-6972, -16777216, "bisque", "black", map);
        AbstractC4549a.n(-5171, -16776961, "blanchedalmond", "blue", map);
        AbstractC4549a.n(-7722014, -5952982, "blueviolet", "brown", map);
        AbstractC4549a.n(-2180985, -10510688, "burlywood", "cadetblue", map);
        AbstractC4549a.n(-8388864, -2987746, "chartreuse", "chocolate", map);
        AbstractC4549a.n(-32944, -10185235, "coral", "cornflowerblue", map);
        AbstractC4549a.n(-1828, -2354116, "cornsilk", "crimson", map);
        AbstractC4549a.q(map, "cyan", -16711681, -16777077, "darkblue");
        AbstractC4549a.n(-16741493, -4684277, "darkcyan", "darkgoldenrod", map);
        AbstractC4549a.q(map, "darkgray", -5658199, -16751616, "darkgreen");
        AbstractC4549a.q(map, "darkgrey", -5658199, -4343957, "darkkhaki");
        AbstractC4549a.n(-7667573, -11179217, "darkmagenta", "darkolivegreen", map);
        AbstractC4549a.n(-29696, -6737204, "darkorange", "darkorchid", map);
        AbstractC4549a.n(-7667712, -1468806, "darkred", "darksalmon", map);
        AbstractC4549a.n(-7357297, -12042869, "darkseagreen", "darkslateblue", map);
        map.put("darkslategray", -13676721);
        map.put("darkslategrey", -13676721);
        AbstractC4549a.q(map, "darkturquoise", -16724271, -7077677, "darkviolet");
        AbstractC4549a.n(-60269, -16728065, "deeppink", "deepskyblue", map);
        map.put("dimgray", -9868951);
        map.put("dimgrey", -9868951);
        AbstractC4549a.q(map, "dodgerblue", -14774017, -5103070, "firebrick");
        AbstractC4549a.n(-1296, -14513374, "floralwhite", "forestgreen", map);
        AbstractC4549a.q(map, "fuchsia", -65281, -2302756, "gainsboro");
        AbstractC4549a.n(-460545, -10496, "ghostwhite", "gold", map);
        map.put("goldenrod", -2448096);
        map.put("gray", -8355712);
        AbstractC4549a.n(-16744448, -5374161, "green", "greenyellow", map);
        AbstractC4549a.q(map, "grey", -8355712, -983056, "honeydew");
        AbstractC4549a.n(-38476, -3318692, "hotpink", "indianred", map);
        AbstractC4549a.n(-11861886, -16, "indigo", "ivory", map);
        AbstractC4549a.n(-989556, -1644806, "khaki", "lavender", map);
        AbstractC4549a.n(-3851, -8586240, "lavenderblush", "lawngreen", map);
        AbstractC4549a.n(-1331, -5383962, "lemonchiffon", "lightblue", map);
        AbstractC4549a.n(-1015680, -2031617, "lightcoral", "lightcyan", map);
        map.put("lightgoldenrodyellow", -329006);
        map.put("lightgray", -2894893);
        map.put("lightgreen", -7278960);
        map.put("lightgrey", -2894893);
        AbstractC4549a.n(-18751, -24454, "lightpink", "lightsalmon", map);
        AbstractC4549a.n(-14634326, -7876870, "lightseagreen", "lightskyblue", map);
        map.put("lightslategray", -8943463);
        map.put("lightslategrey", -8943463);
        AbstractC4549a.q(map, "lightsteelblue", -5192482, -32, "lightyellow");
        AbstractC4549a.n(-16711936, -13447886, "lime", "limegreen", map);
        map.put("linen", -331546);
        map.put("magenta", -65281);
        AbstractC4549a.n(-8388608, -10039894, "maroon", "mediumaquamarine", map);
        AbstractC4549a.n(-16777011, -4565549, "mediumblue", "mediumorchid", map);
        AbstractC4549a.n(-7114533, -12799119, "mediumpurple", "mediumseagreen", map);
        AbstractC4549a.n(-8689426, -16713062, "mediumslateblue", "mediumspringgreen", map);
        AbstractC4549a.n(-12004916, -3730043, "mediumturquoise", "mediumvioletred", map);
        AbstractC4549a.n(-15132304, -655366, "midnightblue", "mintcream", map);
        AbstractC4549a.n(-6943, -6987, "mistyrose", "moccasin", map);
        AbstractC4549a.n(-8531, -16777088, "navajowhite", "navy", map);
        AbstractC4549a.n(-133658, -8355840, "oldlace", "olive", map);
        AbstractC4549a.n(-9728477, -23296, "olivedrab", "orange", map);
        AbstractC4549a.n(-47872, -2461482, "orangered", "orchid", map);
        AbstractC4549a.n(-1120086, -6751336, "palegoldenrod", "palegreen", map);
        AbstractC4549a.n(-5247250, -2396013, "paleturquoise", "palevioletred", map);
        AbstractC4549a.n(-4139, -9543, "papayawhip", "peachpuff", map);
        AbstractC4549a.n(-3308225, -16181, "peru", "pink", map);
        AbstractC4549a.n(-2252579, -5185306, "plum", "powderblue", map);
        AbstractC4549a.n(-8388480, -10079335, "purple", "rebeccapurple", map);
        AbstractC4549a.n(-65536, -4419697, "red", "rosybrown", map);
        AbstractC4549a.n(-12490271, -7650029, "royalblue", "saddlebrown", map);
        AbstractC4549a.n(-360334, -744352, "salmon", "sandybrown", map);
        AbstractC4549a.n(-13726889, -2578, "seagreen", "seashell", map);
        AbstractC4549a.n(-6270419, -4144960, "sienna", "silver", map);
        AbstractC4549a.n(-7876885, -9807155, "skyblue", "slateblue", map);
        map.put("slategray", -9404272);
        map.put("slategrey", -9404272);
        AbstractC4549a.q(map, "snow", -1286, -16711809, "springgreen");
        AbstractC4549a.n(-12156236, -2968436, "steelblue", "tan", map);
        AbstractC4549a.n(-16744320, -2572328, "teal", "thistle", map);
        AbstractC4549a.n(-40121, 0, "tomato", "transparent", map);
        AbstractC4549a.n(-12525360, -1146130, "turquoise", "violet", map);
        AbstractC4549a.n(-663885, -1, "wheat", "white", map);
        AbstractC4549a.n(-657931, -256, "whitesmoke", "yellow", map);
        map.put("yellowgreen", -6632142);
    }

    public static int a(String str, boolean z3) {
        int i7;
        b.e(!TextUtils.isEmpty(str));
        String strReplace = str.replace(" ", "");
        if (strReplace.charAt(0) == '#') {
            int i9 = (int) Long.parseLong(strReplace.substring(1), 16);
            if (strReplace.length() == 7) {
                return (-16777216) | i9;
            }
            if (strReplace.length() == 9) {
                return ((i9 & 255) << 24) | (i9 >>> 8);
            }
            throw new IllegalArgumentException();
        }
        if (strReplace.startsWith("rgba")) {
            Matcher matcher = (z3 ? f25c : f24b).matcher(strReplace);
            if (matcher.matches()) {
                if (z3) {
                    String strGroup = matcher.group(4);
                    strGroup.getClass();
                    i7 = (int) (Float.parseFloat(strGroup) * 255.0f);
                } else {
                    String strGroup2 = matcher.group(4);
                    strGroup2.getClass();
                    i7 = Integer.parseInt(strGroup2, 10);
                }
                String strGroup3 = matcher.group(1);
                strGroup3.getClass();
                int i10 = Integer.parseInt(strGroup3, 10);
                String strGroup4 = matcher.group(2);
                strGroup4.getClass();
                int i11 = Integer.parseInt(strGroup4, 10);
                String strGroup5 = matcher.group(3);
                strGroup5.getClass();
                return Color.argb(i7, i10, i11, Integer.parseInt(strGroup5, 10));
            }
        } else if (strReplace.startsWith("rgb")) {
            Matcher matcher2 = f23a.matcher(strReplace);
            if (matcher2.matches()) {
                String strGroup6 = matcher2.group(1);
                strGroup6.getClass();
                int i12 = Integer.parseInt(strGroup6, 10);
                String strGroup7 = matcher2.group(2);
                strGroup7.getClass();
                int i13 = Integer.parseInt(strGroup7, 10);
                String strGroup8 = matcher2.group(3);
                strGroup8.getClass();
                return Color.rgb(i12, i13, Integer.parseInt(strGroup8, 10));
            }
        } else {
            Integer num = (Integer) f26d.get(M4.l.H(strReplace));
            if (num != null) {
                return num.intValue();
            }
        }
        throw new IllegalArgumentException();
    }
}
