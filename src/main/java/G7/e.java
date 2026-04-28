package G7;

/* JADX INFO: loaded from: classes3.dex */
public enum e {
    HTML("html"),
    /* JADX INFO: Fake field, exist only in values array */
    NATIVE("native"),
    JAVASCRIPT("javascript");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3274a;

    e(String str) {
        this.f3274a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f3274a;
    }
}
