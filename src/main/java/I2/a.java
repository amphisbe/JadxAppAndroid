package I2;

import A4.i;
import B2.g;
import B2.h;
import H2.f;
import H2.n;
import H2.o;
import H2.p;
import H2.q;
import com.bumptech.glide.load.data.k;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class a implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f3894b = g.a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f3895a;

    public a(i iVar) {
        this.f3895a = iVar;
    }

    @Override // H2.q
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        return true;
    }

    @Override // H2.q
    public final p b(Object obj, int i7, int i9, h hVar) {
        f fVar = (f) obj;
        i iVar = this.f3895a;
        if (iVar != null) {
            o oVarA = o.a(fVar);
            n nVar = (n) iVar.f153b;
            Object objA = nVar.a(oVarA);
            ArrayDeque arrayDeque = o.f3764b;
            synchronized (arrayDeque) {
                arrayDeque.offer(oVarA);
            }
            f fVar2 = (f) objA;
            if (fVar2 == null) {
                nVar.d(o.a(fVar), fVar);
            } else {
                fVar = fVar2;
            }
        }
        return new p(fVar, new k(fVar, ((Integer) hVar.c(f3894b)).intValue()));
    }
}
