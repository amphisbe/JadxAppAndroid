package q1;

import A0.A;
import A0.u;
import java.util.regex.Pattern;
import y0.H;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    static {
        Pattern.compile("^NOTE([ \t].*)?$");
    }

    public static float a(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long b(String str) {
        int i7 = A.f7a;
        String[] strArrSplit = str.split("\\.", 2);
        long j = 0;
        for (String str2 : strArrSplit[0].split(":", -1)) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j9 = j * 1000;
        if (strArrSplit.length == 2) {
            j9 += Long.parseLong(strArrSplit[1]);
        }
        return j9 * 1000;
    }

    public static void c(u uVar) throws H {
        int i7 = uVar.f68a;
        String strE = uVar.e();
        if (strE == null || !strE.startsWith("WEBVTT")) {
            uVar.y(i7);
            String strValueOf = String.valueOf(uVar.e());
            throw H.a(strValueOf.length() != 0 ? "Expected WEBVTT. Got ".concat(strValueOf) : new String("Expected WEBVTT. Got "), null);
        }
    }
}
