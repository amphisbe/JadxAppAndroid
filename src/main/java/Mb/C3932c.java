package mb;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3932c implements lb.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f34533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W9.p f34536d;

    public C3932c(CharSequence input, int i7, int i9, W9.p getNextMatch) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(getNextMatch, "getNextMatch");
        this.f34533a = input;
        this.f34534b = i7;
        this.f34535c = i9;
        this.f34536d = getNextMatch;
    }

    @Override // lb.i
    public final Iterator iterator() {
        return new C3931b(this);
    }
}
