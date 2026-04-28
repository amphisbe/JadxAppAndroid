package I5;

import M.C0554b;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.formal.shortsky.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends C0554b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4051b;

    public /* synthetic */ i(Object obj, int i7) {
        this.f4050a = i7;
        this.f4051b = obj;
    }

    @Override // M.C0554b
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f4050a) {
            case 2:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) this.f4051b).f20279d);
                break;
            default:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }

    @Override // M.C0554b
    public final void onInitializeAccessibilityNodeInfo(View view, N.i iVar) {
        Object obj = this.f4051b;
        switch (this.f4050a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(view, iVar);
                boolean z3 = ((m) obj).j;
                AccessibilityNodeInfo accessibilityNodeInfo = iVar.f5843a;
                if (!z3) {
                    accessibilityNodeInfo.setDismissable(false);
                } else {
                    iVar.a(1048576);
                    accessibilityNodeInfo.setDismissable(true);
                }
                break;
            case 1:
                super.onInitializeAccessibilityNodeInfo(view, iVar);
                int i7 = MaterialButtonToggleGroup.k;
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                materialButtonToggleGroup.getClass();
                int i9 = -1;
                if (view instanceof MaterialButton) {
                    int i10 = 0;
                    int i11 = 0;
                    while (true) {
                        if (i10 < materialButtonToggleGroup.getChildCount()) {
                            if (materialButtonToggleGroup.getChildAt(i10) == view) {
                                i9 = i11;
                            } else {
                                if ((materialButtonToggleGroup.getChildAt(i10) instanceof MaterialButton) && materialButtonToggleGroup.c(i10)) {
                                    i11++;
                                }
                                i10++;
                            }
                        }
                    }
                }
                iVar.j(N.h.a(0, 1, i9, 1, ((MaterialButton) view).f20160l));
                break;
            case 2:
                super.onInitializeAccessibilityNodeInfo(view, iVar);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                boolean z7 = checkableImageButton.f20280e;
                AccessibilityNodeInfo accessibilityNodeInfo2 = iVar.f5843a;
                accessibilityNodeInfo2.setCheckable(z7);
                accessibilityNodeInfo2.setChecked(checkableImageButton.f20279d);
                break;
            case 3:
                super.onInitializeAccessibilityNodeInfo(view, iVar);
                iVar.f5843a.setCheckable(((NavigationMenuItemView) obj).f20291x);
                break;
            case 4:
                super.onInitializeAccessibilityNodeInfo(view, iVar);
                iVar.a(1048576);
                iVar.f5843a.setDismissable(true);
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(view, iVar);
                com.google.android.material.datepicker.l lVar = (com.google.android.material.datepicker.l) obj;
                iVar.f5843a.setHintText(lVar.f20230P.getVisibility() == 0 ? lVar.getString(R.string.mtrl_picker_toggle_to_year_selection) : lVar.getString(R.string.mtrl_picker_toggle_to_day_selection));
                break;
        }
    }

    @Override // M.C0554b
    public boolean performAccessibilityAction(View view, int i7, Bundle bundle) {
        switch (this.f4050a) {
            case 0:
                if (i7 == 1048576) {
                    m mVar = (m) this.f4051b;
                    if (mVar.j) {
                        mVar.cancel();
                    }
                }
                break;
            case 4:
                if (i7 == 1048576) {
                    ((b6.h) ((b6.f) this.f4051b)).a(3);
                }
                break;
        }
        return super.performAccessibilityAction(view, i7, bundle);
    }
}
