package Q7;

/* JADX INFO: loaded from: classes3.dex */
public enum d {
    DEFINED_BY_JAVASCRIPT("definedByJavaScript"),
    /* JADX INFO: Fake field, exist only in values array */
    HTML_DISPLAY("htmlDisplay"),
    NATIVE_DISPLAY("nativeDisplay"),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO("video"),
    /* JADX INFO: Fake field, exist only in values array */
    AUDIO("audio");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6728a;

    d(String str) {
        this.f6728a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f6728a;
    }
}
