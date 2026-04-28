package Gb;

import Eb.C0450w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0450w f3428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3429b;

    public j(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f3428a = new C0450w(descriptor, new i(2, this, j.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0));
    }
}
