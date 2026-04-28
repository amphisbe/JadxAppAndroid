package com.zhpan.bannerview;

import T3.C;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.OnLifecycleEvent;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.formal.shortsky.R;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.zhpan.bannerview.provider.ScrollDurationManger;
import d4.C3303a;
import d6.w;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p4.i;
import s9.C4416a;
import s9.c;
import s9.e;
import t9.C4446a;
import t9.b;
import x9.a;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"NotifyDataSetChanged"})
public class BannerViewPager<T> extends RelativeLayout implements LifecycleObserver {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f30879p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f30881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f30883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RelativeLayout f30884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ViewPager2 f30885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C4446a f30886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f30887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f30888i;
    public i j;
    public final w k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f30889l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f30890m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Lifecycle f30891n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C4416a f30892o;

    public BannerViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f30887h = new Handler(Looper.getMainLooper());
        this.k = new w(this, 5);
        this.f30892o = new C4416a(this);
        C4446a c4446a = new C4446a();
        this.f30886g = c4446a;
        C3303a c3303a = c4446a.f37496b;
        c3303a.getClass();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.f37285a);
            int integer = typedArrayObtainStyledAttributes.getInteger(9, AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
            boolean z3 = typedArrayObtainStyledAttributes.getBoolean(0, true);
            boolean z7 = typedArrayObtainStyledAttributes.getBoolean(1, true);
            int dimension = (int) typedArrayObtainStyledAttributes.getDimension(10, 0.0f);
            int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(13, 0.0f);
            int dimension3 = (int) typedArrayObtainStyledAttributes.getDimension(12, -1000.0f);
            int i7 = typedArrayObtainStyledAttributes.getInt(11, 0);
            int i9 = typedArrayObtainStyledAttributes.getInt(14, 0);
            b bVar = (b) c3303a.f31009b;
            bVar.f37500a = integer;
            bVar.f37502c = z3;
            bVar.f37501b = z7;
            bVar.f37504e = dimension;
            bVar.f37510m = dimension2;
            bVar.f37505f = dimension3;
            bVar.f37506g = dimension3;
            bVar.f37507h = i7;
            bVar.f37509l = i9;
            int color = typedArrayObtainStyledAttributes.getColor(2, Color.parseColor("#8C18171C"));
            int color2 = typedArrayObtainStyledAttributes.getColor(4, Color.parseColor("#8C6C6D72"));
            int dimension4 = (int) typedArrayObtainStyledAttributes.getDimension(5, (int) ((8.0f * Resources.getSystem().getDisplayMetrics().density) + 0.5f));
            int i10 = typedArrayObtainStyledAttributes.getInt(3, 0);
            int i11 = typedArrayObtainStyledAttributes.getInt(7, 0);
            int i12 = typedArrayObtainStyledAttributes.getInt(6, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(8, 0);
            A9.a aVar = bVar.f37511n;
            aVar.f257e = color2;
            aVar.f258f = color;
            float f5 = dimension4;
            aVar.f261i = f5;
            aVar.j = f5;
            bVar.f37503d = i10;
            aVar.f254b = i11;
            aVar.f255c = i12;
            bVar.k = i13;
            aVar.f259g = f5;
            aVar.f260h = dimension4 / 2;
            typedArrayObtainStyledAttributes.recycle();
        }
        View.inflate(getContext(), R.layout.bvp_layout, this);
        this.f30885f = (ViewPager2) findViewById(R.id.vp_main);
        this.f30884e = (RelativeLayout) findViewById(R.id.bvp_layout_indicator);
        this.f30885f.setPageTransformer(this.f30886g.f37497c);
    }

    public static void a(BannerViewPager bannerViewPager) {
        c cVar = bannerViewPager.f30888i;
        if (cVar == null || cVar.f37283i.size() <= 1 || !bannerViewPager.f30886g.a().f37502c) {
            return;
        }
        ViewPager2 viewPager2 = bannerViewPager.f30885f;
        int currentItem = viewPager2.getCurrentItem() + 1;
        bannerViewPager.f30886g.a().getClass();
        viewPager2.setCurrentItem(currentItem, true);
        bannerViewPager.f30887h.postDelayed(bannerViewPager.k, bannerViewPager.getInterval());
    }

    public static void b(BannerViewPager bannerViewPager, List list) {
        if (!bannerViewPager.isAttachedToWindow() || list == null || bannerViewPager.f30888i == null) {
            return;
        }
        bannerViewPager.j();
        ArrayList arrayList = bannerViewPager.f30888i.f37283i;
        arrayList.clear();
        arrayList.addAll(list);
        bannerViewPager.f30888i.notifyDataSetChanged();
        int currentItem = bannerViewPager.getCurrentItem();
        if (bannerViewPager.e()) {
            bannerViewPager.f30885f.setCurrentItem((500 - (500 % bannerViewPager.f30888i.f37283i.size())) + currentItem, false);
        } else {
            bannerViewPager.f30885f.setCurrentItem(currentItem, false);
        }
        bannerViewPager.setIndicatorValues(list);
        bannerViewPager.f30886g.a().f37511n.k = com.bumptech.glide.e.s(bannerViewPager.f30885f.getCurrentItem(), list.size());
        bannerViewPager.f30883d.a();
        bannerViewPager.i();
    }

    private int getInterval() {
        return this.f30886g.a().f37500a;
    }

    private void setIndicatorValues(List<? extends T> list) {
        b bVarA = this.f30886g.a();
        this.f30884e.setVisibility(bVarA.k);
        A9.a aVar = bVarA.f37511n;
        aVar.k = 0;
        aVar.f262l = 0.0f;
        if (this.f30881b) {
            this.f30884e.removeAllViews();
        } else if (this.f30883d == null) {
            Context context = getContext();
            Intrinsics.checkParameterIsNotNull(context, "context");
            a aVar2 = new a(context, null, 0);
            aVar2.getMIndicatorOptions();
            aVar2.f38777e = new com.facebook.ads.b(aVar2.getMIndicatorOptions());
            this.f30883d = aVar2;
        }
        if (this.f30883d.getParent() == null) {
            this.f30884e.removeAllViews();
            this.f30884e.addView(this.f30883d);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f30883d.getLayoutParams();
            if (this.f30886g.a().j == null) {
                int i7 = (int) ((10.0f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
                marginLayoutParams.setMargins(i7, i7, i7, i7);
            } else {
                marginLayoutParams.setMargins(0, 0, 0, 0);
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f30883d.getLayoutParams();
            int i9 = this.f30886g.a().f37503d;
            if (i9 == 0) {
                layoutParams.addRule(14);
            } else if (i9 == 2) {
                layoutParams.addRule(9);
            } else if (i9 == 4) {
                layoutParams.addRule(11);
            }
        }
        this.f30883d.setIndicatorOptions(aVar);
        aVar.f256d = list.size();
        this.f30883d.a();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void setupViewPager(List<T> list) {
        C4446a c4446a = this.f30886g;
        ViewPager2 viewPager2 = this.f30885f;
        if (this.f30888i == null) {
            throw new NullPointerException("You must set adapter for BannerViewPager");
        }
        b bVarA = c4446a.a();
        int i7 = bVarA.f37509l;
        if (i7 != 0) {
            try {
                RecyclerView recyclerView = (RecyclerView) viewPager2.getChildAt(0);
                recyclerView.setOverScrollMode(2);
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                if (linearLayoutManager != null) {
                    ScrollDurationManger scrollDurationManger = new ScrollDurationManger(viewPager2, i7, linearLayoutManager);
                    recyclerView.setLayoutManager(scrollDurationManger);
                    Field declaredField = RecyclerView.LayoutManager.class.getDeclaredField("mRecyclerView");
                    declaredField.setAccessible(true);
                    declaredField.set(linearLayoutManager, recyclerView);
                    Field declaredField2 = ViewPager2.class.getDeclaredField("mLayoutManager");
                    declaredField2.setAccessible(true);
                    declaredField2.set(viewPager2, scrollDurationManger);
                    Field declaredField3 = ViewPager2.class.getDeclaredField("mPageTransformerAdapter");
                    declaredField3.setAccessible(true);
                    Object obj = declaredField3.get(viewPager2);
                    if (obj != null) {
                        Field declaredField4 = obj.getClass().getDeclaredField("mLayoutManager");
                        declaredField4.setAccessible(true);
                        declaredField4.set(obj, scrollDurationManger);
                    }
                    Field declaredField5 = ViewPager2.class.getDeclaredField("mScrollEventAdapter");
                    declaredField5.setAccessible(true);
                    Object obj2 = declaredField5.get(viewPager2);
                    if (obj2 != null) {
                        Field declaredField6 = obj2.getClass().getDeclaredField("mLayoutManager");
                        declaredField6.setAccessible(true);
                        declaredField6.set(obj2, scrollDurationManger);
                    }
                }
            } catch (IllegalAccessException e2) {
                e = e2;
                e.printStackTrace();
            } catch (NoSuchFieldException e10) {
                e = e10;
                e.printStackTrace();
            }
        }
        this.f30880a = 0;
        c cVar = this.f30888i;
        cVar.j = bVarA.f37501b;
        viewPager2.setAdapter(cVar);
        if (e()) {
            viewPager2.setCurrentItem(500 - (500 % list.size()), false);
        }
        C4416a c4416a = this.f30892o;
        viewPager2.unregisterOnPageChangeCallback(c4416a);
        viewPager2.registerOnPageChangeCallback(c4416a);
        viewPager2.setOrientation(0);
        viewPager2.setOffscreenPageLimit(-1);
        int i9 = bVarA.f37505f;
        int i10 = bVarA.f37506g;
        if (i10 != -1000 || i9 != -1000) {
            RecyclerView recyclerView2 = (RecyclerView) viewPager2.getChildAt(0);
            int i11 = bVarA.f37504e;
            int i12 = i9 + i11;
            int i13 = i11 + i10;
            if (i13 < 0) {
                i13 = 0;
            }
            if (i12 < 0) {
                i12 = 0;
            }
            recyclerView2.setPadding(i13, 0, i12, 0);
            recyclerView2.setClipToPadding(false);
        }
        MarginPageTransformer marginPageTransformer = c4446a.f37498d;
        CompositePageTransformer compositePageTransformer = c4446a.f37497c;
        if (marginPageTransformer != null) {
            compositePageTransformer.removeTransformer(marginPageTransformer);
        }
        MarginPageTransformer marginPageTransformer2 = new MarginPageTransformer(c4446a.f37495a.f37504e);
        c4446a.f37498d = marginPageTransformer2;
        compositePageTransformer.addTransformer(marginPageTransformer2);
        int i14 = bVarA.f37507h;
        float f5 = c4446a.a().f37508i;
        if (i14 == 4) {
            c4446a.b(f5, true);
        } else if (i14 == 8) {
            c4446a.b(f5, false);
        }
        i();
    }

    public final void c(List list) {
        c cVar = this.f30888i;
        if (cVar == null) {
            throw new NullPointerException("You must set adapter for BannerViewPager");
        }
        if (list != null) {
            ArrayList arrayList = cVar.f37283i;
            arrayList.clear();
            arrayList.addAll(list);
        }
        ArrayList arrayList2 = this.f30888i.f37283i;
        if (arrayList2 != null) {
            setIndicatorValues(arrayList2);
            setupViewPager(arrayList2);
            int i7 = this.f30886g.a().f37510m;
            if (i7 > 0) {
                setClipToOutline(true);
                setOutlineProvider(new C(i7, 1));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        this.f30886g.a().getClass();
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f30882c = true;
            j();
        } else if (action == 1 || action == 3 || action == 4) {
            this.f30882c = false;
            i();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final boolean e() {
        c cVar;
        C4446a c4446a = this.f30886g;
        return (c4446a == null || c4446a.a() == null || !this.f30886g.a().f37501b || (cVar = this.f30888i) == null || cVar.f37283i.size() <= 1) ? false : true;
    }

    public final void f(boolean z3) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z3);
        }
    }

    public final void g(int i7, boolean z3) {
        if (!e()) {
            this.f30885f.setCurrentItem(i7, z3);
            return;
        }
        j();
        int currentItem = this.f30885f.getCurrentItem();
        this.f30885f.setCurrentItem((i7 - com.bumptech.glide.e.s(currentItem, this.f30888i.f37283i.size())) + currentItem, z3);
        i();
    }

    public c getAdapter() {
        return this.f30888i;
    }

    public int getCurrentItem() {
        return this.f30880a;
    }

    public List<T> getData() {
        c cVar = this.f30888i;
        return cVar != null ? cVar.f37283i : Collections.emptyList();
    }

    public final void i() {
        c cVar;
        if (this.f30882c || !this.f30886g.a().f37502c || (cVar = this.f30888i) == null || cVar.f37283i.size() <= 1 || !isAttachedToWindow()) {
            return;
        }
        Lifecycle lifecycle = this.f30891n;
        if (lifecycle == null || lifecycle.getState() == Lifecycle.State.RESUMED || this.f30891n.getState() == Lifecycle.State.CREATED) {
            this.f30887h.postDelayed(this.k, getInterval());
            this.f30882c = true;
        }
    }

    public final void j() {
        if (this.f30882c) {
            this.f30887h.removeCallbacks(this.k);
            this.f30882c = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C4446a c4446a = this.f30886g;
        if (c4446a != null) {
            c4446a.a().getClass();
            i();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C4446a c4446a = this.f30886g;
        if (c4446a != null) {
            c4446a.a().getClass();
            j();
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            androidx.viewpager2.widget.ViewPager2 r0 = r6.f30885f
            boolean r0 = r0.isUserInputEnabled()
            if (r0 == 0) goto La7
            s9.c r0 = r6.f30888i
            r1 = 1
            if (r0 == 0) goto L17
            java.util.ArrayList r0 = r0.f37283i
            int r0 = r0.size()
            if (r0 > r1) goto L17
            goto La7
        L17:
            int r0 = r7.getAction()
            if (r0 == 0) goto L88
            r2 = 0
            if (r0 == r1) goto L84
            r3 = 2
            if (r0 == r3) goto L28
            r1 = 3
            if (r0 == r1) goto L84
            goto La2
        L28:
            float r0 = r7.getX()
            int r0 = (int) r0
            float r3 = r7.getY()
            int r3 = (int) r3
            int r4 = r6.f30889l
            int r4 = r0 - r4
            int r4 = java.lang.Math.abs(r4)
            int r5 = r6.f30890m
            int r3 = r3 - r5
            int r3 = java.lang.Math.abs(r3)
            t9.a r5 = r6.f30886g
            t9.b r5 = r5.a()
            r5.getClass()
            if (r4 <= r3) goto L7e
            t9.a r3 = r6.f30886g
            t9.b r3 = r3.a()
            boolean r3 = r3.f37501b
            if (r3 != 0) goto L7a
            int r3 = r6.f30880a
            if (r3 != 0) goto L64
            int r4 = r6.f30889l
            int r4 = r0 - r4
            if (r4 <= 0) goto L64
            r6.f(r2)
            goto La2
        L64:
            java.util.List r4 = r6.getData()
            int r4 = r4.size()
            int r4 = r4 - r1
            if (r3 != r4) goto L76
            int r3 = r6.f30889l
            int r0 = r0 - r3
            if (r0 < 0) goto L75
            goto L76
        L75:
            r1 = r2
        L76:
            r6.f(r1)
            goto La2
        L7a:
            r6.f(r1)
            goto La2
        L7e:
            if (r3 <= r4) goto La2
            r6.f(r2)
            goto La2
        L84:
            r6.f(r2)
            goto La2
        L88:
            float r0 = r7.getX()
            int r0 = (int) r0
            r6.f30889l = r0
            float r0 = r7.getY()
            int r0 = (int) r0
            r6.f30890m = r0
            t9.a r0 = r6.f30886g
            t9.b r0 = r0.a()
            r0.getClass()
            r6.f(r1)
        La2:
            boolean r7 = super.onInterceptTouchEvent(r7)
            return r7
        La7:
            boolean r7 = super.onInterceptTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zhpan.bannerview.BannerViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        j();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("SUPER_STATE"));
        this.f30880a = bundle.getInt("CURRENT_POSITION");
        this.f30881b = bundle.getBoolean("IS_CUSTOM_INDICATOR");
        g(this.f30880a, false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        i();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("SUPER_STATE", parcelableOnSaveInstanceState);
        bundle.putInt("CURRENT_POSITION", this.f30880a);
        bundle.putBoolean("IS_CUSTOM_INDICATOR", this.f30881b);
        return bundle;
    }

    public void setCurrentItem(int i7) {
        g(i7, true);
    }
}
