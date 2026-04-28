package C1;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f828a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f830c;

    public x(String str, boolean z3) {
        this.f829b = str;
        this.f830c = z3;
    }

    public String toString() {
        switch (this.f828a) {
            case 1:
                String str = this.f830c ? "Applink" : "Unclassified";
                String str2 = this.f829b;
                if (str2 == null) {
                    return str;
                }
                return str + '(' + ((Object) str2) + ')';
            default:
                return super.toString();
        }
    }

    public x(boolean z3, String str) {
        this.f830c = z3;
        this.f829b = str;
    }
}
