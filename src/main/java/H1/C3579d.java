package h1;

import A0.u;
import R0.AbstractC0619b;
import R0.s;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;
import y0.C4655q;

/* JADX INFO: renamed from: h1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3579d extends AbstractC3585j {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public s f32547n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C3578c f32548o;

    @Override // h1.AbstractC3585j
    public final long b(u uVar) {
        byte[] bArr = uVar.f70c;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i7 = (bArr[2] & 255) >> 4;
        if (i7 == 6 || i7 == 7) {
            uVar.z(4);
            uVar.u();
        }
        int iR = AbstractC0619b.r(i7, uVar);
        uVar.y(0);
        return iR;
    }

    @Override // h1.AbstractC3585j
    public final boolean c(u uVar, long j, androidx.viewpager.widget.b bVar) {
        byte[] bArr = uVar.f70c;
        s sVar = this.f32547n;
        if (sVar == null) {
            s sVar2 = new s(bArr, 17);
            this.f32547n = sVar2;
            bVar.f10326b = sVar2.d(Arrays.copyOfRange(bArr, 9, uVar.f69b), null);
            return true;
        }
        byte b8 = bArr[0];
        if ((b8 & ByteCompanionObject.MAX_VALUE) != 3) {
            if (b8 != -1) {
                return true;
            }
            C3578c c3578c = this.f32548o;
            if (c3578c != null) {
                c3578c.f32543a = j;
                bVar.f10327c = c3578c;
            }
            ((C4655q) bVar.f10326b).getClass();
            return false;
        }
        qc.c cVarS = AbstractC0619b.s(uVar);
        s sVar3 = new s(sVar.f6880a, sVar.f6881b, sVar.f6882c, sVar.f6883d, sVar.f6884e, sVar.f6886g, sVar.f6887h, sVar.j, cVarS, sVar.f6889l);
        this.f32547n = sVar3;
        C3578c c3578c2 = new C3578c();
        c3578c2.f32545c = sVar3;
        c3578c2.f32546d = cVarS;
        c3578c2.f32543a = -1L;
        c3578c2.f32544b = -1L;
        this.f32548o = c3578c2;
        return true;
    }

    @Override // h1.AbstractC3585j
    public final void d(boolean z3) {
        super.d(z3);
        if (z3) {
            this.f32547n = null;
            this.f32548o = null;
        }
    }
}
