package y0;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N0.b[] f39042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f39043b;

    public a0(N0.b... bVarArr) {
        this.f39042a = bVarArr;
        int length = bVarArr.length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a0.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f39042a, ((a0) obj).f39042a);
    }

    public final int hashCode() {
        if (this.f39043b == 0) {
            this.f39043b = TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + Arrays.hashCode(this.f39042a);
        }
        return this.f39043b;
    }
}
