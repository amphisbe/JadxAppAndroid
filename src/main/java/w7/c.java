package w7;

import com.vungle.ads.internal.Constants;

/* JADX INFO: loaded from: classes3.dex */
public enum c {
    /* JADX INFO: Fake field, exist only in values array */
    MINIMIZED("minimized"),
    /* JADX INFO: Fake field, exist only in values array */
    COLLAPSED("collapsed"),
    NORMAL("normal"),
    /* JADX INFO: Fake field, exist only in values array */
    EXPANDED("expanded"),
    FULLSCREEN(Constants.TEMPLATE_TYPE_FULLSCREEN);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38565a;

    c(String str) {
        this.f38565a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f38565a;
    }
}
