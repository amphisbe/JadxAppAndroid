package androidx.view.viewmodel.internal;

import N9.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ob.C4148g0;
import ob.InterfaceC4131A;
import ob.InterfaceC4150h0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/viewmodel/internal/CloseableCoroutineScope;", "Ljava/lang/AutoCloseable;", "Lob/A;", "LN9/i;", "coroutineContext", "<init>", "(LN9/i;)V", "coroutineScope", "(Lob/A;)V", "LJ9/A;", "close", "()V", "LN9/i;", "getCoroutineContext", "()LN9/i;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CloseableCoroutineScope implements AutoCloseable, InterfaceC4131A {
    private final i coroutineContext;

    public CloseableCoroutineScope(i coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.coroutineContext = coroutineContext;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        InterfaceC4150h0 interfaceC4150h0 = (InterfaceC4150h0) getCoroutineContext().get(C4148g0.f35625a);
        if (interfaceC4150h0 != null) {
            interfaceC4150h0.a(null);
        }
    }

    @Override // ob.InterfaceC4131A
    public i getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CloseableCoroutineScope(InterfaceC4131A coroutineScope) {
        this(coroutineScope.getCoroutineContext());
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
    }
}
