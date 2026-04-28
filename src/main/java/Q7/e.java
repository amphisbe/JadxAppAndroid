package Q7;

/* JADX INFO: loaded from: classes3.dex */
public enum e {
    DEFINED_BY_JAVASCRIPT("definedByJavaScript"),
    /* JADX INFO: Fake field, exist only in values array */
    UNSPECIFIED("unspecified"),
    /* JADX INFO: Fake field, exist only in values array */
    LOADED("loaded"),
    BEGIN_TO_RENDER("beginToRender"),
    /* JADX INFO: Fake field, exist only in values array */
    ONE_PIXEL("onePixel"),
    /* JADX INFO: Fake field, exist only in values array */
    VIEWABLE("viewable"),
    /* JADX INFO: Fake field, exist only in values array */
    AUDIBLE("audible"),
    /* JADX INFO: Fake field, exist only in values array */
    OTHER("other");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6732a;

    e(String str) {
        this.f6732a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f6732a;
    }
}
