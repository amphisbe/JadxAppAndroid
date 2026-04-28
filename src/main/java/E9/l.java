package E9;

import Za.AbstractC0685y;
import a5.AbstractC0702b;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2405b;

    public /* synthetic */ l(Object obj, int i7) {
        this.f2404a = i7;
        this.f2405b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b8;
        byte b10;
        switch (this.f2404a) {
            case 0:
                int i7 = ((m) obj).f2410e;
                int i9 = ((m) obj2).f2410e;
                do {
                    byte[] bArr = ((n) this.f2405b).f2411a.f2375a;
                    b8 = bArr[i7];
                    b10 = bArr[i9];
                    if (b8 != 0) {
                        i7++;
                        i9++;
                    }
                    return b8 - b10;
                } while (b8 == b10);
                return b8 - b10;
            case 1:
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                int iCompareTo = Boolean.valueOf(materialButton.f20160l).compareTo(Boolean.valueOf(materialButton2.f20160l));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                if (iCompareTo2 != 0) {
                    return iCompareTo2;
                }
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.f2405b;
                return Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton2)));
            default:
                AbstractC0685y abstractC0685y = (AbstractC0685y) obj;
                Intrinsics.checkNotNull(abstractC0685y);
                W9.l lVar = (W9.l) this.f2405b;
                String string = lVar.invoke(abstractC0685y).toString();
                AbstractC0685y abstractC0685y2 = (AbstractC0685y) obj2;
                Intrinsics.checkNotNull(abstractC0685y2);
                return AbstractC0702b.i(string, lVar.invoke(abstractC0685y2).toString());
        }
    }
}
