package n1;

import com.kuaishou.weapon.p0.bg;
import i1.AbstractC3665a;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractC3665a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f34869o = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f34870p = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final StringBuilder f34871m = new StringBuilder();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f34872n = new ArrayList();

    public static long e(Matcher matcher, int i7) {
        String strGroup = matcher.group(i7 + 1);
        long j = strGroup != null ? Long.parseLong(strGroup) * bg.f21111s : 0L;
        String strGroup2 = matcher.group(i7 + 2);
        strGroup2.getClass();
        long j9 = (Long.parseLong(strGroup2) * 60000) + j;
        String strGroup3 = matcher.group(i7 + 3);
        strGroup3.getClass();
        long j10 = (Long.parseLong(strGroup3) * 1000) + j9;
        String strGroup4 = matcher.group(i7 + 4);
        if (strGroup4 != null) {
            j10 += Long.parseLong(strGroup4);
        }
        return j10 * 1000;
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x02a3, code lost:
    
        return new androidx.viewpager.widget.b(9, (z0.C4737b[]) r2.toArray(new z0.C4737b[r5]), java.util.Arrays.copyOf(r3, r6));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // i1.AbstractC3665a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final i1.b a(byte[] r32, int r33, boolean r34) {
        /*
            Method dump skipped, instruction units count: 752
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.a.a(byte[], int, boolean):i1.b");
    }
}
