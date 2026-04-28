package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.AbstractC1089d;
import com.applovin.impl.j2;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerAdUnitWaterfallsListActivity;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC1113p extends d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.applovin.impl.sdk.k f15171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k2 f15172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f15173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ListView f15175e;

    /* JADX INFO: renamed from: com.applovin.impl.p$a */
    public class a extends k2 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List f15176e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, List list) {
            super(context);
            this.f15176e = list;
        }

        @Override // com.applovin.impl.k2
        public int b() {
            return 1;
        }

        @Override // com.applovin.impl.k2
        public List c(int i7) {
            return AbstractActivityC1113p.this.f15173c;
        }

        @Override // com.applovin.impl.k2
        public int d(int i7) {
            return this.f15176e.size();
        }

        @Override // com.applovin.impl.k2
        public j2 e(int i7) {
            return new j4("");
        }
    }

    @Override // com.applovin.impl.d3
    public com.applovin.impl.sdk.k getSdk() {
        return this.f15171a;
    }

    public void initialize(List<C1107m> list, boolean z3, com.applovin.impl.sdk.k kVar) {
        this.f15174d = z3;
        this.f15171a = kVar;
        this.f15173c = a(list);
        a aVar = new a(this, list);
        this.f15172b = aVar;
        aVar.a(new G0.m(7, this, list, kVar));
        this.f15172b.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.d3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle((this.f15174d ? "Selective Init " : "").concat("Ad Units"));
        setContentView(R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(R.id.listView);
        this.f15175e = listView;
        listView.setAdapter((ListAdapter) this.f15172b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list, final com.applovin.impl.sdk.k kVar, d2 d2Var, j2 j2Var) {
        final C1107m c1107m = (C1107m) list.get(d2Var.a());
        if (c1107m.g().size() == 1) {
            final int i7 = 0;
            AbstractC1089d.a(this, MaxDebuggerAdUnitDetailActivity.class, kVar.e(), new AbstractC1089d.b() { // from class: com.applovin.impl.C0
                @Override // com.applovin.impl.AbstractC1089d.b
                public final void a(Activity activity) {
                    switch (i7) {
                        case 0:
                            ((MaxDebuggerAdUnitDetailActivity) activity).initialize(c1107m, null, null, kVar);
                            break;
                        default:
                            ((MaxDebuggerAdUnitWaterfallsListActivity) activity).initialize(c1107m, kVar);
                            break;
                    }
                }
            });
        } else {
            final int i9 = 1;
            AbstractC1089d.a(this, MaxDebuggerAdUnitWaterfallsListActivity.class, kVar.e(), new AbstractC1089d.b() { // from class: com.applovin.impl.C0
                @Override // com.applovin.impl.AbstractC1089d.b
                public final void a(Activity activity) {
                    switch (i9) {
                        case 0:
                            ((MaxDebuggerAdUnitDetailActivity) activity).initialize(c1107m, null, null, kVar);
                            break;
                        default:
                            ((MaxDebuggerAdUnitWaterfallsListActivity) activity).initialize(c1107m, kVar);
                            break;
                    }
                }
            });
        }
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1107m c1107m = (C1107m) it.next();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringUtils.createListItemDetailSubSpannedString("ID\t\t\t\t\t\t", -7829368));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(c1107m.c(), -16777216));
            spannableStringBuilder.append((CharSequence) new SpannedString("\n"));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSubSpannedString("FORMAT  ", -7829368));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(c1107m.b(), -16777216));
            arrayList.add(j2.a(j2.c.DETAIL).b(StringUtils.createSpannedString(c1107m.d(), -16777216, 18, 1)).a(new SpannedString(spannableStringBuilder)).a(this).a(true).a());
        }
        return arrayList;
    }
}
