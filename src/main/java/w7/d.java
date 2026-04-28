package w7;

/* JADX INFO: loaded from: classes3.dex */
public enum d {
    /* JADX INFO: Fake field, exist only in values array */
    PREROLL("preroll"),
    /* JADX INFO: Fake field, exist only in values array */
    MIDROLL("midroll"),
    /* JADX INFO: Fake field, exist only in values array */
    POSTROLL("postroll"),
    STANDALONE("standalone");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38568a;

    d(String str) {
        this.f38568a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f38568a;
    }
}
