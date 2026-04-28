package Rb;

import com.kuaishou.weapon.p0.bg;
import dc.C;
import dc.J;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f7089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f7090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f7091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public G1.b f7094g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7095h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f7096i;
    public final /* synthetic */ h j;

    public e(h hVar, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.j = hVar;
        this.f7088a = key;
        this.f7089b = new long[hVar.f7111c];
        this.f7090c = new ArrayList();
        this.f7091d = new ArrayList();
        StringBuilder sb2 = new StringBuilder(key);
        sb2.append('.');
        int length = sb2.length();
        for (int i7 = 0; i7 < hVar.f7111c; i7++) {
            sb2.append(i7);
            this.f7090c.add(new File(this.j.f7109a, sb2.toString()));
            sb2.append(bg.k);
            this.f7091d.add(new File(this.j.f7109a, sb2.toString()));
            sb2.setLength(length);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [dc.d] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    public final f a() {
        byte[] bArr = Qb.c.f6778a;
        if (!this.f7092e) {
            return null;
        }
        h hVar = this.j;
        if (!hVar.f7119m && (this.f7094g != null || this.f7093f)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long[] jArr = (long[]) this.f7089b.clone();
        try {
            int i7 = hVar.f7111c;
            for (int i9 = 0; i9 < i7; i9++) {
                File file = (File) this.f7090c.get(i9);
                Intrinsics.checkNotNullParameter(file, "file");
                ?? O7 = U8.b.O(file);
                if (!hVar.f7119m) {
                    this.f7095h++;
                    O7 = new d(O7, hVar, this);
                }
                arrayList.add(O7);
            }
            return new f(this.j, this.f7088a, this.f7096i, arrayList, jArr);
        } catch (FileNotFoundException unused) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Qb.c.c((J) it.next());
            }
            try {
                hVar.s(this);
            } catch (IOException unused2) {
            }
            return null;
        }
    }

    public final void b(C writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        for (long j : this.f7089b) {
            writer.writeByte(32);
            writer.C(j);
        }
    }
}
