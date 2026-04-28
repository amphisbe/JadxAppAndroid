package m1;

import A0.A;
import android.graphics.PointF;
import android.util.Log;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f34469a = Pattern.compile("\\{([^}]*)\\}");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f34470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f34471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f34472d;

    static {
        int i7 = A.f7a;
        Locale locale = Locale.US;
        f34470b = Pattern.compile(String.format(locale, "\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        f34471c = Pattern.compile(String.format(locale, "\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        f34472d = Pattern.compile("\\\\an(\\d+)");
    }

    public static PointF a(String str) {
        String strGroup;
        String strGroup2;
        Matcher matcher = f34470b.matcher(str);
        Matcher matcher2 = f34471c.matcher(str);
        boolean zFind = matcher.find();
        boolean zFind2 = matcher2.find();
        if (zFind) {
            if (zFind2) {
                StringBuilder sb2 = new StringBuilder(str.length() + 82);
                sb2.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                sb2.append(str);
                sb2.append("'");
                Log.i("SsaStyle.Overrides", sb2.toString());
            }
            strGroup = matcher.group(1);
            strGroup2 = matcher.group(2);
        } else {
            if (!zFind2) {
                return null;
            }
            strGroup = matcher2.group(1);
            strGroup2 = matcher2.group(2);
        }
        strGroup.getClass();
        float f5 = Float.parseFloat(strGroup.trim());
        strGroup2.getClass();
        return new PointF(f5, Float.parseFloat(strGroup2.trim()));
    }
}
