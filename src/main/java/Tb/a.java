package Tb;

import Pb.G;
import Pb.H;
import Pb.N;
import Pb.X;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7611a = new a();

    @Override // Pb.H
    public final X intercept(G chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Ub.g chain2 = (Ub.g) chain;
        j jVar = chain2.f7887a;
        jVar.getClass();
        Intrinsics.checkNotNullParameter(chain2, "chain");
        synchronized (jVar) {
            try {
                if (!jVar.f7659n) {
                    throw new IllegalStateException("released");
                }
                if (jVar.f7658m) {
                    throw new IllegalStateException("Check failed.");
                }
                if (jVar.f7657l) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        f fVar = jVar.f7655h;
        Intrinsics.checkNotNull(fVar);
        N client = jVar.f7648a;
        fVar.getClass();
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(chain2, "chain");
        try {
            int i7 = chain2.f7892f;
            int i9 = chain2.f7893g;
            int i10 = chain2.f7894h;
            client.getClass();
            e eVar = new e(jVar, jVar.f7651d, fVar, fVar.a(i7, i9, i10, client.f6472f, !Intrinsics.areEqual(chain2.f7891e.f6505b, "GET")).j(client, chain2));
            jVar.k = eVar;
            jVar.f7661p = eVar;
            synchronized (jVar) {
                jVar.f7657l = true;
                jVar.f7658m = true;
            }
            if (jVar.f7660o) {
                throw new IOException("Canceled");
            }
            return Ub.g.a(chain2, 0, eVar, null, 61).b(chain2.f7891e);
        } catch (n e2) {
            fVar.c(e2.f7683b);
            throw e2;
        } catch (IOException e10) {
            fVar.c(e10);
            throw new n(e10);
        }
    }
}
