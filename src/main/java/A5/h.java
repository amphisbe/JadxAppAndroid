package A5;

import com.google.android.flexbox.FlexboxLayoutManager;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f208d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FlexboxLayoutManager f212h;

    public h(FlexboxLayoutManager flexboxLayoutManager) {
        this.f212h = flexboxLayoutManager;
    }

    public static void a(h hVar) {
        FlexboxLayoutManager flexboxLayoutManager = hVar.f212h;
        if (flexboxLayoutManager.j() || !flexboxLayoutManager.f20010e) {
            hVar.f207c = hVar.f209e ? flexboxLayoutManager.f20016m.getEndAfterPadding() : flexboxLayoutManager.f20016m.getStartAfterPadding();
        } else {
            hVar.f207c = hVar.f209e ? flexboxLayoutManager.f20016m.getEndAfterPadding() : flexboxLayoutManager.getWidth() - flexboxLayoutManager.f20016m.getStartAfterPadding();
        }
    }

    public static void b(h hVar) {
        hVar.f205a = -1;
        hVar.f206b = -1;
        hVar.f207c = Integer.MIN_VALUE;
        hVar.f210f = false;
        hVar.f211g = false;
        FlexboxLayoutManager flexboxLayoutManager = hVar.f212h;
        if (flexboxLayoutManager.j()) {
            int i7 = flexboxLayoutManager.f20007b;
            if (i7 == 0) {
                hVar.f209e = flexboxLayoutManager.f20006a == 1;
                return;
            } else {
                hVar.f209e = i7 == 2;
                return;
            }
        }
        int i9 = flexboxLayoutManager.f20007b;
        if (i9 == 0) {
            hVar.f209e = flexboxLayoutManager.f20006a == 3;
        } else {
            hVar.f209e = i9 == 2;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AnchorInfo{mPosition=");
        sb2.append(this.f205a);
        sb2.append(", mFlexLinePosition=");
        sb2.append(this.f206b);
        sb2.append(", mCoordinate=");
        sb2.append(this.f207c);
        sb2.append(", mPerpendicularCoordinate=");
        sb2.append(this.f208d);
        sb2.append(", mLayoutFromEnd=");
        sb2.append(this.f209e);
        sb2.append(", mValid=");
        sb2.append(this.f210f);
        sb2.append(", mAssignedFromSavedState=");
        return Z1.a.o(sb2, this.f211g, '}');
    }
}
