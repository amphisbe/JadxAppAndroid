package Tb;

import Pb.AbstractC0616y;
import Pb.C0593a;
import Pb.F;
import Pb.c0;
import Wb.C0634a;
import Wb.D;
import Wb.EnumC0635b;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f7634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0593a f7635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f7636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC0616y f7637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o f7638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p f7639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7642i;
    public c0 j;

    public f(m connectionPool, C0593a address, j call, AbstractC0616y eventListener) {
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.f7634a = connectionPool;
        this.f7635b = address;
        this.f7636c = call;
        this.f7637d = eventListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x02ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Tb.l a(int r16, int r17, int r18, boolean r19, boolean r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 930
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Tb.f.a(int, int, int, boolean, boolean):Tb.l");
    }

    public final boolean b(F url) {
        Intrinsics.checkNotNullParameter(url, "url");
        F f5 = this.f7635b.f6555h;
        return url.f6417e == f5.f6417e && Intrinsics.areEqual(url.f6416d, f5.f6416d);
    }

    public final void c(IOException e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        this.j = null;
        if ((e2 instanceof D) && ((D) e2).f8142a == EnumC0635b.REFUSED_STREAM) {
            this.f7640g++;
        } else if (e2 instanceof C0634a) {
            this.f7641h++;
        } else {
            this.f7642i++;
        }
    }
}
