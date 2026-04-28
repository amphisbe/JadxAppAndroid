package h2;

import com.kuaishou.weapon.p0.bg;
import dc.A;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: h2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3588b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f32589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f32590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f32591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public G1.b f32594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C3592f f32596i;

    public C3588b(C3592f c3592f, String str) {
        this.f32596i = c3592f;
        this.f32588a = str;
        c3592f.getClass();
        this.f32589b = new long[2];
        c3592f.getClass();
        this.f32590c = new ArrayList(2);
        c3592f.getClass();
        this.f32591d = new ArrayList(2);
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append('.');
        int length = sb2.length();
        c3592f.getClass();
        for (int i7 = 0; i7 < 2; i7++) {
            sb2.append(i7);
            this.f32590c.add(this.f32596i.f32603a.d(sb2.toString()));
            sb2.append(bg.k);
            this.f32591d.add(this.f32596i.f32603a.d(sb2.toString()));
            sb2.setLength(length);
        }
    }

    public final C3589c a() {
        if (!this.f32592e || this.f32594g != null || this.f32593f) {
            return null;
        }
        ArrayList arrayList = this.f32590c;
        int size = arrayList.size();
        int i7 = 0;
        while (true) {
            C3592f c3592f = this.f32596i;
            if (i7 >= size) {
                this.f32595h++;
                return new C3589c(c3592f, this);
            }
            if (!c3592f.f32616p.c((A) arrayList.get(i7))) {
                try {
                    c3592f.p(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i7++;
        }
    }
}
