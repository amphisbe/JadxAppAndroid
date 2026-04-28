package j2;

import android.webkit.MimeTypeMap;
import dc.A;
import dc.n;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes.dex */
public final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f33383a;

    public h(File file) {
        this.f33383a = file;
    }

    @Override // j2.g
    public final Object a(N9.d dVar) {
        String str = A.f31173b;
        File file = this.f33383a;
        g2.l lVar = new g2.l(B8.c.n(file), n.f31240a, null, null);
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        Intrinsics.checkNotNullParameter(file, "<this>");
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return new m(lVar, singleton.getMimeTypeFromExtension(u.k0('.', name, "")), 3);
    }
}
