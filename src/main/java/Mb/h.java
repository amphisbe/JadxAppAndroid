package mb;

import java.io.Serializable;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34549b;

    public h(String pattern, int i7) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        this.f34548a = pattern;
        this.f34549b = i7;
    }

    private final Object readResolve() {
        Pattern patternCompile = Pattern.compile(this.f34548a, this.f34549b);
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        return new j(patternCompile);
    }
}
