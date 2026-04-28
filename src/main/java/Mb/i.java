package mb;

import java.util.regex.Matcher;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i extends FunctionReferenceImpl implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f34550a = new i(1, e.class, "next", "next()Lkotlin/text/MatchResult;", 0);

    @Override // W9.l
    public final Object invoke(Object obj) {
        e p02 = (e) obj;
        Intrinsics.checkNotNullParameter(p02, "p0");
        f fVar = (f) p02;
        Matcher matcher = fVar.f34542a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = fVar.f34543b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        Intrinsics.checkNotNullExpressionValue(matcher2, "matcher(...)");
        if (matcher2.find(iEnd)) {
            return new f(matcher2, charSequence);
        }
        return null;
    }
}
