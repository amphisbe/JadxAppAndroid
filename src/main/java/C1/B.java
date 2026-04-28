package C1;

import androidx.arch.core.executor.ArchTaskExecutor;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class B extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f729b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(String[] strArr, C c5) {
        super(strArr);
        this.f729b = c5;
    }

    @Override // C1.m
    public final void a(Set tables) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        ArchTaskExecutor.getInstance().executeOnMainThread(this.f729b.f738i);
    }
}
