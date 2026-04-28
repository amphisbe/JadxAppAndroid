package bb;

import com.facebook.appevents.n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f11861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f11862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f11863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f11864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f11865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ h[] f11866g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11867a;

    static {
        h hVar = new h("CAPTURED_TYPE_SCOPE", 0, "No member resolution should be done on captured type, it used only during constraint system resolution");
        f11861b = hVar;
        h hVar2 = new h("INTEGER_LITERAL_TYPE_SCOPE", 1, "Scope for integer literal type (%s)");
        f11862c = hVar2;
        h hVar3 = new h("ERASED_RECEIVER_TYPE_SCOPE", 2, "Error scope for erased receiver type");
        h hVar4 = new h("SCOPE_FOR_ABBREVIATION_TYPE", 3, "Scope for abbreviation %s");
        f11863d = hVar4;
        h hVar5 = new h("STUB_TYPE_SCOPE", 4, "Scope for stub type %s");
        h hVar6 = new h("NON_CLASSIFIER_SUPER_TYPE_SCOPE", 5, "A scope for common supertype which is not a normal classifier");
        h hVar7 = new h("ERROR_TYPE_SCOPE", 6, "Scope for error type %s");
        f11864e = hVar7;
        h hVar8 = new h("UNSUPPORTED_TYPE_SCOPE", 7, "Scope for unsupported type %s");
        h hVar9 = new h("SCOPE_FOR_ERROR_CLASS", 8, "Error scope for class %s with arguments: %s");
        f11865f = hVar9;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9, new h("SCOPE_FOR_ERROR_RESOLUTION_CANDIDATE", 9, "Error resolution candidate for call %s")};
        f11866g = hVarArr;
        n.m(hVarArr);
    }

    public h(String str, int i7, String str2) {
        this.f11867a = str2;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f11866g.clone();
    }
}
