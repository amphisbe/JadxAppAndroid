package v7;

/* JADX INFO: loaded from: classes3.dex */
public enum d {
    DEFINED_BY_JAVASCRIPT("definedByJavaScript"),
    HTML_DISPLAY("htmlDisplay"),
    NATIVE_DISPLAY("nativeDisplay"),
    VIDEO("video"),
    /* JADX INFO: Fake field, exist only in values array */
    AUDIO("audio");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38318a;

    d(String str) {
        this.f38318a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f38318a;
    }
}
