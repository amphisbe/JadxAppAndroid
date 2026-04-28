package m1;

import M4.l;
import android.text.TextUtils;

/* JADX INFO: renamed from: m1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3907b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34459e;

    public C3907b(int i7, int i9, int i10, int i11, int i12) {
        this.f34455a = i7;
        this.f34456b = i9;
        this.f34457c = i10;
        this.f34458d = i11;
        this.f34459e = i12;
    }

    public static C3907b a(String str) {
        A0.b.e(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i7 = -1;
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        for (int i12 = 0; i12 < strArrSplit.length; i12++) {
            String strH = l.H(strArrSplit[i12].trim());
            strH.getClass();
            switch (strH) {
                case "end":
                    i9 = i12;
                    break;
                case "text":
                    i11 = i12;
                    break;
                case "start":
                    i7 = i12;
                    break;
                case "style":
                    i10 = i12;
                    break;
            }
        }
        if (i7 == -1 || i9 == -1 || i11 == -1) {
            return null;
        }
        return new C3907b(i7, i9, i10, i11, strArrSplit.length);
    }
}
