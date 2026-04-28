package Ca;

import B.L;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends L {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ V6.c f1049c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(V6.c cVar, int i7) {
        super(1);
        this.f1048b = i7;
        this.f1049c = cVar;
    }

    @Override // B.L
    public final void C0(String[] strArr) {
        switch (this.f1048b) {
            case 0:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1.visitEnd must not be null");
                }
                ((e) this.f1049c.f7952b).f1054d = strArr;
                return;
            default:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2.visitEnd must not be null");
                }
                ((e) this.f1049c.f7952b).f1055e = strArr;
                return;
        }
    }
}
