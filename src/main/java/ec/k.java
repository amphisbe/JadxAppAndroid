package ec;

import J9.A;
import W9.p;
import dc.D;
import java.io.IOException;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends Lambda implements p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D f31672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f31673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f31674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f31675h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(D d9, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3) {
        super(2);
        this.f31672e = d9;
        this.f31673f = objectRef;
        this.f31674g = objectRef2;
        this.f31675h = objectRef3;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r12v12, types: [T, java.lang.Long] */
    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) throws IOException {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        if (iIntValue == 21589) {
            if (jLongValue < 1) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            D d9 = this.f31672e;
            byte b8 = d9.readByte();
            boolean z3 = (b8 & 1) == 1;
            boolean z7 = (b8 & 2) == 2;
            boolean z10 = (b8 & 4) == 4;
            long j = z3 ? 5L : 1L;
            if (z7) {
                j += 4;
            }
            if (z10) {
                j += 4;
            }
            if (jLongValue < j) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            if (z3) {
                this.f31673f.element = Long.valueOf(((long) d9.l()) * 1000);
            }
            if (z7) {
                this.f31674g.element = Long.valueOf(((long) d9.l()) * 1000);
            }
            if (z10) {
                this.f31675h.element = Long.valueOf(((long) d9.l()) * 1000);
            }
        }
        return A.f4453a;
    }
}
