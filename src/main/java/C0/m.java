package C0;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import m.AbstractC3879d;
import y0.AbstractC4638A;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static final /* synthetic */ int j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f695i;

    static {
        AbstractC4638A.a("media3.datasource");
    }

    public m(Uri uri, long j9, int i7, byte[] bArr, Map map, long j10, long j11, String str, int i9) {
        byte[] bArr2 = bArr;
        A0.b.e(j9 + j10 >= 0);
        A0.b.e(j10 >= 0);
        A0.b.e(j11 > 0 || j11 == -1);
        this.f687a = uri;
        this.f688b = j9;
        this.f689c = i7;
        this.f690d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f691e = Collections.unmodifiableMap(new HashMap(map));
        this.f692f = j10;
        this.f693g = j11;
        this.f694h = str;
        this.f695i = i9;
    }

    public final l a() {
        l lVar = new l();
        lVar.f678a = this.f687a;
        lVar.f679b = this.f688b;
        lVar.f680c = this.f689c;
        lVar.f681d = this.f690d;
        lVar.f682e = this.f691e;
        lVar.f683f = this.f692f;
        lVar.f684g = this.f693g;
        lVar.f685h = this.f694h;
        lVar.f686i = this.f695i;
        return lVar;
    }

    public final String toString() {
        String str;
        int i7 = this.f689c;
        if (i7 == 1) {
            str = "GET";
        } else if (i7 == 2) {
            str = "POST";
        } else {
            if (i7 != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        String strValueOf = String.valueOf(this.f687a);
        int length = strValueOf.length() + str.length() + 70;
        String str2 = this.f694h;
        StringBuilder sbB = AbstractC4653o.b(AbstractC3879d.g(length, str2), "DataSpec[", str, " ", strValueOf);
        sbB.append(", ");
        sbB.append(this.f692f);
        sbB.append(", ");
        sbB.append(this.f693g);
        sbB.append(", ");
        sbB.append(str2);
        sbB.append(", ");
        return AbstractC3879d.p(sbB, this.f695i, "]");
    }
}
