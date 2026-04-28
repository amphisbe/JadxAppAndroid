package f2;

import J9.n;
import K9.t;
import Pb.F;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import g2.C3506b;
import j2.C3697a;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import k2.C3756i;
import kotlin.jvm.internal.Intrinsics;
import l2.C3840a;
import m2.C3909a;
import ob.AbstractC4133C;
import ob.M;
import ob.x0;
import ob.y0;
import p2.C4190b;
import p2.C4192d;
import p2.s;
import t2.C4436c;
import t2.InterfaceC4438e;
import tb.C4465c;
import tb.r;
import u2.l;
import vb.C4545e;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4190b f31767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f31768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f31769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4465c f31770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a2.f f31771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3428b f31772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f31773h;

    public k(Context context, C4190b c4190b, n nVar, n nVar2, n nVar3, C3428b c3428b, u2.j jVar) {
        int i7 = 3;
        int i9 = 5;
        int i10 = 0;
        this.f31766a = context;
        this.f31767b = c4190b;
        this.f31768c = nVar;
        this.f31769d = nVar2;
        y0 y0VarE = AbstractC4133C.e();
        C4545e c4545e = M.f35587a;
        this.f31770e = AbstractC4133C.b(com.facebook.appevents.i.s(y0VarE, r.f37683a.l()).plus(new j(this)));
        l lVar = new l(this, context, jVar.f37771b);
        a2.f fVar = new a2.f(this, lVar);
        this.f31771f = fVar;
        A5.e eVar = new A5.e(c3428b);
        eVar.b(new C3909a(2), F.class);
        eVar.b(new C3909a(i9), String.class);
        eVar.b(new C3909a(1), Uri.class);
        eVar.b(new C3909a(4), Uri.class);
        eVar.b(new C3909a(i7), Integer.class);
        eVar.b(new C3909a(i10), byte[].class);
        l2.c cVar = new l2.c();
        ArrayList arrayList = (ArrayList) eVar.f192d;
        arrayList.add(new J9.j(cVar, Uri.class));
        arrayList.add(new J9.j(new C3840a(jVar.f37770a), File.class));
        eVar.a(new j2.i(nVar3, nVar2, jVar.f37772c), Uri.class);
        eVar.a(new C3697a(i9), File.class);
        eVar.a(new C3697a(i10), Uri.class);
        eVar.a(new C3697a(i7), Uri.class);
        eVar.a(new C3697a(6), Uri.class);
        eVar.a(new C3697a(4), Drawable.class);
        eVar.a(new C3697a(1), Bitmap.class);
        eVar.a(new C3697a(2), ByteBuffer.class);
        C3506b c3506b = new C3506b(jVar.f37773d, jVar.f37774e);
        ArrayList arrayList2 = (ArrayList) eVar.f194f;
        arrayList2.add(c3506b);
        List listT = U8.b.T((ArrayList) eVar.f190b);
        this.f31772g = new C3428b(listT, U8.b.T((ArrayList) eVar.f191c), U8.b.T(arrayList), U8.b.T((ArrayList) eVar.f193e), U8.b.T(arrayList2));
        this.f31773h = t.R0(listT, new C3756i(this, fVar));
        new AtomicBoolean(false);
        context.registerComponentCallbacks(lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e3 A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:52:0x013f, B:54:0x0146, B:57:0x0158, B:62:0x0175, B:58:0x015c, B:60:0x0169, B:61:0x016f, B:63:0x017b, B:65:0x017f, B:49:0x0116, B:37:0x00d9, B:39:0x00e3, B:40:0x00e6, B:42:0x00f4, B:45:0x00fb, B:32:0x00bc, B:34:0x00c2, B:67:0x018e, B:68:0x0195), top: B:80:0x00bc }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f4 A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:52:0x013f, B:54:0x0146, B:57:0x0158, B:62:0x0175, B:58:0x015c, B:60:0x0169, B:61:0x016f, B:63:0x017b, B:65:0x017f, B:49:0x0116, B:37:0x00d9, B:39:0x00e3, B:40:0x00e6, B:42:0x00f4, B:45:0x00fb, B:32:0x00bc, B:34:0x00c2, B:67:0x018e, B:68:0x0195), top: B:80:0x00bc }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0146 A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:52:0x013f, B:54:0x0146, B:57:0x0158, B:62:0x0175, B:58:0x015c, B:60:0x0169, B:61:0x016f, B:63:0x017b, B:65:0x017f, B:49:0x0116, B:37:0x00d9, B:39:0x00e3, B:40:0x00e6, B:42:0x00f4, B:45:0x00fb, B:32:0x00bc, B:34:0x00c2, B:67:0x018e, B:68:0x0195), top: B:80:0x00bc }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017b A[Catch: all -> 0x00f8, TryCatch #1 {all -> 0x00f8, blocks: (B:52:0x013f, B:54:0x0146, B:57:0x0158, B:62:0x0175, B:58:0x015c, B:60:0x0169, B:61:0x016f, B:63:0x017b, B:65:0x017f, B:49:0x0116, B:37:0x00d9, B:39:0x00e3, B:40:0x00e6, B:42:0x00f4, B:45:0x00fb, B:32:0x00bc, B:34:0x00c2, B:67:0x018e, B:68:0x0195), top: B:80:0x00bc }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019a A[Catch: all -> 0x01aa, TryCatch #2 {all -> 0x01aa, blocks: (B:69:0x0196, B:71:0x019a, B:75:0x01ac, B:76:0x01b4), top: B:81:0x0196 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ac A[Catch: all -> 0x01aa, TryCatch #2 {all -> 0x01aa, blocks: (B:69:0x0196, B:71:0x019a, B:75:0x01ac, B:76:0x01b4), top: B:81:0x0196 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v9, types: [f2.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v6, types: [f2.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v7, types: [p2.h] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v5, types: [p2.n] */
    /* JADX WARN: Type inference failed for: r4v6, types: [p2.n] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(f2.k r21, p2.h r22, P9.c r23) {
        /*
            Method dump skipped, instruction units count: 441
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.k.a(f2.k, p2.h, P9.c):java.lang.Object");
    }

    public static void c(C4192d c4192d, r2.b bVar, C3429c c3429c) {
        p2.h hVar = c4192d.f35844b;
        boolean z3 = bVar instanceof r2.a;
        Drawable drawable = c4192d.f35843a;
        if (z3) {
            InterfaceC4438e interfaceC4438eA = hVar.f35874g.a((r2.a) bVar, c4192d);
            if (interfaceC4438eA instanceof C4436c) {
                ((r2.a) bVar).f(drawable);
            } else {
                c3429c.getClass();
                interfaceC4438eA.a();
            }
        } else if (bVar != null) {
            bVar.e(drawable);
        }
        c3429c.getClass();
        if (hVar.f35871d != null) {
            y2.g.b("onError: " + c4192d);
        }
    }

    public final p2.j b(p2.h hVar) {
        AbstractC4133C.g(this.f31770e, new C3433g(this, hVar, null));
        r2.b bVar = hVar.f35870c;
        if (!(bVar instanceof r2.a)) {
            return new p2.j(1);
        }
        s sVarC = u2.g.c(((r2.a) bVar).f36874b);
        synchronized (sVarC) {
            p2.j jVar = sVarC.f35925b;
            if (jVar != null && Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper()) && sVarC.f35928e) {
                sVarC.f35928e = false;
                return jVar;
            }
            x0 x0Var = sVarC.f35926c;
            if (x0Var != null) {
                x0Var.a(null);
            }
            sVarC.f35926c = null;
            p2.j jVar2 = new p2.j(sVarC.f35924a);
            sVarC.f35925b = jVar2;
            return jVar2;
        }
    }
}
