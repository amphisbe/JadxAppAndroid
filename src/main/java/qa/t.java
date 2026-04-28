package qa;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Field f36433a;

    public t(Field member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.f36433a = member;
    }

    @Override // qa.v
    public final Member b() {
        return this.f36433a;
    }
}
