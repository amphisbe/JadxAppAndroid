package h2;

import K9.C0525i;
import K9.q;
import com.mbridge.msdk.MBridgeConstans;
import dc.A;
import dc.C3342m;
import dc.H;
import dc.J;
import dc.n;
import dc.u;
import dc.v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: h2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3590d extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f32600b;

    public C3590d(v delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f32600b = delegate;
    }

    public static void k(A path, String functionName, String parameterName) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        Intrinsics.checkNotNullParameter(parameterName, "parameterName");
    }

    @Override // dc.n
    public final void a(A path) {
        Intrinsics.checkNotNullParameter(path, "path");
        k(path, "delete", MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        this.f32600b.a(path);
    }

    @Override // dc.n
    public final List d(A dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        k(dir, "list", "dir");
        List<A> listD = this.f32600b.d(dir);
        ArrayList arrayList = new ArrayList();
        for (A path : listD) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter("list", "functionName");
            arrayList.add(path);
        }
        q.m0(arrayList);
        return arrayList;
    }

    @Override // dc.n
    public final C3342m f(A path) {
        Intrinsics.checkNotNullParameter(path, "path");
        k(path, "metadataOrNull", MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        C3342m c3342mF = this.f32600b.f(path);
        if (c3342mF == null) {
            return null;
        }
        A path2 = (A) c3342mF.f31234d;
        if (path2 == null) {
            return c3342mF;
        }
        Intrinsics.checkNotNullParameter(path2, "path");
        Intrinsics.checkNotNullParameter("metadataOrNull", "functionName");
        Map extras = (Map) c3342mF.f31239i;
        Intrinsics.checkNotNullParameter(extras, "extras");
        return new C3342m(c3342mF.f31232b, c3342mF.f31233c, path2, (Long) c3342mF.f31235e, (Long) c3342mF.f31236f, (Long) c3342mF.f31237g, (Long) c3342mF.f31238h, extras);
    }

    @Override // dc.n
    public final u g(A file) {
        Intrinsics.checkNotNullParameter(file, "file");
        k(file, "openReadOnly", "file");
        return this.f32600b.g(file);
    }

    @Override // dc.n
    public final H h(A file) throws IOException {
        C3342m c3342mF;
        A dir = file.b();
        if (dir != null) {
            Intrinsics.checkNotNullParameter(dir, "dir");
            Intrinsics.checkNotNullParameter(dir, "dir");
            Intrinsics.checkNotNullParameter(this, "<this>");
            Intrinsics.checkNotNullParameter(dir, "dir");
            C0525i<A> c0525i = new C0525i();
            while (dir != null && !c(dir)) {
                c0525i.addFirst(dir);
                dir = dir.b();
            }
            for (A dir2 : c0525i) {
                Intrinsics.checkNotNullParameter(dir2, "dir");
                Intrinsics.checkNotNullParameter(dir2, "dir");
                k(dir2, "createDirectory", "dir");
                v vVar = this.f32600b;
                vVar.getClass();
                Intrinsics.checkNotNullParameter(dir2, "dir");
                if (!dir2.e().mkdir() && ((c3342mF = vVar.f(dir2)) == null || !c3342mF.f31233c)) {
                    throw new IOException("failed to create directory: " + dir2);
                }
            }
        }
        Intrinsics.checkNotNullParameter(file, "file");
        k(file, "sink", "file");
        return this.f32600b.h(file);
    }

    @Override // dc.n
    public final J i(A file) {
        Intrinsics.checkNotNullParameter(file, "file");
        k(file, "source", "file");
        return this.f32600b.i(file);
    }

    public final void j(A source, A target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        k(source, "atomicMove", "source");
        k(target, "atomicMove", "target");
        this.f32600b.j(source, target);
    }

    public final String toString() {
        return Reflection.getOrCreateKotlinClass(C3590d.class).getSimpleName() + '(' + this.f32600b + ')';
    }
}
