package com.facebook.appevents;

import com.facebook.internal.L;
import java.io.ObjectStreamException;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19498b;

    public b(String str, String applicationId) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        this.f19497a = applicationId;
        this.f19498b = L.D(str) ? null : str;
    }

    private final Object writeReplace() throws ObjectStreamException {
        return new a(this.f19498b, this.f19497a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return L.a(bVar.f19498b, this.f19498b) && Intrinsics.areEqual(bVar.f19497a, this.f19497a);
    }

    public final int hashCode() {
        String str = this.f19498b;
        return (str == null ? 0 : str.hashCode()) ^ this.f19497a.hashCode();
    }
}
