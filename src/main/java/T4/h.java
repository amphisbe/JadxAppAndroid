package t4;

import C1.p;
import E4.C0404b;
import E4.b0;
import J9.A;
import K9.F;
import K9.t;
import K9.w;
import R5.l;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.view.LifecycleOwnerKt;
import androidx.view.MutableLiveData;
import b4.U0;
import com.example.shortsky.data.RightFloatData;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.model.RightFloatItemModel;
import com.example.shortsky.modules.vip.BuyVipActivity;
import com.example.shortsky.modules.vip.VipStateActivity;
import com.formal.shortsky.R;
import com.zhpan.bannerview.BannerViewPager;
import d.AbstractActivityC3295p;
import h0.AbstractC3565d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import n7.C4039a;
import ob.AbstractC4133C;
import p4.n;
import u4.j;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f37449a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final MutableLiveData f37450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final MutableLiveData f37451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final MutableLiveData f37452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final MutableLiveData f37453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final LinkedHashSet f37454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static ArrayList f37455g;

    static {
        w wVar = w.f4882a;
        f37450b = new MutableLiveData(wVar);
        f37451c = new MutableLiveData(wVar);
        f37452d = new MutableLiveData(wVar);
        f37453e = new MutableLiveData(wVar);
        f37454f = new LinkedHashSet();
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [T, java.util.ArrayList] */
    public static void a(LinearLayout layout, List list, final String position) {
        LinkedHashMap linkedHashMap;
        U0 u02;
        int i7;
        Object next;
        int i9 = 8;
        boolean z3 = true;
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(position, "position");
        b0 b0Var = b0.f2232a;
        if (b0.k()) {
            return;
        }
        layout.removeAllViews();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                RightFloatItemModel rightFloatItemModel = (RightFloatItemModel) obj;
                if (rightFloatItemModel.getTaskKey().length() != 0) {
                    ArrayList arrayList2 = f37455g;
                    if (arrayList2 != null) {
                        Iterator it = arrayList2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((RewardTaskModel) next).getTid(), rightFloatItemModel.getTaskKey())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        RewardTaskModel rewardTaskModel = (RewardTaskModel) next;
                        if (rewardTaskModel == null || !rewardTaskModel.undone()) {
                        }
                    }
                }
                arrayList.add(obj);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : arrayList) {
                Integer numValueOf = Integer.valueOf(((RightFloatItemModel) obj2).getPos());
                Object arrayList3 = linkedHashMap2.get(numValueOf);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap2.put(numValueOf, arrayList3);
                }
                ((List) arrayList3).add(obj2);
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(F.A(linkedHashMap2.size()));
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                linkedHashMap3.put(entry.getKey(), t.Y0(new l(6), (Iterable) entry.getValue()));
            }
            linkedHashMap = linkedHashMap3;
        } else {
            linkedHashMap = null;
        }
        ArrayList arrayList4 = new ArrayList(2);
        int i10 = 0;
        while (i10 < 2) {
            final U0 u03 = (U0) AbstractC3565d.c(LayoutInflater.from(layout.getContext()), R.layout.home_right_banner, layout, z3);
            Context context = layout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intrinsics.checkNotNull(u03);
            final List list2 = linkedHashMap != null ? (List) linkedHashMap.get(Integer.valueOf(i10)) : null;
            List list3 = list2;
            if (list3 == null || list3.isEmpty()) {
                u02 = u03;
                ImageView close = u02.f10992r;
                Intrinsics.checkNotNullExpressionValue(close, "close");
                i7 = 8;
                close.setVisibility(8);
            } else {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = b(position, list2);
                ImageView close2 = u03.f10992r;
                Intrinsics.checkNotNullExpressionValue(close2, "close");
                close2.setVisibility(!((Collection) objectRef.element).isEmpty() ? 0 : i9);
                View view = u03.f32523d;
                final BannerViewPager bannerViewPager = (BannerViewPager) view.findViewById(R.id.banner);
                bannerViewPager.f30888i = new n(new A4.h(i9, context, position));
                ImageView close3 = u03.f10992r;
                Intrinsics.checkNotNullExpressionValue(close3, "close");
                fc.a.A(close3, new W9.l() { // from class: t4.c
                    /* JADX WARN: Type inference failed for: r6v10, types: [T, java.util.ArrayList] */
                    @Override // W9.l
                    public final Object invoke(Object obj3) {
                        View it2 = (View) obj3;
                        Ref.ObjectRef list4 = objectRef;
                        Intrinsics.checkNotNullParameter(list4, "$list");
                        String position2 = position;
                        Intrinsics.checkNotNullParameter(position2, "$position");
                        U0 binding = u03;
                        Intrinsics.checkNotNullParameter(binding, "$binding");
                        Intrinsics.checkNotNullParameter(it2, "it");
                        List list5 = (List) list4.element;
                        BannerViewPager bannerViewPager2 = bannerViewPager;
                        h.f37454f.add(position2 + ((RightFloatItemModel) list5.get(bannerViewPager2.getCurrentItem())).getId());
                        h hVar = h.f37449a;
                        list4.element = h.b(position2, list2);
                        ImageView close4 = binding.f10992r;
                        Intrinsics.checkNotNullExpressionValue(close4, "close");
                        close4.setVisibility(!((Collection) list4.element).isEmpty() ? 0 : 8);
                        bannerViewPager2.c((List) list4.element);
                        return A.f4453a;
                    }
                });
                bannerViewPager.f30886g.a().f37500a = 5000;
                bannerViewPager.f30886g.a().f37509l = 1000;
                bannerViewPager.f30886g.a().f37511n.f254b = 4;
                A9.a aVar = bannerViewPager.f30886g.a().f37511n;
                aVar.f257e = Integer.MAX_VALUE;
                aVar.f258f = -1;
                float fP = AbstractC4667b.p(2) * 2;
                A9.a aVar2 = bannerViewPager.f30886g.a().f37511n;
                aVar2.f261i = fP;
                aVar2.j = fP;
                float fP2 = AbstractC4667b.p(4);
                A9.a aVar3 = bannerViewPager.f30886g.a().f37511n;
                aVar3.f261i = fP2;
                aVar3.j = fP2;
                bannerViewPager.f30886g.a().f37511n.f260h = AbstractC4667b.p((float) 1.5d);
                bannerViewPager.f30886g.a().f37511n.f259g = AbstractC4667b.p(r1);
                t9.b bVarA = bannerViewPager.f30886g.a();
                bVarA.getClass();
                bVarA.j = new C4039a();
                bannerViewPager.c((List) objectRef.element);
                bannerViewPager.j();
                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                view.postDelayed(new p(bannerViewPager, 27), ((long) i10) * 1000);
                u02 = u03;
                i7 = 8;
            }
            arrayList4.add(u02);
            i10++;
            z3 = true;
            i9 = i7;
        }
    }

    public static ArrayList b(String str, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!f37454f.contains(str + ((RightFloatItemModel) obj).getId())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void c(Context context, RightFloatItemModel rightFloatItemModel, String str) {
        Activity activity;
        Activity activityI = AbstractC4667b.i();
        if (activityI != null) {
            String type = rightFloatItemModel.getType();
            switch (type.hashCode()) {
                case -1039745817:
                    if (type.equals("normal")) {
                        C0404b.j(context, rightFloatItemModel.getTiaohzuan(), rightFloatItemModel.getPeizhi());
                        break;
                    }
                    break;
                case 97739:
                    if (type.equals(RightFloatData.TYPE_BOX)) {
                        new j(activityI).q();
                        break;
                    }
                    break;
                case 116765:
                    if (type.equals(RightFloatData.TYPE_VIP)) {
                        b0 b0Var = b0.f2232a;
                        if (!b0.n()) {
                            J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                            Intent intent = new Intent(context, (Class<?>) BuyVipActivity.class);
                            if (jVarArr.length != 0) {
                                com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                            }
                            if (!(context instanceof Activity)) {
                                com.bumptech.glide.d.f0(intent);
                            }
                            context.startActivity(intent);
                        } else {
                            J9.j[] jVarArr2 = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                            Intent intent2 = new Intent(context, (Class<?>) VipStateActivity.class);
                            if (jVarArr2.length != 0) {
                                com.bumptech.glide.d.A0(intent2, (J9.j[]) Arrays.copyOf(jVarArr2, jVarArr2.length));
                            }
                            if (!(context instanceof Activity)) {
                                com.bumptech.glide.d.f0(intent2);
                            }
                            context.startActivity(intent2);
                        }
                        break;
                    }
                    break;
                case 968818970:
                    if (type.equals(RightFloatData.TYPE_INVITE)) {
                        new u4.e(activityI, Intrinsics.areEqual(str, "invite")).q();
                        break;
                    }
                    break;
                case 1590565778:
                    if (type.equals(RightFloatData.TYPE_INTERACTION_TASK)) {
                        Intrinsics.checkNotNullParameter(context, "<this>");
                        while (true) {
                            if (!(context instanceof ContextWrapper)) {
                                activity = null;
                            } else if (context instanceof Activity) {
                                activity = (Activity) context;
                            } else {
                                context = ((ContextWrapper) context).getBaseContext();
                            }
                        }
                        AbstractActivityC3295p abstractActivityC3295p = activity instanceof AbstractActivityC3295p ? (AbstractActivityC3295p) activity : null;
                        if (abstractActivityC3295p != null) {
                            AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(abstractActivityC3295p), null, null, new d(rightFloatItemModel, abstractActivityC3295p, null), 3);
                        }
                        break;
                    }
                    break;
            }
        }
    }

    public static void e() {
        AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new f(2, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(P9.c r11) {
        /*
            r10 = this;
            r0 = 0
            r1 = 1
            boolean r2 = r11 instanceof t4.e
            if (r2 == 0) goto L15
            r2 = r11
            t4.e r2 = (t4.e) r2
            int r3 = r2.f37445c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.f37445c = r3
            goto L1a
        L15:
            t4.e r2 = new t4.e
            r2.<init>(r10, r11)
        L1a:
            java.lang.Object r11 = r2.f37443a
            O9.a r3 = O9.a.f6161a
            int r4 = r2.f37445c
            J9.A r5 = J9.A.f4453a
            if (r4 == 0) goto L33
            if (r4 != r1) goto L2b
            I4.d.u(r11)
            goto La9
        L2b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L33:
            I4.d.u(r11)
            java.util.ArrayList r11 = t4.h.f37455g
            if (r11 == 0) goto L3b
            return r5
        L3b:
            int r11 = f4.S.f31842b
            int r11 = f4.S.f()
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r11)
            J9.j r11 = new J9.j
            java.lang.String r6 = "already_coin"
            r11.<init>(r6, r4)
            java.util.Map r11 = K9.F.B(r11)
            ob.X r4 = new ob.X
            r6 = 25
            r4.<init>(r6)
            K9.w r6 = K9.w.f4882a
            nc.a r7 = V3.b.b()
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.String r9 = "/mobile.renwu/shouye"
            tc.f r11 = w1.AbstractC4549a.l(r9, r8, r1, r7, r11)
            java.lang.String r7 = ""
            java.lang.Class<com.example.shortsky.data.ReWuData> r8 = com.example.shortsky.data.ReWuData.class
            java.lang.String r9 = "type"
            java.lang.reflect.Type r6 = com.applovin.impl.N.p(r11, r7, r6, r8, r9)
            java.lang.reflect.Type r7 = wc.d.c(r6)
            if (r7 != 0) goto L77
            r7 = r6
        L77:
            V3.a r8 = new V3.a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r9)
            java.lang.reflect.Type[] r9 = new java.lang.reflect.Type[r1]
            r9[r0] = r7
            r8.<init>(r9)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            if (r0 == 0) goto L8a
            goto L91
        L8a:
            pa.c r0 = new pa.c
            r6 = 6
            r0.<init>(r8, r6)
            r8 = r0
        L91:
            Za.J r11 = P4.f.J(r11, r8)
            r6 = 3
            h1.c r11 = M4.l.z(r11, r6)
            W3.b r0 = new W3.b
            r0.<init>(r1, r4)
            r2.f37445c = r1
            java.lang.Object r11 = M4.l.J(r11, r0, r2)
            if (r11 != r3) goto La9
            return r3
        La9:
            com.example.shortsky.data.ReWuData r11 = (com.example.shortsky.data.ReWuData) r11
            if (r11 == 0) goto Lbd
            java.util.List r11 = r11.getMeiriRenwu()
            if (r11 == 0) goto Lba
            java.util.Collection r11 = (java.util.Collection) r11
            java.util.ArrayList r11 = K9.t.d1(r11)
            goto Lbb
        Lba:
            r11 = 0
        Lbb:
            t4.h.f37455g = r11
        Lbd:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: t4.h.d(P9.c):java.lang.Object");
    }
}
