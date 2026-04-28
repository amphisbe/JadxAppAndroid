package G1;

import com.applovin.impl.N;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3225b;

    public a(String query, int i7) {
        this.f3224a = i7;
        switch (i7) {
            case 1:
                this.f3225b = query;
                break;
            default:
                Intrinsics.checkNotNullParameter(query, "query");
                Intrinsics.checkNotNullParameter(query, "query");
                this.f3225b = query;
                break;
        }
    }

    @Override // G1.f
    public String d() {
        return this.f3225b;
    }

    @Override // G1.f
    public void e(e statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        Intrinsics.checkNotNullParameter(statement, "statement");
    }

    public String toString() {
        switch (this.f3224a) {
            case 1:
                return N.n(new StringBuilder("<"), this.f3225b, '>');
            default:
                return super.toString();
        }
    }
}
