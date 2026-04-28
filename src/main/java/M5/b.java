package M5;

import R5.h;
import R5.i;
import android.graphics.Typeface;
import com.google.android.material.chip.Chip;
import y6.u0;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends u0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5697e;

    public /* synthetic */ b(Object obj, int i7) {
        this.f5696d = i7;
        this.f5697e = obj;
    }

    private final void O(int i7) {
    }

    @Override // y6.u0
    public final void A(Typeface typeface, boolean z3) {
        switch (this.f5696d) {
            case 0:
                Chip chip = (Chip) this.f5697e;
                e eVar = chip.f20178a;
                chip.setText(eVar.f5708D0 ? eVar.f5711F : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z3) {
                    i iVar = (i) this.f5697e;
                    iVar.f7040e = true;
                    h hVar = (h) iVar.f7041f.get();
                    if (hVar != null) {
                        hVar.a();
                    }
                    break;
                }
                break;
        }
    }

    @Override // y6.u0
    public final void z(int i7) {
        switch (this.f5696d) {
            case 0:
                break;
            default:
                i iVar = (i) this.f5697e;
                iVar.f7040e = true;
                h hVar = (h) iVar.f7041f.get();
                if (hVar != null) {
                    hVar.a();
                }
                break;
        }
    }
}
