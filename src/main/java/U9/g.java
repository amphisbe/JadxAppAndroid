package U9;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f7862a;

    public g(File root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.f7862a = root;
    }

    public abstract File a();
}
