package z2;

import com.kuaishou.weapon.p0.bg;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f39881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File[] f39882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File[] f39883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f39884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public G1.b f39885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f39886g;

    public b(c cVar, String str) {
        this.f39886g = cVar;
        this.f39880a = str;
        int i7 = cVar.f39893g;
        this.f39881b = new long[i7];
        this.f39882c = new File[i7];
        this.f39883d = new File[i7];
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append('.');
        int length = sb2.length();
        for (int i9 = 0; i9 < cVar.f39893g; i9++) {
            sb2.append(i9);
            File[] fileArr = this.f39882c;
            String string = sb2.toString();
            File file = cVar.f39887a;
            fileArr[i9] = new File(file, string);
            sb2.append(bg.k);
            this.f39883d[i9] = new File(file, sb2.toString());
            sb2.setLength(length);
        }
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder();
        for (long j : this.f39881b) {
            sb2.append(' ');
            sb2.append(j);
        }
        return sb2.toString();
    }
}
