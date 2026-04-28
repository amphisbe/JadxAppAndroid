package Eb;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import n3.C4015c;

/* JADX INFO: renamed from: Eb.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0444p extends ClassValue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4015c f2531a;

    public C0444p(C4015c c4015c) {
        this.f2531a = c4015c;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [W9.l, kotlin.jvm.internal.Lambda] */
    @Override // java.lang.ClassValue
    public final Object computeValue(Class type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new C0438j((Ab.c) ((Lambda) this.f2531a.f34895b).invoke(com.bumptech.glide.d.B(type)));
    }
}
