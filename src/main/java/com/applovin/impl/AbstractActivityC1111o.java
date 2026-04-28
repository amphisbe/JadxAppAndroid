package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.AbstractC1089d;
import com.applovin.impl.j2;
import com.applovin.impl.k2;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerWaterfallSegmentsActivity;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC1111o extends d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C1107m f15138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.applovin.impl.sdk.k f15139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k2 f15140c;

    /* JADX INFO: renamed from: com.applovin.impl.o$a */
    public class a extends k2 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C1107m f15141e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, C1107m c1107m) {
            super(context);
            this.f15141e = c1107m;
        }

        @Override // com.applovin.impl.k2
        public int b() {
            return this.f15141e.g().size();
        }

        @Override // com.applovin.impl.k2
        public List c(int i7) {
            ArrayList arrayList = new ArrayList();
            C1109n c1109n = (C1109n) this.f15141e.g().get(i7);
            arrayList.add(AbstractActivityC1111o.this.c(c1109n.c()));
            if (c1109n.b() != null) {
                arrayList.add(AbstractActivityC1111o.this.a("AB Test Experiment Name", c1109n.b()));
            }
            x7 x7VarD = c1109n.d();
            AbstractActivityC1111o abstractActivityC1111o = AbstractActivityC1111o.this;
            arrayList.add(abstractActivityC1111o.a("Device ID Targeting", abstractActivityC1111o.a(x7VarD.a())));
            AbstractActivityC1111o abstractActivityC1111o2 = AbstractActivityC1111o.this;
            arrayList.add(abstractActivityC1111o2.a("Device Type Targeting", abstractActivityC1111o2.b(x7VarD.b())));
            if (x7VarD.c() != null) {
                arrayList.add(AbstractActivityC1111o.this.a(x7VarD.c()));
            }
            return arrayList;
        }

        @Override // com.applovin.impl.k2
        public int d(int i7) {
            C1109n c1109n = (C1109n) this.f15141e.g().get(i7);
            return (c1109n.b() != null ? 1 : 0) + 3 + (c1109n.d().c() != null ? 1 : 0);
        }

        @Override // com.applovin.impl.k2
        public j2 e(int i7) {
            return i7 == b.TARGETED_WATERFALL.ordinal() ? new j4("TARGETED WATERFALL FOR CURRENT DEVICE") : i7 == b.OTHER_WATERFALLS.ordinal() ? new j4("OTHER WATERFALLS") : new j4("");
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.o$b */
    public enum b {
        TARGETED_WATERFALL,
        OTHER_WATERFALLS
    }

    @Override // com.applovin.impl.d3
    public com.applovin.impl.sdk.k getSdk() {
        return this.f15139b;
    }

    public void initialize(C1107m c1107m, com.applovin.impl.sdk.k kVar) {
        this.f15138a = c1107m;
        this.f15139b = kVar;
        a aVar = new a(this, c1107m);
        this.f15140c = aVar;
        aVar.a(new G0.m(6, this, kVar, c1107m));
        this.f15140c.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.d3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mediation_debugger_list_view);
        setTitle(this.f15138a.d());
        ListView listView = (ListView) findViewById(R.id.listView);
        listView.setAdapter((ListAdapter) this.f15140c);
        listView.setDividerHeight(0);
    }

    @Override // com.applovin.impl.d3, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        k2 k2Var = this.f15140c;
        if (k2Var != null) {
            k2Var.a((k2.a) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(String str) {
        if (str.equals("phone")) {
            return "Phones";
        }
        if (str.equals("tablet")) {
            return "Tablets";
        }
        return "All";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j2 c(String str) {
        return j2.a(j2.c.RIGHT_DETAIL).b(StringUtils.createSpannedString(str, -16777216, 18, 1)).a(this).a(true).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(final com.applovin.impl.sdk.k kVar, final C1107m c1107m, final d2 d2Var, j2 j2Var) {
        if (d2Var.a() == 0) {
            final int i7 = 0;
            AbstractC1089d.a(this, MaxDebuggerAdUnitDetailActivity.class, kVar.e(), new AbstractC1089d.b() { // from class: com.applovin.impl.B0
                @Override // com.applovin.impl.AbstractC1089d.b
                public final void a(Activity activity) {
                    switch (i7) {
                        case 0:
                            AbstractActivityC1111o.a(c1107m, d2Var, kVar, (MaxDebuggerAdUnitDetailActivity) activity);
                            break;
                        default:
                            AbstractActivityC1111o.a(c1107m, d2Var, kVar, (MaxDebuggerWaterfallSegmentsActivity) activity);
                            break;
                    }
                }
            });
        } else {
            final int i9 = 1;
            AbstractC1089d.a(this, MaxDebuggerWaterfallSegmentsActivity.class, kVar.e(), new AbstractC1089d.b() { // from class: com.applovin.impl.B0
                @Override // com.applovin.impl.AbstractC1089d.b
                public final void a(Activity activity) {
                    switch (i9) {
                        case 0:
                            AbstractActivityC1111o.a(c1107m, d2Var, kVar, (MaxDebuggerAdUnitDetailActivity) activity);
                            break;
                        default:
                            AbstractActivityC1111o.a(c1107m, d2Var, kVar, (MaxDebuggerWaterfallSegmentsActivity) activity);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(C1107m c1107m, d2 d2Var, com.applovin.impl.sdk.k kVar, MaxDebuggerAdUnitDetailActivity maxDebuggerAdUnitDetailActivity) {
        maxDebuggerAdUnitDetailActivity.initialize(c1107m, (C1109n) c1107m.g().get(d2Var.b()), null, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(C1107m c1107m, d2 d2Var, com.applovin.impl.sdk.k kVar, MaxDebuggerWaterfallSegmentsActivity maxDebuggerWaterfallSegmentsActivity) {
        C1109n c1109n = (C1109n) c1107m.g().get(d2Var.b());
        maxDebuggerWaterfallSegmentsActivity.initialize(c1109n.c(), c1109n.d().c(), kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j2 a(String str, String str2) {
        return j2.a(j2.c.RIGHT_DETAIL).d(str).c(str2).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j2 a(List list) {
        return j2.a(j2.c.DETAIL).d("Segment Targeting").a(StringUtils.createSpannedString(list.size() + " segment group(s)", -7829368, 14)).a(this).a(true).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        if (str.equals("idfa")) {
            return "IDFA Only";
        }
        if (str.equals("dnt")) {
            return "No IDFA Only";
        }
        return "All";
    }
}
