package h6;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class U extends E {
    public W f() {
        int i7 = this.f32660b;
        if (i7 == 0) {
            int i9 = W.f32686c;
            return r0.j;
        }
        if (i7 != 1) {
            W wM = W.m(i7, this.f32659a);
            this.f32660b = wM.size();
            this.f32661c = true;
            return wM;
        }
        Object obj = this.f32659a[0];
        Objects.requireNonNull(obj);
        int i10 = W.f32686c;
        return new z0(obj);
    }
}
