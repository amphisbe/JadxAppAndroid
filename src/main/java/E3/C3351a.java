package e3;

import b7.InterfaceC0981b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Le3/a;", "", "Le3/b;", "a", "Le3/b;", "getLog", "()Le3/b;", "log", "com.github.ChuckerTeam.Chucker.library"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class C3351a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @InterfaceC0981b("log")
    private final C3352b log;

    public C3351a(List transactions, f3.b creator) {
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        Intrinsics.checkNotNullParameter(creator, "creator");
        C3352b log = new C3352b(transactions, creator);
        Intrinsics.checkNotNullParameter(log, "log");
        this.log = log;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3351a) && Intrinsics.areEqual(this.log, ((C3351a) obj).log);
    }

    public final int hashCode() {
        return this.log.hashCode();
    }

    public final String toString() {
        return "Har(log=" + this.log + ")";
    }
}
