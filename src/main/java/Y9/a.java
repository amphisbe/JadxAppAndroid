package Y9;

import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends e {
    @Override // Y9.e
    public final int a(int i7) {
        return ((-i7) >> 31) & (g().nextInt() >>> (32 - i7));
    }

    @Override // Y9.e
    public final int b() {
        return g().nextInt();
    }

    @Override // Y9.e
    public final int c(int i7) {
        return g().nextInt(i7);
    }

    @Override // Y9.e
    public final long e() {
        return g().nextLong();
    }

    public abstract Random g();
}
