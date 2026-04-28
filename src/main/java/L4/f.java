package l4;

import com.facebook.appevents.n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Z5.e f34135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ f[] f34136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ Q9.b f34137d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34138a;

    static {
        f[] fVarArr = {new f("PAYPAL", 0, "paypal"), new f("PAYPAL_OFFICIAL", 1, "paypal_official"), new f("PIX", 2, "pix"), new f("PAGBANK", 3, "pagbank"), new f("OVO", 4, "ovo"), new f("DANA", 5, "dana"), new f("GOPAY", 6, "gopay"), new f("Gcash", 7, "gcash"), new f("Lazada", 8, "lazada"), new f("ZALOPAY", 9, "zalopay"), new f("TrueMoney", 10, "truemoney"), new f("TNG", 11, "tng")};
        f34136c = fVarArr;
        f34137d = n.m(fVarArr);
        f34135b = new Z5.e(28);
    }

    public f(String str, int i7, String str2) {
        this.f34138a = str2;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f34136c.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f34138a;
    }
}
