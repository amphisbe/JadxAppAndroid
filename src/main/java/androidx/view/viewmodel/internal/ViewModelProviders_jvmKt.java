package androidx.view.viewmodel.internal;

import ba.InterfaceC0999d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\"*\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"", "T", "Lba/d;", "", "getCanonicalName", "(Lba/d;)Ljava/lang/String;", "canonicalName", "lifecycle-viewmodel_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ViewModelProviders_jvmKt {
    public static final <T> String getCanonicalName(InterfaceC0999d interfaceC0999d) {
        Intrinsics.checkNotNullParameter(interfaceC0999d, "<this>");
        return interfaceC0999d.getQualifiedName();
    }
}
