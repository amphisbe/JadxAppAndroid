package Ha;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends Fa.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f3858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f3859h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3860f;

    static {
        f fVar = new f(2, 0, 0);
        f3858g = fVar;
        int i7 = fVar.f3031c;
        int i9 = fVar.f3030b;
        f3859h = (i9 == 1 && i7 == 9) ? new f(2, 0, 0) : new f(i9, i7 + 1, 0);
        new f(new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int[] versionArray, boolean z3) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        Intrinsics.checkNotNullParameter(versionArray, "versionArray");
        this.f3860f = z3;
    }

    public final boolean b(f metadataVersionFromLanguageVersion) {
        Intrinsics.checkNotNullParameter(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        f fVar = f3858g;
        int i7 = this.f3030b;
        int i9 = this.f3031c;
        if (i7 == 2 && i9 == 0 && fVar.f3030b == 1 && fVar.f3031c == 8) {
            return true;
        }
        metadataVersionFromLanguageVersion.getClass();
        if (!this.f3860f) {
            fVar = f3859h;
        }
        fVar.getClass();
        int i10 = metadataVersionFromLanguageVersion.f3030b;
        int i11 = fVar.f3030b;
        if (i11 > i10 || (i11 >= i10 && fVar.f3031c > metadataVersionFromLanguageVersion.f3031c)) {
            metadataVersionFromLanguageVersion = fVar;
        }
        boolean z3 = false;
        if ((i7 == 1 && i9 == 0) || i7 == 0) {
            return false;
        }
        int i12 = metadataVersionFromLanguageVersion.f3030b;
        if (i7 > i12 || (i7 >= i12 && i9 > metadataVersionFromLanguageVersion.f3031c)) {
            z3 = true;
        }
        return !z3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(int... numbers) {
        this(numbers, false);
        Intrinsics.checkNotNullParameter(numbers, "numbers");
    }
}
