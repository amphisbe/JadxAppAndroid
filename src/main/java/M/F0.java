package M;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class F0 extends E0 {
    public F0(L0 l0, WindowInsets windowInsets) {
        super(l0, windowInsets);
    }

    @Override // M.J0
    public L0 a() {
        return L0.h(null, this.f5462c.consumeDisplayCutout());
    }

    @Override // M.D0, M.J0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F0)) {
            return false;
        }
        F0 f02 = (F0) obj;
        return Objects.equals(this.f5462c, f02.f5462c) && Objects.equals(this.f5466g, f02.f5466g);
    }

    @Override // M.J0
    public C0568i f() {
        DisplayCutout displayCutout = this.f5462c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C0568i(displayCutout);
    }

    @Override // M.J0
    public int hashCode() {
        return this.f5462c.hashCode();
    }

    public F0(L0 l0, F0 f02) {
        super(l0, f02);
    }
}
