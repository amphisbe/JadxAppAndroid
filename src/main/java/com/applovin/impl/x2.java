package com.applovin.impl;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import com.applovin.impl.j2;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.v2;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class x2 extends k2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v2 f16254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f16255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f16256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f16257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f16258i;
    private final List j;
    private SpannedString k;

    public enum a {
        INTEGRATIONS,
        PERMISSIONS,
        CONFIGURATION,
        DEPENDENCIES,
        TEST_ADS,
        COUNT
    }

    public x2(v2 v2Var, Context context) {
        super(context);
        this.f16254e = v2Var;
        if (v2Var.q() == v2.a.INVALID_INTEGRATION) {
            SpannableString spannableString = new SpannableString("Tap for more information");
            spannableString.setSpan(new AbsoluteSizeSpan(12, true), 0, spannableString.length(), 33);
            this.k = new SpannedString(spannableString);
        } else {
            this.k = new SpannedString("");
        }
        this.f16255f = g();
        this.f16256g = b(v2Var.n());
        this.f16257h = e();
        this.f16258i = a(v2Var.f());
        this.j = j();
        notifyDataSetChanged();
    }

    private j2 f() {
        if (this.f16254e.I()) {
            return null;
        }
        return j2.a().d("Initialization Status").c(f(this.f16254e.i())).a(false).a();
    }

    private List g() {
        ArrayList arrayList = new ArrayList(3);
        CollectionUtils.addObjectIfExists(i(), arrayList);
        CollectionUtils.addObjectIfExists(d(), arrayList);
        CollectionUtils.addObjectIfExists(f(), arrayList);
        return arrayList;
    }

    private j2 i() {
        j2.b bVarC = j2.a().d("SDK").c(this.f16254e.p());
        if (TextUtils.isEmpty(this.f16254e.p())) {
            bVarC.a(a(this.f16254e.G())).b(b(this.f16254e.G()));
        }
        return bVarC.a();
    }

    private List j() {
        ArrayList arrayList = new ArrayList(3);
        if (StringUtils.isValidString(this.f16254e.v())) {
            arrayList.add(j2.a(j2.c.DETAIL).d(this.f16254e.v()).a());
        }
        if (this.f16254e.y() == v2.b.NOT_SUPPORTED) {
            return arrayList;
        }
        if (this.f16254e.s() != null) {
            arrayList.add(c(this.f16254e.s()));
        }
        arrayList.add(a(this.f16254e.y()));
        return arrayList;
    }

    public boolean a(d2 d2Var) {
        return d2Var.b() == a.TEST_ADS.ordinal() && d2Var.a() == this.j.size() - 1;
    }

    @Override // com.applovin.impl.k2
    public int b() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.k2
    public List c(int i7) {
        return i7 == a.INTEGRATIONS.ordinal() ? this.f16255f : i7 == a.PERMISSIONS.ordinal() ? this.f16256g : i7 == a.CONFIGURATION.ordinal() ? this.f16257h : i7 == a.DEPENDENCIES.ordinal() ? this.f16258i : this.j;
    }

    @Override // com.applovin.impl.k2
    public int d(int i7) {
        return i7 == a.INTEGRATIONS.ordinal() ? this.f16255f.size() : i7 == a.PERMISSIONS.ordinal() ? this.f16256g.size() : i7 == a.CONFIGURATION.ordinal() ? this.f16257h.size() : i7 == a.DEPENDENCIES.ordinal() ? this.f16258i.size() : this.j.size();
    }

    @Override // com.applovin.impl.k2
    public j2 e(int i7) {
        return i7 == a.INTEGRATIONS.ordinal() ? new j4("INTEGRATIONS") : i7 == a.PERMISSIONS.ordinal() ? new j4("PERMISSIONS") : i7 == a.CONFIGURATION.ordinal() ? new j4("CONFIGURATION") : i7 == a.DEPENDENCIES.ordinal() ? new j4("DEPENDENCIES") : new j4("TEST ADS");
    }

    public v2 h() {
        return this.f16254e;
    }

    public void k() {
        this.f16255f = g();
    }

    public String toString() {
        return "MediatedNetworkListAdapter{}";
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                f1 f1Var = (f1) it.next();
                arrayList.add(a(f1Var.b(), f1Var.a(), f1Var.c(), true));
            }
        }
        return arrayList;
    }

    private List b(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c4 c4Var = (c4) it.next();
                arrayList.add(a(c4Var.b(), c4Var.a(), c4Var.c(), true));
            }
        }
        return arrayList;
    }

    private String f(int i7) {
        if (MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS.getCode() != i7 && MaxAdapter.InitializationStatus.INITIALIZED_UNKNOWN.getCode() != i7 && MaxAdapter.InitializationStatus.DOES_NOT_APPLY.getCode() != i7) {
            if (MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode() == i7) {
                return "Failure";
            }
            if (MaxAdapter.InitializationStatus.INITIALIZING.getCode() == i7) {
                return "Initializing...";
            }
            return "Not Initialized";
        }
        return "Initialized";
    }

    private j2 a(v2.b bVar) {
        j2.b bVarA = j2.a();
        if (bVar == v2.b.READY) {
            bVarA.a(this.f14214a);
        }
        return bVarA.d("Test Mode").c(bVar.c()).c(bVar.d()).b("Restart Required").a(bVar.b()).a(true).a();
    }

    private int b(boolean z3) {
        return AbstractC1100i0.a(z3 ? R.color.applovin_sdk_checkmarkColor : R.color.applovin_sdk_xmarkColor, this.f14214a);
    }

    private j2 c(List list) {
        return j2.a().d("Region/VPN Required").c(CollectionUtils.implode(list, ", ", list.size())).a();
    }

    private j2 d() {
        j2.b bVarC = j2.a().d("Adapter").c(this.f16254e.c());
        if (TextUtils.isEmpty(this.f16254e.c())) {
            bVarC.a(a(this.f16254e.A())).b(b(this.f16254e.A()));
        }
        return bVarC.a();
    }

    private List e() {
        ArrayList arrayList = new ArrayList(1);
        if (this.f16254e.E()) {
            arrayList.add(a("Java 8", "For optimal performance, please enable Java 8 support. See: https://developers.applovin.com/en/android/overview/integration", com.applovin.impl.sdk.k.F0(), true));
        }
        return arrayList;
    }

    private int c(boolean z3) {
        return z3 ? R.drawable.applovin_ic_x_mark : R.drawable.applovin_ic_warning;
    }

    private int d(boolean z3) {
        return AbstractC1100i0.a(z3 ? R.color.applovin_sdk_xmarkColor : R.color.applovin_sdk_warningColor, this.f14214a);
    }

    private j2 a(String str, String str2, boolean z3, boolean z7) {
        return j2.a(z3 ? j2.c.RIGHT_DETAIL : j2.c.DETAIL).d(str).a(z3 ? null : this.k).b("Instructions").a(str2).a(z3 ? R.drawable.applovin_ic_check_mark_bordered : c(z7)).b(z3 ? AbstractC1100i0.a(R.color.applovin_sdk_checkmarkColor, this.f14214a) : d(z7)).a(!z3).a();
    }

    private int a(boolean z3) {
        return z3 ? R.drawable.applovin_ic_check_mark_bordered : R.drawable.applovin_ic_x_mark;
    }
}
