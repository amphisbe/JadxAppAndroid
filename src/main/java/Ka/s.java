package Ka;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends u {
    public s() {
        super("HTML", 1);
    }

    @Override // Ka.u
    public final String a(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return mb.u.a0(mb.u.a0(string, "<", "&lt;"), ">", "&gt;");
    }
}
