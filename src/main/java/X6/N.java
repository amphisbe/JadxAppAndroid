package X6;

import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y f8366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W9.a f8367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public F f8370e;

    public N() {
        Y timeProvider = Y.f8391a;
        M uuidGenerator = M.f8365a;
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(uuidGenerator, "uuidGenerator");
        this.f8366a = timeProvider;
        this.f8367b = uuidGenerator;
        this.f8368c = a();
        this.f8369d = -1;
    }

    public final String a() {
        String string = ((UUID) this.f8367b.invoke()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "uuidGenerator().toString()");
        String lowerCase = mb.u.a0(string, "-", "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }
}
