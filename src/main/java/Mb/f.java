package mb;

import K9.J;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matcher f34542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f34543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public J f34544c;

    public f(Matcher matcher, CharSequence input) {
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        Intrinsics.checkNotNullParameter(input, "input");
        this.f34542a = matcher;
        this.f34543b = input;
    }

    public final List a() {
        if (this.f34544c == null) {
            this.f34544c = new J(this);
        }
        J j = this.f34544c;
        Intrinsics.checkNotNull(j);
        return j;
    }
}
