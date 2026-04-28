package R0;

import b1.C0831f;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f6890c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6891a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6892b = -1;

    public final boolean a(String str) {
        Matcher matcher = f6890c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            int i7 = A0.A.f7a;
            int i9 = Integer.parseInt(strGroup, 16);
            int i10 = Integer.parseInt(matcher.group(2), 16);
            if (i9 <= 0 && i10 <= 0) {
                return false;
            }
            this.f6891a = i9;
            this.f6892b = i10;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final void b(y0.F f5) {
        int i7 = 0;
        while (true) {
            y0.E[] eArr = f5.f38973a;
            if (i7 >= eArr.length) {
                return;
            }
            y0.E e2 = eArr[i7];
            if (e2 instanceof C0831f) {
                C0831f c0831f = (C0831f) e2;
                if ("iTunSMPB".equals(c0831f.f10462c) && a(c0831f.f10463d)) {
                    return;
                }
            } else if (e2 instanceof b1.l) {
                b1.l lVar = (b1.l) e2;
                if ("com.apple.iTunes".equals(lVar.f10474b) && "iTunSMPB".equals(lVar.f10475c) && a(lVar.f10476d)) {
                    return;
                }
            } else {
                continue;
            }
            i7++;
        }
    }
}
