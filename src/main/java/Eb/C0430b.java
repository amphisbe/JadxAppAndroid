package Eb;

/* JADX INFO: renamed from: Eb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0430b extends M {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2484b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0430b(Cb.g gVar, int i7) {
        super(gVar);
        this.f2484b = i7;
    }

    @Override // Cb.g
    public final String h() {
        switch (this.f2484b) {
            case 0:
                return "kotlin.Array";
            case 1:
                return "kotlin.collections.ArrayList";
            case 2:
                return "kotlin.collections.HashSet";
            default:
                return "kotlin.collections.LinkedHashSet";
        }
    }
}
