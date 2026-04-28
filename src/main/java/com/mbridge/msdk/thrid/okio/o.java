package com.mbridge.msdk.thrid.okio;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f28763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f28764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f28765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f28766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f28767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    o f28768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    o f28769g;

    public o() {
        this.f28763a = new byte[8192];
        this.f28767e = true;
        this.f28766d = false;
    }

    public final o a(o oVar) {
        oVar.f28769g = this;
        oVar.f28768f = this.f28768f;
        this.f28768f.f28769g = oVar;
        this.f28768f = oVar;
        return oVar;
    }

    @Nullable
    public final o b() {
        o oVar = this.f28768f;
        o oVar2 = oVar != this ? oVar : null;
        o oVar3 = this.f28769g;
        oVar3.f28768f = oVar;
        this.f28768f.f28769g = oVar3;
        this.f28768f = null;
        this.f28769g = null;
        return oVar2;
    }

    public final o c() {
        this.f28766d = true;
        return new o(this.f28763a, this.f28764b, this.f28765c, true, false);
    }

    public o(byte[] bArr, int i7, int i9, boolean z3, boolean z7) {
        this.f28763a = bArr;
        this.f28764b = i7;
        this.f28765c = i9;
        this.f28766d = z3;
        this.f28767e = z7;
    }

    public final o a(int i7) {
        o oVarA;
        if (i7 > 0 && i7 <= this.f28765c - this.f28764b) {
            if (i7 >= 1024) {
                oVarA = c();
            } else {
                oVarA = p.a();
                System.arraycopy(this.f28763a, this.f28764b, oVarA.f28763a, 0, i7);
            }
            oVarA.f28765c = oVarA.f28764b + i7;
            this.f28764b += i7;
            this.f28769g.a(oVarA);
            return oVarA;
        }
        throw new IllegalArgumentException();
    }

    public final void a() {
        o oVar = this.f28769g;
        if (oVar != this) {
            if (oVar.f28767e) {
                int i7 = this.f28765c - this.f28764b;
                if (i7 > (8192 - oVar.f28765c) + (oVar.f28766d ? 0 : oVar.f28764b)) {
                    return;
                }
                a(oVar, i7);
                b();
                p.a(this);
                return;
            }
            return;
        }
        throw new IllegalStateException();
    }

    public final void a(o oVar, int i7) {
        if (oVar.f28767e) {
            int i9 = oVar.f28765c;
            int i10 = i9 + i7;
            if (i10 > 8192) {
                if (!oVar.f28766d) {
                    int i11 = oVar.f28764b;
                    if (i10 - i11 <= 8192) {
                        byte[] bArr = oVar.f28763a;
                        System.arraycopy(bArr, i11, bArr, 0, i9 - i11);
                        oVar.f28765c -= oVar.f28764b;
                        oVar.f28764b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f28763a, this.f28764b, oVar.f28763a, oVar.f28765c, i7);
            oVar.f28765c += i7;
            this.f28764b += i7;
            return;
        }
        throw new IllegalArgumentException();
    }
}
