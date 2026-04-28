package com.google.android.gms.internal.ads;

import android.graphics.Color;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdl {
    private static final Pattern zza = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Pattern zzb = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Pattern zzc = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");
    private static final Map zzd;

    static {
        HashMap map = new HashMap();
        zzd = map;
        Z1.a.v(-984833, -332841, "aliceblue", "antiquewhite", map);
        map.put("aqua", -16711681);
        map.put("aquamarine", -8388652);
        Z1.a.v(-983041, -657956, "azure", "beige", map);
        Z1.a.v(-6972, -16777216, "bisque", "black", map);
        Z1.a.v(-5171, -16776961, "blanchedalmond", "blue", map);
        Z1.a.v(-7722014, -5952982, "blueviolet", "brown", map);
        Z1.a.v(-2180985, -10510688, "burlywood", "cadetblue", map);
        Z1.a.v(-8388864, -2987746, "chartreuse", "chocolate", map);
        Z1.a.v(-32944, -10185235, "coral", "cornflowerblue", map);
        Z1.a.v(-1828, -2354116, "cornsilk", "crimson", map);
        map.put("cyan", -16711681);
        map.put("darkblue", -16777077);
        Z1.a.v(-16741493, -4684277, "darkcyan", "darkgoldenrod", map);
        map.put("darkgray", -5658199);
        map.put("darkgreen", -16751616);
        map.put("darkgrey", -5658199);
        map.put("darkkhaki", -4343957);
        Z1.a.v(-7667573, -11179217, "darkmagenta", "darkolivegreen", map);
        Z1.a.v(-29696, -6737204, "darkorange", "darkorchid", map);
        Z1.a.v(-7667712, -1468806, "darkred", "darksalmon", map);
        Z1.a.v(-7357297, -12042869, "darkseagreen", "darkslateblue", map);
        map.put("darkslategray", -13676721);
        map.put("darkslategrey", -13676721);
        map.put("darkturquoise", -16724271);
        map.put("darkviolet", -7077677);
        Z1.a.v(-60269, -16728065, "deeppink", "deepskyblue", map);
        map.put("dimgray", -9868951);
        map.put("dimgrey", -9868951);
        map.put("dodgerblue", -14774017);
        map.put("firebrick", -5103070);
        Z1.a.v(-1296, -14513374, "floralwhite", "forestgreen", map);
        map.put("fuchsia", -65281);
        map.put("gainsboro", -2302756);
        Z1.a.v(-460545, -10496, "ghostwhite", "gold", map);
        map.put("goldenrod", -2448096);
        map.put("gray", -8355712);
        Z1.a.v(-16744448, -5374161, "green", "greenyellow", map);
        map.put("grey", -8355712);
        map.put("honeydew", -983056);
        Z1.a.v(-38476, -3318692, "hotpink", "indianred", map);
        Z1.a.v(-11861886, -16, "indigo", "ivory", map);
        Z1.a.v(-989556, -1644806, "khaki", "lavender", map);
        Z1.a.v(-3851, -8586240, "lavenderblush", "lawngreen", map);
        Z1.a.v(-1331, -5383962, "lemonchiffon", "lightblue", map);
        Z1.a.v(-1015680, -2031617, "lightcoral", "lightcyan", map);
        map.put("lightgoldenrodyellow", -329006);
        map.put("lightgray", -2894893);
        map.put("lightgreen", -7278960);
        map.put("lightgrey", -2894893);
        Z1.a.v(-18751, -24454, "lightpink", "lightsalmon", map);
        Z1.a.v(-14634326, -7876870, "lightseagreen", "lightskyblue", map);
        map.put("lightslategray", -8943463);
        map.put("lightslategrey", -8943463);
        map.put("lightsteelblue", -5192482);
        map.put("lightyellow", -32);
        Z1.a.v(-16711936, -13447886, "lime", "limegreen", map);
        map.put("linen", -331546);
        map.put("magenta", -65281);
        Z1.a.v(-8388608, -10039894, "maroon", "mediumaquamarine", map);
        Z1.a.v(-16777011, -4565549, "mediumblue", "mediumorchid", map);
        Z1.a.v(-7114533, -12799119, "mediumpurple", "mediumseagreen", map);
        Z1.a.v(-8689426, -16713062, "mediumslateblue", "mediumspringgreen", map);
        Z1.a.v(-12004916, -3730043, "mediumturquoise", "mediumvioletred", map);
        Z1.a.v(-15132304, -655366, "midnightblue", "mintcream", map);
        Z1.a.v(-6943, -6987, "mistyrose", "moccasin", map);
        Z1.a.v(-8531, -16777088, "navajowhite", "navy", map);
        Z1.a.v(-133658, -8355840, "oldlace", "olive", map);
        Z1.a.v(-9728477, -23296, "olivedrab", "orange", map);
        Z1.a.v(-47872, -2461482, "orangered", "orchid", map);
        Z1.a.v(-1120086, -6751336, "palegoldenrod", "palegreen", map);
        Z1.a.v(-5247250, -2396013, "paleturquoise", "palevioletred", map);
        Z1.a.v(-4139, -9543, "papayawhip", "peachpuff", map);
        Z1.a.v(-3308225, -16181, "peru", "pink", map);
        Z1.a.v(-2252579, -5185306, "plum", "powderblue", map);
        Z1.a.v(-8388480, -10079335, "purple", "rebeccapurple", map);
        Z1.a.v(-65536, -4419697, "red", "rosybrown", map);
        Z1.a.v(-12490271, -7650029, "royalblue", "saddlebrown", map);
        Z1.a.v(-360334, -744352, "salmon", "sandybrown", map);
        Z1.a.v(-13726889, -2578, "seagreen", "seashell", map);
        Z1.a.v(-6270419, -4144960, "sienna", "silver", map);
        Z1.a.v(-7876885, -9807155, "skyblue", "slateblue", map);
        map.put("slategray", -9404272);
        map.put("slategrey", -9404272);
        map.put("snow", -1286);
        map.put("springgreen", -16711809);
        Z1.a.v(-12156236, -2968436, "steelblue", "tan", map);
        Z1.a.v(-16744320, -2572328, "teal", "thistle", map);
        Z1.a.v(-40121, 0, "tomato", "transparent", map);
        Z1.a.v(-12525360, -1146130, "turquoise", "violet", map);
        Z1.a.v(-663885, -1, "wheat", "white", map);
        Z1.a.v(-657931, -256, "whitesmoke", "yellow", map);
        map.put("yellowgreen", -6632142);
    }

    public static int zza(String str) {
        return zzc(str, true);
    }

    public static int zzb(String str) {
        return zzc(str, false);
    }

    private static int zzc(String str, boolean z3) {
        int i7;
        zzdd.zzd(!TextUtils.isEmpty(str));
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
            Matcher matcher = (z3 ? zzc : zzb).matcher(strReplace);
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
            Matcher matcher2 = zza.matcher(strReplace);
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
            Integer num = (Integer) zzd.get(zzfuv.zza(strReplace));
            if (num != null) {
                return num.intValue();
            }
        }
        throw new IllegalArgumentException();
    }
}
