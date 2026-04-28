package M5;

import N.i;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import com.formal.shortsky.R;
import com.google.android.material.chip.Chip;
import g0.AbstractC3495b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends AbstractC3495b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Chip f5698n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Chip chip, Chip chip2) {
        super(chip2);
        this.f5698n = chip;
    }

    @Override // g0.AbstractC3495b
    public final void c(ArrayList arrayList) {
        boolean z3 = false;
        arrayList.add(0);
        Rect rect = Chip.f20175s;
        Chip chip = this.f5698n;
        if (chip.c()) {
            e eVar = chip.f20178a;
            if (eVar != null && eVar.f5717L) {
                z3 = true;
            }
            if (!z3 || chip.f20181d == null) {
                return;
            }
            arrayList.add(1);
        }
    }

    @Override // g0.AbstractC3495b
    public final void f(int i7, i iVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = iVar.f5843a;
        if (i7 != 1) {
            accessibilityNodeInfo.setContentDescription("");
            accessibilityNodeInfo.setBoundsInParent(Chip.f20175s);
            return;
        }
        Chip chip = this.f5698n;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            accessibilityNodeInfo.setContentDescription(chip.getContext().getString(R.string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
        }
        accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
        iVar.b(N.d.f5832e);
        accessibilityNodeInfo.setEnabled(chip.isEnabled());
    }
}
