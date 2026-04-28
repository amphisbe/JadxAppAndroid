package G7;

/* JADX INFO: loaded from: classes3.dex */
public enum g {
    DEFINED_BY_JAVASCRIPT("definedByJavaScript"),
    UNSPECIFIED("unspecified"),
    LOADED("loaded"),
    BEGIN_TO_RENDER("beginToRender"),
    ONE_PIXEL("onePixel"),
    VIEWABLE("viewable"),
    AUDIBLE("audible"),
    OTHER("other");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3290a;

    g(String str) {
        this.f3290a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f3290a;
    }
}
