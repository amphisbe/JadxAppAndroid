package gb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gb.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3542f extends AbstractC3543g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C3542f f32415b = new C3542f(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3542f f32416c = new C3542f(true);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3542f(String error) {
        super(false);
        Intrinsics.checkNotNullParameter(error, "error");
    }
}
