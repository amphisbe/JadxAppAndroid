package G7;

/* JADX INFO: loaded from: classes3.dex */
public enum f {
    DEFINED_BY_JAVASCRIPT("definedByJavaScript"),
    HTML_DISPLAY("htmlDisplay"),
    NATIVE_DISPLAY("nativeDisplay"),
    VIDEO("video"),
    AUDIO("audio");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3281a;

    f(String str) {
        this.f3281a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f3281a;
    }
}
