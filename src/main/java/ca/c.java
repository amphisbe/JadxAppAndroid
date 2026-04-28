package Ca;

import A4.i;
import B.L;
import Ba.m;
import R1.q;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends L {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f1047c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(m mVar, int i7) {
        super(1);
        this.f1046b = i7;
        this.f1047c = mVar;
    }

    @Override // B.L
    public final void C0(String[] strArr) {
        switch (this.f1046b) {
            case 0:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1.visitEnd must not be null");
                }
                ((e) ((i) this.f1047c).f153b).f1054d = strArr;
                return;
            case 1:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2.visitEnd must not be null");
                }
                ((e) ((i) this.f1047c).f153b).f1055e = strArr;
                return;
            default:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1.visitEnd must not be null");
                }
                ((e) ((q) this.f1047c).f6940b).f1058h = strArr;
                return;
        }
    }
}
