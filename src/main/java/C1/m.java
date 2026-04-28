package C1;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f773a;

    public m(String[] tables) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        this.f773a = tables;
    }

    public abstract void a(Set set);
}
