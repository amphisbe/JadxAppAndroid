package l2;

import java.io.File;
import p2.l;

/* JADX INFO: renamed from: l2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3840a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34119a;

    public C3840a(boolean z3) {
        this.f34119a = z3;
    }

    @Override // l2.b
    public final String a(Object obj, l lVar) {
        File file = (File) obj;
        if (!this.f34119a) {
            return file.getPath();
        }
        return file.getPath() + ':' + file.lastModified();
    }
}
