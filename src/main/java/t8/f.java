package t8;

import M.AbstractC0561e0;
import M.C0559d0;
import M.InterfaceC0557c0;
import M.X;
import Za.O;
import android.animation.ArgbEvaluator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.C0749a;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.N;
import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleRegistry;
import androidx.view.OnLifecycleEvent;
import com.facebook.login.j;
import com.formal.shortsky.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r8.AbstractC4353b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f extends FrameLayout implements LifecycleObserver, LifecycleOwner, InterfaceC0557c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public O f37475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s8.b f37476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s8.f f37477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f37481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f37482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f37483i;
    public final Handler j;
    public final LifecycleRegistry k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public j f37484l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f37485m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final c f37486n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final d f37487o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f37488p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f37489q;

    public f(Context context) {
        super(context);
        this.f37479e = 3;
        this.f37480f = false;
        this.f37481g = false;
        this.f37482h = -1;
        this.f37483i = false;
        this.j = new Handler(Looper.getMainLooper());
        this.f37485m = new b(this);
        this.f37486n = new c(this);
        this.f37487o = new d(this);
        if (context instanceof Application) {
            throw new IllegalArgumentException("XPopup的Context必须是Activity类型！");
        }
        this.k = new LifecycleRegistry(this);
        this.f37478d = ViewConfiguration.get(context).getScaledTouchSlop();
        setId(View.generateViewId());
        View viewInflate = LayoutInflater.from(context).inflate(getInnerLayoutId(), (ViewGroup) this, false);
        viewInflate.setAlpha(0.0f);
        addView(viewInflate);
    }

    public final void b(View view) {
        AbstractC0561e0.m(view, this);
        if (Build.VERSION.SDK_INT >= 28) {
            X.a(view, this);
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(R.id.tag_unhandled_key_listeners, arrayList);
        }
        arrayList.add(this);
        if (arrayList.size() == 1) {
            ArrayList arrayList2 = C0559d0.f5510d;
            synchronized (arrayList2) {
                try {
                    Iterator it = arrayList2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            C0559d0.f5510d.add(new WeakReference(view));
                            break;
                        } else if (((WeakReference) it.next()).get() == view) {
                        }
                    }
                } finally {
                }
            }
        }
    }

    public abstract void c();

    public void e() {
        Handler handler = this.j;
        d dVar = this.f37487o;
        handler.removeCallbacks(dVar);
        handler.postDelayed(dVar, getAnimationDuration());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f() {
        /*
            r1 = this;
            Za.O r0 = r1.f37475a
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.Object r0 = r0.f8951f
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L1c
            Za.O r0 = r1.f37475a
            r0.getClass()
            s8.f r0 = r1.f37477c
            if (r0 == 0) goto L1c
            r0.a()
            goto L21
        L1c:
            Za.O r0 = r1.f37475a
            r0.getClass()
        L21:
            s8.b r0 = r1.f37476b
            if (r0 == 0) goto L28
            r0.a()
        L28:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t8.f.f():void");
    }

    public void g() {
        if (getActivity() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        View activityContentView = getActivityContentView();
        if (marginLayoutParams == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(activityContentView.getWidth(), activityContentView.getHeight());
        } else {
            marginLayoutParams.width = activityContentView.getWidth();
            marginLayoutParams.height = activityContentView.getHeight();
        }
        O o9 = this.f37475a;
        marginLayoutParams.leftMargin = (o9 == null || !o9.f8948c) ? 0 : activityContentView.getLeft();
        marginLayoutParams.topMargin = activityContentView.getTop();
        setLayoutParams(marginLayoutParams);
    }

    public Activity getActivity() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    public int getActivityContentLeft() {
        return 0;
    }

    public View getActivityContentView() {
        return ((ViewGroup) getActivity().getWindow().getDecorView()).getChildAt(0);
    }

    public int getAnimationDuration() {
        if (this.f37475a == null) {
            return 0;
        }
        return AbstractC4353b.f36976a + 1;
    }

    public Window getHostWindow() {
        O o9 = this.f37475a;
        if (o9 == null || !o9.f8948c) {
            j jVar = this.f37484l;
            if (jVar == null) {
                return null;
            }
            return jVar.getWindow();
        }
        Activity activity = getActivity();
        if (activity == null) {
            return null;
        }
        return activity.getWindow();
    }

    public int getImplLayoutId() {
        return -1;
    }

    public abstract int getInnerLayoutId();

    public List<String> getInternalFragmentNames() {
        return null;
    }

    @Override // androidx.view.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.k;
    }

    public int getMaxHeight() {
        O o9 = this.f37475a;
        if (o9 == null) {
            return 0;
        }
        o9.getClass();
        return 0;
    }

    public int getMaxWidth() {
        O o9 = this.f37475a;
        if (o9 == null) {
            return 0;
        }
        return o9.f8946a;
    }

    public int getNavBarHeight() {
        return w8.a.e(getHostWindow());
    }

    public s8.b getPopupAnimator() {
        return null;
    }

    public View getPopupContentView() {
        return getChildAt(0);
    }

    public int getPopupHeight() {
        O o9 = this.f37475a;
        if (o9 == null) {
            return 0;
        }
        o9.getClass();
        return 0;
    }

    public View getPopupImplView() {
        return ((ViewGroup) getPopupContentView()).getChildAt(0);
    }

    public int getPopupWidth() {
        O o9 = this.f37475a;
        if (o9 == null) {
            return 0;
        }
        o9.getClass();
        return 0;
    }

    public int getShadowBgColor() {
        O o9 = this.f37475a;
        if (o9 != null) {
            o9.getClass();
        }
        return AbstractC4353b.f36978c;
    }

    public int getStatusBarBgColor() {
        O o9 = this.f37475a;
        if (o9 != null) {
            o9.getClass();
        }
        return AbstractC4353b.f36977b;
    }

    public int getStatusBarHeight() {
        getHostWindow();
        Resources system = Resources.getSystem();
        return system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", "android"));
    }

    public View getWindowDecorView() {
        if (getHostWindow() == null) {
            return null;
        }
        return (ViewGroup) getHostWindow().getDecorView();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i() {
        /*
            r1 = this;
            Za.O r0 = r1.f37475a
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.Object r0 = r0.f8951f
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L1c
            Za.O r0 = r1.f37475a
            r0.getClass()
            s8.f r0 = r1.f37477c
            if (r0 == 0) goto L1c
            r0.b()
            goto L21
        L1c:
            Za.O r0 = r1.f37475a
            r0.getClass()
        L21:
            s8.b r0 = r1.f37476b
            if (r0 == 0) goto L28
            r0.b()
        L28:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t8.f.i():void");
    }

    public final void j() {
        Object objInvoke;
        Field declaredField;
        if (this.f37475a != null) {
            setFocusableInTouchMode(true);
            setFocusable(true);
            if (Build.VERSION.SDK_INT >= 28) {
                b(this);
            } else {
                setOnKeyListener(new e(this));
            }
            ArrayList arrayList = new ArrayList();
            w8.a.b(arrayList, (ViewGroup) getPopupContentView());
            if (arrayList.size() <= 0) {
                this.f37475a.getClass();
                return;
            }
            this.f37482h = getHostWindow().getAttributes().softInputMode;
            if (this.f37475a.f8948c) {
                getHostWindow().setSoftInputMode(16);
                this.f37481g = true;
            }
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                EditText editText = (EditText) arrayList.get(i7);
                if (Build.VERSION.SDK_INT >= 28) {
                    b(editText);
                } else {
                    try {
                        Method declaredMethod = View.class.getDeclaredMethod("getListenerInfo", null);
                        if (!declaredMethod.isAccessible()) {
                            declaredMethod.setAccessible(true);
                        }
                        objInvoke = declaredMethod.invoke(editText, null);
                        declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnKeyListener");
                        if (!declaredField.isAccessible()) {
                            declaredField.setAccessible(true);
                        }
                    } catch (Exception unused) {
                    }
                    if (declaredField.get(objInvoke) == null) {
                        editText.setOnKeyListener(new e(this));
                    }
                }
                if (i7 == 0 && this.f37475a.f8947b) {
                    editText.setFocusable(true);
                    editText.setFocusableInTouchMode(true);
                    editText.requestFocus();
                    this.f37475a.getClass();
                }
            }
        }
    }

    public abstract void k();

    public final boolean l() {
        return this.f37479e != 3;
    }

    public abstract void m();

    public abstract void n();

    public void o() {
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        getActivityContentView().post(new RunnableC4445a(this, 1));
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f37477c == null) {
            int animationDuration = getAnimationDuration();
            int shadowBgColor = getShadowBgColor();
            s8.f fVar = new s8.f(this, animationDuration, 0);
            fVar.f37276e = new ArgbEvaluator();
            fVar.f37277f = shadowBgColor;
            this.f37477c = fVar;
        }
        this.f37475a.getClass();
        if (!this.f37480f) {
            k();
        }
        if (!this.f37480f) {
            this.f37480f = true;
            m();
            this.k.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
            S3.b bVar = (S3.b) this.f37475a.f8952g;
            if (bVar != null) {
                switch (bVar.f7258a) {
                    case 0:
                        bVar.f7259b.invoke(this);
                        break;
                    default:
                        bVar.f7259b.invoke(this);
                        break;
                }
            }
        }
        this.j.post(this.f37485m);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getActivityContentView().post(new RunnableC4445a(this, 2));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        View view;
        onDetachedFromWindow();
        O o9 = this.f37475a;
        if (o9 == null || !o9.f8948c) {
            j jVar = this.f37484l;
            if (jVar != null) {
                jVar.dismiss();
            }
        } else {
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this);
            }
        }
        AbstractC0561e0.m(this, this);
        boolean z3 = this.f37480f;
        LifecycleRegistry lifecycleRegistry = this.k;
        if (z3) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        }
        lifecycleRegistry.removeObserver(this);
        O o10 = this.f37475a;
        if (o10 != null) {
            o10.f8952g = null;
            Lifecycle lifecycle = (Lifecycle) o10.f8953h;
            if (lifecycle != null) {
                lifecycle.removeObserver(this);
                this.f37475a.f8953h = null;
            }
            this.f37475a.getClass();
            if (this.f37475a.f8948c && (getContext() instanceof N)) {
                AbstractC0766i0 supportFragmentManager = ((N) getContext()).getSupportFragmentManager();
                List listF = supportFragmentManager.f10049c.f();
                List<String> internalFragmentNames = getInternalFragmentNames();
                if (listF != null && listF.size() > 0 && internalFragmentNames != null) {
                    for (int i7 = 0; i7 < listF.size(); i7++) {
                        if (internalFragmentNames.contains(((Fragment) listF.get(i7)).getClass().getSimpleName())) {
                            C0749a c0749a = new C0749a(supportFragmentManager);
                            c0749a.j((Fragment) listF.get(i7));
                            c0749a.h(true, true);
                        }
                    }
                }
            }
            this.f37475a = null;
        }
        j jVar2 = this.f37484l;
        if (jVar2 != null) {
            if (jVar2.isShowing()) {
                this.f37484l.dismiss();
            }
            this.f37484l.f19846b = null;
            this.f37484l = null;
        }
        s8.f fVar = this.f37477c;
        if (fVar == null || (view = fVar.f37269b) == null) {
            return;
        }
        view.animate().cancel();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Lifecycle lifecycle;
        super.onDetachedFromWindow();
        if (getWindowDecorView() != null) {
            Window hostWindow = getHostWindow();
            SparseArray sparseArray = w8.c.f38593a;
            View viewFindViewById = hostWindow.findViewById(android.R.id.content);
            if (viewFindViewById != null) {
                SparseArray sparseArray2 = w8.c.f38593a;
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) sparseArray2.get(getId());
                if (onGlobalLayoutListener != null) {
                    viewFindViewById.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
                    sparseArray2.remove(getId());
                }
            }
        }
        this.j.removeCallbacksAndMessages(null);
        O o9 = this.f37475a;
        if (o9 != null) {
            if (o9.f8948c && this.f37481g) {
                getHostWindow().setSoftInputMode(this.f37482h);
                this.f37481g = false;
            }
            this.f37475a.getClass();
        }
        O o10 = this.f37475a;
        if (o10 != null && (lifecycle = (Lifecycle) o10.f8953h) != null) {
            lifecycle.removeObserver(this);
        } else if (getContext() != null && (getContext() instanceof N)) {
            ((N) getContext()).getLifecycle().removeObserver(this);
        }
        this.f37479e = 3;
        this.f37483i = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            android.view.View r1 = r8.getPopupImplView()
            r1.getGlobalVisibleRect(r0)
            float r1 = r9.getX()
            float r2 = r9.getY()
            boolean r0 = w8.a.g(r1, r2, r0)
            r1 = 1
            if (r0 != 0) goto L95
            int r0 = r9.getAction()
            if (r0 == 0) goto L89
            if (r0 == r1) goto L46
            r2 = 2
            if (r0 == r2) goto L2a
            r2 = 3
            if (r0 == r2) goto L46
            goto L95
        L2a:
            Za.O r9 = r8.f37475a
            if (r9 == 0) goto L95
            java.lang.Object r9 = r9.f8950e
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L40
            Za.O r9 = r8.f37475a
            r9.getClass()
            r8.c()
        L40:
            Za.O r9 = r8.f37475a
            r9.getClass()
            goto L95
        L46:
            float r0 = r9.getX()
            float r2 = r8.f37488p
            float r0 = r0 - r2
            float r9 = r9.getY()
            float r2 = r8.f37489q
            float r9 = r9 - r2
            double r2 = (double) r0
            r4 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = java.lang.Math.pow(r2, r4)
            double r6 = (double) r9
            double r4 = java.lang.Math.pow(r6, r4)
            double r4 = r4 + r2
            double r2 = java.lang.Math.sqrt(r4)
            float r9 = (float) r2
            Za.O r0 = r8.f37475a
            int r2 = r8.f37478d
            float r2 = (float) r2
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r9 >= 0) goto L83
            if (r0 == 0) goto L83
            java.lang.Object r9 = r0.f8950e
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L83
            Za.O r9 = r8.f37475a
            r9.getClass()
            r8.c()
        L83:
            r9 = 0
            r8.f37488p = r9
            r8.f37489q = r9
            goto L95
        L89:
            float r0 = r9.getX()
            r8.f37488p = r0
            float r9 = r9.getY()
            r8.f37489q = r9
        L95:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: t8.f.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean p(int r3, android.view.KeyEvent r4) {
        /*
            r2 = this;
            r0 = 4
            r1 = 0
            if (r3 != r0) goto L65
            int r3 = r4.getAction()
            r4 = 1
            if (r3 != r4) goto L65
            Za.O r3 = r2.f37475a
            if (r3 == 0) goto L65
            java.lang.Object r3 = r3.f8949d
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L64
            Za.O r3 = r2.f37475a
            java.lang.Object r3 = r3.f8952g
            S3.b r3 = (S3.b) r3
            if (r3 == 0) goto L41
            int r0 = r3.f7258a
            switch(r0) {
                case 0: goto L33;
                default: goto L26;
            }
        L26:
            W9.l r3 = r3.f7264g
            java.lang.Object r3 = r3.invoke(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            goto L3f
        L33:
            W9.l r3 = r3.f7264g
            java.lang.Object r3 = r3.invoke(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
        L3f:
            if (r3 != 0) goto L64
        L41:
            android.view.Window r3 = r2.getHostWindow()
            int r3 = w8.a.d(r3)
            if (r3 != 0) goto L4f
            r2.c()
            goto L64
        L4f:
            android.util.SparseArray r3 = w8.c.f38593a
            android.content.Context r3 = r2.getContext()
            java.lang.String r0 = "input_method"
            java.lang.Object r3 = r3.getSystemService(r0)
            android.view.inputmethod.InputMethodManager r3 = (android.view.inputmethod.InputMethodManager) r3
            android.os.IBinder r0 = r2.getWindowToken()
            r3.hideSoftInputFromWindow(r0, r1)
        L64:
            return r4
        L65:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: t8.f.p(int, android.view.KeyEvent):boolean");
    }

    public final void q() {
        j jVar;
        Activity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        O o9 = this.f37475a;
        if (o9 == null) {
            throw new IllegalArgumentException("popupInfo is null, if your popup object is reused, do not set isDestroyOnDismiss(true) !");
        }
        int i7 = this.f37479e;
        if (i7 == 2 || i7 == 4) {
            return;
        }
        this.f37479e = 2;
        if (o9.f8948c || (jVar = this.f37484l) == null || !jVar.isShowing()) {
            activity.getWindow().getDecorView().findViewById(android.R.id.content).post(new RunnableC4445a(this, 0));
        }
    }
}
