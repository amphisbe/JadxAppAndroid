package U0;

import A0.u;
import L0.K;
import R0.k;
import R0.m;
import R0.n;
import R0.o;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f7700a = new u(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f7701b = new u(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f7702c = new u(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f7703d = new u();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f7704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public K f7705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f7708i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7709l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f7710m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7711n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f7712o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public d f7713p;

    public b() {
        c cVar = new c(new m());
        cVar.f7714b = -9223372036854775807L;
        cVar.f7715c = new long[0];
        cVar.f7716d = new long[0];
        this.f7704e = cVar;
        this.f7706g = 1;
    }

    public final u a(k kVar) throws EOFException, InterruptedIOException {
        int i7 = this.f7709l;
        u uVar = this.f7703d;
        byte[] bArr = uVar.f70c;
        if (i7 > bArr.length) {
            uVar.w(new byte[Math.max(bArr.length * 2, i7)], 0);
        } else {
            uVar.y(0);
        }
        uVar.x(this.f7709l);
        kVar.readFully(uVar.f70c, 0, this.f7709l, false);
        return uVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0370 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x038a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0272  */
    @Override // R0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(R0.o r30, R0.q r31) throws y0.H, java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instruction units count: 1091
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: U0.b.b(R0.o, R0.q):int");
    }

    @Override // R0.n
    public final boolean c(o oVar) {
        u uVar = this.f7700a;
        k kVar = (k) oVar;
        kVar.peekFully(uVar.f70c, 0, 3, false);
        uVar.y(0);
        if (uVar.q() != 4607062) {
            return false;
        }
        kVar.peekFully(uVar.f70c, 0, 2, false);
        uVar.y(0);
        if ((uVar.t() & 250) != 0) {
            return false;
        }
        kVar.peekFully(uVar.f70c, 0, 4, false);
        uVar.y(0);
        int iD = uVar.d();
        kVar.f6871f = 0;
        kVar.c(iD, false);
        kVar.peekFully(uVar.f70c, 0, 4, false);
        uVar.y(0);
        return uVar.d() == 0;
    }

    @Override // R0.n
    public final void d(K k) {
        this.f7705f = k;
    }

    @Override // R0.n
    public final void release() {
    }

    @Override // R0.n
    public final void seek(long j, long j9) {
        if (j == 0) {
            this.f7706g = 1;
            this.f7707h = false;
        } else {
            this.f7706g = 3;
        }
        this.j = 0;
    }
}
