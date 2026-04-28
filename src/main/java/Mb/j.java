package mb;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pattern f34551a;

    public j(Pattern nativePattern) {
        Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
        this.f34551a = nativePattern;
    }

    private final Object writeReplace() {
        Pattern pattern = this.f34551a;
        String strPattern = pattern.pattern();
        Intrinsics.checkNotNullExpressionValue(strPattern, "pattern(...)");
        return new h(strPattern, pattern.flags());
    }

    public final U9.h a(final CharSequence input, final int i7) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (i7 < 0 || i7 > input.length()) {
            StringBuilder sbQ = AbstractC3879d.q(i7, "Start index out of bounds: ", ", input length: ");
            sbQ.append(input.length());
            throw new IndexOutOfBoundsException(sbQ.toString());
        }
        W9.a seedFunction = new W9.a() { // from class: mb.g
            @Override // W9.a
            public final Object invoke() {
                j jVar = this.f34545a;
                jVar.getClass();
                CharSequence input2 = input;
                Intrinsics.checkNotNullParameter(input2, "input");
                Matcher matcher = jVar.f34551a.matcher(input2);
                Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
                if (matcher.find(i7)) {
                    return new f(matcher, input2);
                }
                return null;
            }
        };
        i nextFunction = i.f34550a;
        Intrinsics.checkNotNullParameter(seedFunction, "seedFunction");
        Intrinsics.checkNotNullParameter(nextFunction, "nextFunction");
        return new U9.h(seedFunction, nextFunction);
    }

    public final boolean b(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return this.f34551a.matcher(input).matches();
    }

    public final String toString() {
        String string = this.f34551a.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j(String pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
