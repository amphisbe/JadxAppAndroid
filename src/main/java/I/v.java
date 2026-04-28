package i;

import B.AbstractC0332i;
import M.AbstractC0561e0;
import M.C0581o0;
import M.N;
import M.S;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.ContentFrameLayout;
import com.mbridge.msdk.MBridgeConstans;
import d4.C3303a;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import l.AbstractC3833b;
import l.C3836e;
import m.C3884i;
import m.InterfaceC3886k;
import m.MenuC3888m;
import n.C3933A;
import n.C3937E;
import n.C3939G;
import n.C3951T;
import n.C3960e;
import n.C3968i;
import n.C3977m0;
import n.C3984q;
import n.C3990t;
import n.C3994v;
import n.C4000y;
import n.InterfaceC3981o0;
import n.n1;
import n.p1;
import n.r1;

/* JADX INFO: loaded from: classes.dex */
public final class v extends AbstractC3658l implements InterfaceC3886k, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final r.k f33090h0 = new r.k();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final int[] f33091i0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final boolean f33092j0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final boolean f33093k0 = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ViewGroup f33094A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public TextView f33095B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public View f33096C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f33097D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f33098E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f33099F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f33100G;
    public boolean H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f33101I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f33102J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f33103K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public u[] f33104L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public u f33105M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f33106N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f33107O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f33108P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f33109Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public Configuration f33110R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final int f33111S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f33112T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f33113U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f33114V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public s f33115W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public s f33116X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f33117Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f33118Z;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f33120b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Rect f33121c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Rect f33122d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public z f33123e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public OnBackInvokedDispatcher f33124f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public OnBackInvokedCallback f33125g0;
    public final Object j;
    public final Context k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Window f33126l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public r f33127m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f33128n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AbstractC3647a f33129o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public l.j f33130p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f33131q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public InterfaceC3981o0 f33132r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Z6.a f33133s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C3660n f33134t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public AbstractC3833b f33135u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ActionBarContextView f33136v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public PopupWindow f33137w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public RunnableC3659m f33138x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f33140z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C0581o0 f33139y = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final RunnableC3659m f33119a0 = new RunnableC3659m(this, 0);

    public v(Context context, Window window, InterfaceC3655i interfaceC3655i, Object obj) {
        AppCompatActivity appCompatActivity;
        this.f33111S = -100;
        this.k = context;
        this.f33128n = interfaceC3655i;
        this.j = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof AppCompatActivity)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    appCompatActivity = (AppCompatActivity) context;
                    break;
                }
            }
            appCompatActivity = null;
            if (appCompatActivity != null) {
                this.f33111S = ((v) appCompatActivity.getDelegate()).f33111S;
            }
        }
        if (this.f33111S == -100) {
            r.k kVar = f33090h0;
            Integer num = (Integer) kVar.getOrDefault(this.j.getClass().getName(), null);
            if (num != null) {
                this.f33111S = num.intValue();
                kVar.remove(this.j.getClass().getName());
            }
        }
        if (window != null) {
            o(window);
        }
        C3990t.d();
    }

    public static I.m p(Context context) {
        I.m mVar;
        I.m mVar2;
        if (Build.VERSION.SDK_INT >= 33 || (mVar = AbstractC3658l.f33054c) == null) {
            return null;
        }
        I.m mVarB = AbstractC3662p.b(context.getApplicationContext().getResources().getConfiguration());
        I.n nVar = mVar.f3878a;
        if (nVar.f3879a.isEmpty()) {
            mVar2 = I.m.f3877b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i7 = 0;
            while (i7 < mVarB.f3878a.f3879a.size() + nVar.f3879a.size()) {
                Locale locale = i7 < nVar.f3879a.size() ? nVar.f3879a.get(i7) : mVarB.f3878a.f3879a.get(i7 - nVar.f3879a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i7++;
            }
            mVar2 = new I.m(new I.n(I.l.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return mVar2.f3878a.f3879a.isEmpty() ? mVarB : mVar2;
    }

    public static Configuration t(Context context, int i7, I.m mVar, Configuration configuration, boolean z3) {
        int i9 = i7 != 1 ? i7 != 2 ? z3 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i9 | (configuration2.uiMode & (-49));
        if (mVar != null) {
            AbstractC3662p.d(configuration2, mVar);
        }
        return configuration2;
    }

    public final u A(int i7) {
        u[] uVarArr = this.f33104L;
        if (uVarArr == null || uVarArr.length <= i7) {
            u[] uVarArr2 = new u[i7 + 1];
            if (uVarArr != null) {
                System.arraycopy(uVarArr, 0, uVarArr2, 0, uVarArr.length);
            }
            this.f33104L = uVarArr2;
            uVarArr = uVarArr2;
        }
        u uVar = uVarArr[i7];
        if (uVar != null) {
            return uVar;
        }
        u uVar2 = new u();
        uVar2.f33076a = i7;
        uVar2.f33087n = false;
        uVarArr[i7] = uVar2;
        return uVar2;
    }

    public final void B() {
        w();
        if (this.f33099F && this.f33129o == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                this.f33129o = new C3646H((Activity) obj, this.f33100G);
            } else if (obj instanceof Dialog) {
                this.f33129o = new C3646H((Dialog) obj);
            }
            AbstractC3647a abstractC3647a = this.f33129o;
            if (abstractC3647a != null) {
                abstractC3647a.l(this.f33120b0);
            }
        }
    }

    public final void C(int i7) {
        this.f33118Z = (1 << i7) | this.f33118Z;
        if (this.f33117Y) {
            return;
        }
        View decorView = this.f33126l.getDecorView();
        RunnableC3659m runnableC3659m = this.f33119a0;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        decorView.postOnAnimation(runnableC3659m);
        this.f33117Y = true;
    }

    public final int D(Context context, int i7) {
        if (i7 == -100) {
            return -1;
        }
        if (i7 != -1) {
            if (i7 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return z(context).e();
            }
            if (i7 != 1 && i7 != 2) {
                if (i7 != 3) {
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
                if (this.f33116X == null) {
                    this.f33116X = new s(this, context);
                }
                return this.f33116X.e();
            }
        }
        return i7;
    }

    public final boolean E() {
        boolean z3 = this.f33106N;
        this.f33106N = false;
        u uVarA = A(0);
        if (uVarA.f33086m) {
            if (!z3) {
                s(uVarA, true);
            }
            return true;
        }
        AbstractC3833b abstractC3833b = this.f33135u;
        if (abstractC3833b != null) {
            abstractC3833b.a();
            return true;
        }
        B();
        AbstractC3647a abstractC3647a = this.f33129o;
        return abstractC3647a != null && abstractC3647a.b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0172, code lost:
    
        if (r3.f34359f.getCount() > 0) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F(i.u r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instruction units count: 471
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i.v.F(i.u, android.view.KeyEvent):void");
    }

    public final boolean G(u uVar, int i7, KeyEvent keyEvent) {
        MenuC3888m menuC3888m;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((uVar.k || H(uVar, keyEvent)) && (menuC3888m = uVar.f33083h) != null) {
            return menuC3888m.performShortcut(i7, keyEvent, 1);
        }
        return false;
    }

    public final boolean H(u uVar, KeyEvent keyEvent) {
        InterfaceC3981o0 interfaceC3981o0;
        InterfaceC3981o0 interfaceC3981o02;
        Resources.Theme themeNewTheme;
        InterfaceC3981o0 interfaceC3981o03;
        InterfaceC3981o0 interfaceC3981o04;
        if (this.f33109Q) {
            return false;
        }
        if (uVar.k) {
            return true;
        }
        u uVar2 = this.f33105M;
        if (uVar2 != null && uVar2 != uVar) {
            s(uVar2, false);
        }
        Window.Callback callback = this.f33126l.getCallback();
        int i7 = uVar.f33076a;
        if (callback != null) {
            uVar.f33082g = callback.onCreatePanelView(i7);
        }
        boolean z3 = i7 == 0 || i7 == 108;
        if (z3 && (interfaceC3981o04 = this.f33132r) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC3981o04;
            actionBarOverlayLayout.k();
            ((n1) actionBarOverlayLayout.f9266e).f34789l = true;
        }
        if (uVar.f33082g == null && (!z3 || !(this.f33129o instanceof C3641C))) {
            MenuC3888m menuC3888m = uVar.f33083h;
            if (menuC3888m == null || uVar.f33088o) {
                if (menuC3888m == null) {
                    Context context = this.k;
                    if ((i7 == 0 || i7 == 108) && this.f33132r != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.formal.shortsky.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(com.formal.shortsky.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme.resolveAttribute(com.formal.shortsky.R.attr.actionBarWidgetTheme, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            C3836e c3836e = new C3836e(context, 0);
                            c3836e.getTheme().setTo(themeNewTheme);
                            context = c3836e;
                        }
                    }
                    MenuC3888m menuC3888m2 = new MenuC3888m(context);
                    menuC3888m2.f34371e = this;
                    MenuC3888m menuC3888m3 = uVar.f33083h;
                    if (menuC3888m2 != menuC3888m3) {
                        if (menuC3888m3 != null) {
                            menuC3888m3.r(uVar.f33084i);
                        }
                        uVar.f33083h = menuC3888m2;
                        C3884i c3884i = uVar.f33084i;
                        if (c3884i != null) {
                            menuC3888m2.b(c3884i, menuC3888m2.f34367a);
                        }
                    }
                    if (uVar.f33083h == null) {
                        return false;
                    }
                }
                if (z3 && (interfaceC3981o02 = this.f33132r) != null) {
                    if (this.f33133s == null) {
                        this.f33133s = new Z6.a(this, 16);
                    }
                    ((ActionBarOverlayLayout) interfaceC3981o02).l(uVar.f33083h, this.f33133s);
                }
                uVar.f33083h.w();
                if (!callback.onCreatePanelMenu(i7, uVar.f33083h)) {
                    MenuC3888m menuC3888m4 = uVar.f33083h;
                    if (menuC3888m4 != null) {
                        if (menuC3888m4 != null) {
                            menuC3888m4.r(uVar.f33084i);
                        }
                        uVar.f33083h = null;
                    }
                    if (z3 && (interfaceC3981o0 = this.f33132r) != null) {
                        ((ActionBarOverlayLayout) interfaceC3981o0).l(null, this.f33133s);
                    }
                    return false;
                }
                uVar.f33088o = false;
            }
            uVar.f33083h.w();
            Bundle bundle = uVar.f33089p;
            if (bundle != null) {
                uVar.f33083h.s(bundle);
                uVar.f33089p = null;
            }
            if (!callback.onPreparePanel(0, uVar.f33082g, uVar.f33083h)) {
                if (z3 && (interfaceC3981o03 = this.f33132r) != null) {
                    ((ActionBarOverlayLayout) interfaceC3981o03).l(null, this.f33133s);
                }
                uVar.f33083h.v();
                return false;
            }
            uVar.f33083h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            uVar.f33083h.v();
        }
        uVar.k = true;
        uVar.f33085l = false;
        this.f33105M = uVar;
        return true;
    }

    public final void I() {
        if (this.f33140z) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void J() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z3 = false;
            if (this.f33124f0 != null && (A(0).f33086m || this.f33135u != null)) {
                z3 = true;
            }
            if (z3 && this.f33125g0 == null) {
                this.f33125g0 = AbstractC3663q.b(this.f33124f0, this);
            } else {
                if (z3 || (onBackInvokedCallback = this.f33125g0) == null) {
                    return;
                }
                AbstractC3663q.c(this.f33124f0, onBackInvokedCallback);
            }
        }
    }

    @Override // i.AbstractC3658l
    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.k);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof v) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // i.AbstractC3658l
    public final void b() {
        if (this.f33129o != null) {
            B();
            if (this.f33129o.f()) {
                return;
            }
            C(0);
        }
    }

    @Override // i.AbstractC3658l
    public final void d() {
        String strD;
        this.f33107O = true;
        n(false, true);
        y();
        Object obj = this.j;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strD = AbstractC0332i.d(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e2) {
                    throw new IllegalArgumentException(e2);
                }
            } catch (IllegalArgumentException unused) {
                strD = null;
            }
            if (strD != null) {
                AbstractC3647a abstractC3647a = this.f33129o;
                if (abstractC3647a == null) {
                    this.f33120b0 = true;
                } else {
                    abstractC3647a.l(true);
                }
            }
            synchronized (AbstractC3658l.f33059h) {
                AbstractC3658l.g(this);
                AbstractC3658l.f33058g.add(new WeakReference(this));
            }
        }
        this.f33110R = new Configuration(this.k.getResources().getConfiguration());
        this.f33108P = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r6.k() != false) goto L20;
     */
    @Override // m.InterfaceC3886k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(m.MenuC3888m r6) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i.v.e(m.m):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // i.AbstractC3658l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.j
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L11
            java.lang.Object r0 = i.AbstractC3658l.f33059h
            monitor-enter(r0)
            i.AbstractC3658l.g(r3)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r1
        L11:
            boolean r0 = r3.f33117Y
            if (r0 == 0) goto L20
            android.view.Window r0 = r3.f33126l
            android.view.View r0 = r0.getDecorView()
            i.m r1 = r3.f33119a0
            r0.removeCallbacks(r1)
        L20:
            r0 = 1
            r3.f33109Q = r0
            int r0 = r3.f33111S
            r1 = -100
            if (r0 == r1) goto L4d
            java.lang.Object r0 = r3.j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L4d
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L4d
            r.k r0 = i.v.f33090h0
            java.lang.Object r1 = r3.j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f33111S
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L5c
        L4d:
            r.k r0 = i.v.f33090h0
            java.lang.Object r1 = r3.j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L5c:
            i.a r0 = r3.f33129o
            if (r0 == 0) goto L63
            r0.h()
        L63:
            i.s r0 = r3.f33115W
            if (r0 == 0) goto L6a
            r0.c()
        L6a:
            i.s r0 = r3.f33116X
            if (r0 == 0) goto L71
            r0.c()
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i.v.f():void");
    }

    @Override // i.AbstractC3658l
    public final boolean h(int i7) {
        if (i7 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i7 = 108;
        } else if (i7 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i7 = 109;
        }
        if (this.f33102J && i7 == 108) {
            return false;
        }
        if (this.f33099F && i7 == 1) {
            this.f33099F = false;
        }
        if (i7 == 1) {
            I();
            this.f33102J = true;
            return true;
        }
        if (i7 == 2) {
            I();
            this.f33097D = true;
            return true;
        }
        if (i7 == 5) {
            I();
            this.f33098E = true;
            return true;
        }
        if (i7 == 10) {
            I();
            this.H = true;
            return true;
        }
        if (i7 == 108) {
            I();
            this.f33099F = true;
            return true;
        }
        if (i7 != 109) {
            return this.f33126l.requestFeature(i7);
        }
        I();
        this.f33100G = true;
        return true;
    }

    @Override // i.AbstractC3658l
    public final void i(int i7) {
        w();
        ViewGroup viewGroup = (ViewGroup) this.f33094A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.k).inflate(i7, viewGroup);
        this.f33127m.a(this.f33126l.getCallback());
    }

    @Override // i.AbstractC3658l
    public final void j(View view) {
        w();
        ViewGroup viewGroup = (ViewGroup) this.f33094A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f33127m.a(this.f33126l.getCallback());
    }

    @Override // i.AbstractC3658l
    public final void k(View view, ViewGroup.LayoutParams layoutParams) {
        w();
        ViewGroup viewGroup = (ViewGroup) this.f33094A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f33127m.a(this.f33126l.getCallback());
    }

    @Override // i.AbstractC3658l
    public final void l(CharSequence charSequence) {
        this.f33131q = charSequence;
        InterfaceC3981o0 interfaceC3981o0 = this.f33132r;
        if (interfaceC3981o0 != null) {
            interfaceC3981o0.setWindowTitle(charSequence);
            return;
        }
        AbstractC3647a abstractC3647a = this.f33129o;
        if (abstractC3647a != null) {
            abstractC3647a.o(charSequence);
            return;
        }
        TextView textView = this.f33095B;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ab  */
    /* JADX WARN: Type inference failed for: r2v1, types: [i.i, java.lang.Object] */
    @Override // i.AbstractC3658l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final l.AbstractC3833b m(l.InterfaceC3832a r9) {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i.v.m(l.a):l.b");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean n(boolean r17, boolean r18) {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i.v.n(boolean, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(android.view.Window r8) {
        /*
            r7 = this;
            android.view.Window r0 = r7.f33126l
            java.lang.String r1 = "AppCompat has already installed itself into the Window"
            if (r0 != 0) goto L80
            android.view.Window$Callback r0 = r8.getCallback()
            boolean r2 = r0 instanceof i.r
            if (r2 != 0) goto L7a
            i.r r1 = new i.r
            r1.<init>(r7, r0)
            r7.f33127m = r1
            r8.setCallback(r1)
            int[] r0 = i.v.f33091i0
            android.content.Context r1 = r7.k
            r2 = 0
            android.content.res.TypedArray r0 = r1.obtainStyledAttributes(r2, r0)
            r3 = 0
            boolean r4 = r0.hasValue(r3)
            if (r4 == 0) goto L3f
            int r3 = r0.getResourceId(r3, r3)
            if (r3 == 0) goto L3f
            n.t r4 = n.C3990t.a()
            monitor-enter(r4)
            n.P0 r5 = r4.f34820a     // Catch: java.lang.Throwable -> L3c
            r6 = 1
            android.graphics.drawable.Drawable r1 = r5.d(r1, r3, r6)     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)
            goto L40
        L3c:
            r8 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r8
        L3f:
            r1 = r2
        L40:
            if (r1 == 0) goto L45
            r8.setBackgroundDrawable(r1)
        L45:
            r0.recycle()
            r7.f33126l = r8
            int r8 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r8 < r0) goto L79
            android.window.OnBackInvokedDispatcher r8 = r7.f33124f0
            if (r8 != 0) goto L79
            if (r8 == 0) goto L5f
            android.window.OnBackInvokedCallback r0 = r7.f33125g0
            if (r0 == 0) goto L5f
            i.AbstractC3663q.c(r8, r0)
            r7.f33125g0 = r2
        L5f:
            java.lang.Object r8 = r7.j
            boolean r0 = r8 instanceof android.app.Activity
            if (r0 == 0) goto L74
            android.app.Activity r8 = (android.app.Activity) r8
            android.view.Window r0 = r8.getWindow()
            if (r0 == 0) goto L74
            android.window.OnBackInvokedDispatcher r8 = i.AbstractC3663q.a(r8)
            r7.f33124f0 = r8
            goto L76
        L74:
            r7.f33124f0 = r2
        L76:
            r7.J()
        L79:
            return
        L7a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r1)
            throw r8
        L80:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: i.v.o(android.view.Window):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r0v9, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v3 */
    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View c3937e;
        ?? r82;
        String attributeValue = str;
        byte b8 = 4;
        View view2 = null;
        if (this.f33123e0 == null) {
            int[] iArr = h.a.j;
            Context context2 = this.k;
            String string = context2.obtainStyledAttributes(iArr).getString(116);
            if (string == null) {
                this.f33123e0 = new z();
            } else {
                try {
                    this.f33123e0 = (z) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f33123e0 = new z();
                }
            }
        }
        z zVar = this.f33123e0;
        int i7 = p1.f34793a;
        zVar.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.a.f32499y, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        Context c3836e = (resourceId == 0 || ((context instanceof C3836e) && ((C3836e) context).f34045a == resourceId)) ? context : new C3836e(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b8 = !attributeValue.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b8 = !attributeValue.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b8 = !attributeValue.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b8 = !attributeValue.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!attributeValue.equals("ImageButton")) {
                    b8 = -1;
                }
                break;
            case -658531749:
                b8 = !attributeValue.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b8 = !attributeValue.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b8 = !attributeValue.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b8 = !attributeValue.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b8 = !attributeValue.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b8 = !attributeValue.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b8 = !attributeValue.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b8 = !attributeValue.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b8 = !attributeValue.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b8 = -1;
                break;
        }
        switch (b8) {
            case 0:
                c3937e = new C3937E(c3836e, attributeSet);
                break;
            case 1:
                c3937e = new C3984q(c3836e, attributeSet);
                break;
            case 2:
                c3937e = new C3933A(c3836e, attributeSet);
                break;
            case 3:
                c3937e = zVar.e(c3836e, attributeSet);
                break;
            case 4:
                c3937e = new C4000y(c3836e, attributeSet, com.formal.shortsky.R.attr.imageButtonStyle);
                break;
            case 5:
                c3937e = new C3939G(c3836e, attributeSet);
                break;
            case 6:
                c3937e = new C3951T(c3836e, attributeSet);
                break;
            case 7:
                c3937e = zVar.d(c3836e, attributeSet);
                break;
            case 8:
                c3937e = new C3977m0(c3836e, attributeSet);
                break;
            case 9:
                c3937e = new AppCompatImageView(c3836e, attributeSet);
                break;
            case 10:
                c3937e = zVar.a(c3836e, attributeSet);
                break;
            case 11:
                c3937e = zVar.c(c3836e, attributeSet);
                break;
            case 12:
                c3937e = new C3994v(c3836e, attributeSet, com.formal.shortsky.R.attr.editTextStyle);
                break;
            case 13:
                c3937e = zVar.b(c3836e, attributeSet);
                break;
            default:
                c3937e = null;
                break;
        }
        if (c3937e == null && context != c3836e) {
            Object[] objArr = zVar.f33155a;
            if (attributeValue.equals(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW)) {
                attributeValue = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = c3836e;
                objArr[1] = attributeSet;
                if (-1 == attributeValue.indexOf(46)) {
                    int i9 = 0;
                    while (true) {
                        String[] strArr = z.f33153g;
                        if (i9 < 3) {
                            View viewF = zVar.f(c3836e, attributeValue, strArr[i9]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i9++;
                            }
                        }
                    }
                } else {
                    View viewF2 = zVar.f(c3836e, attributeValue, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            c3937e = view2;
        }
        if (c3937e != null) {
            Context context3 = c3937e.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                if (c3937e.hasOnClickListeners()) {
                    TypedArray typedArrayObtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, z.f33149c);
                    String string2 = typedArrayObtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        c3937e.setOnClickListener(new y(c3937e, string2));
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes3 = c3836e.obtainStyledAttributes(attributeSet, z.f33150d);
                if (typedArrayObtainStyledAttributes3.hasValue(0)) {
                    boolean z3 = typedArrayObtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
                    r82 = 0;
                    new N(com.formal.shortsky.R.id.tag_accessibility_heading, Boolean.class, 0, 28, 2).i(c3937e, Boolean.valueOf(z3));
                } else {
                    r82 = 0;
                }
                typedArrayObtainStyledAttributes3.recycle();
                ?? ObtainStyledAttributes = c3836e.obtainStyledAttributes(attributeSet, z.f33151e);
                if (ObtainStyledAttributes.hasValue(r82)) {
                    AbstractC0561e0.q(c3937e, ObtainStyledAttributes.getString(r82));
                }
                ObtainStyledAttributes.recycle();
                ?? ObtainStyledAttributes2 = c3836e.obtainStyledAttributes(attributeSet, z.f33152f);
                if (ObtainStyledAttributes2.hasValue(r82)) {
                    boolean z7 = ObtainStyledAttributes2.getBoolean(r82, r82);
                    WeakHashMap weakHashMap3 = AbstractC0561e0.f5514a;
                    new N(com.formal.shortsky.R.id.tag_screen_reader_focusable, Boolean.class, r82 == true ? 1 : 0, 28, 0).i(c3937e, Boolean.valueOf(z7));
                }
                ObtainStyledAttributes2.recycle();
            }
        }
        return c3937e;
    }

    public final void q(int i7, u uVar, MenuC3888m menuC3888m) {
        if (menuC3888m == null) {
            if (uVar == null && i7 >= 0) {
                u[] uVarArr = this.f33104L;
                if (i7 < uVarArr.length) {
                    uVar = uVarArr[i7];
                }
            }
            if (uVar != null) {
                menuC3888m = uVar.f33083h;
            }
        }
        if ((uVar == null || uVar.f33086m) && !this.f33109Q) {
            r rVar = this.f33127m;
            Window.Callback callback = this.f33126l.getCallback();
            rVar.getClass();
            try {
                rVar.f33070e = true;
                callback.onPanelClosed(i7, menuC3888m);
            } finally {
                rVar.f33070e = false;
            }
        }
    }

    public final void r(MenuC3888m menuC3888m) {
        C3968i c3968i;
        if (this.f33103K) {
            return;
        }
        this.f33103K = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f33132r;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((n1) actionBarOverlayLayout.f9266e).f34780a.f9388a;
        if (actionMenuView != null && (c3968i = actionMenuView.f9291t) != null) {
            c3968i.j();
            C3960e c3960e = c3968i.f34737t;
            if (c3960e != null && c3960e.b()) {
                c3960e.f34440i.dismiss();
            }
        }
        Window.Callback callback = this.f33126l.getCallback();
        if (callback != null && !this.f33109Q) {
            callback.onPanelClosed(108, menuC3888m);
        }
        this.f33103K = false;
    }

    public final void s(u uVar, boolean z3) {
        t tVar;
        InterfaceC3981o0 interfaceC3981o0;
        if (z3 && uVar.f33076a == 0 && (interfaceC3981o0 = this.f33132r) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC3981o0;
            actionBarOverlayLayout.k();
            if (((n1) actionBarOverlayLayout.f9266e).f34780a.q()) {
                r(uVar.f33083h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.k.getSystemService("window");
        if (windowManager != null && uVar.f33086m && (tVar = uVar.f33080e) != null) {
            windowManager.removeView(tVar);
            if (z3) {
                q(uVar.f33076a, uVar, null);
            }
        }
        uVar.k = false;
        uVar.f33085l = false;
        uVar.f33086m = false;
        uVar.f33081f = null;
        uVar.f33087n = true;
        if (this.f33105M == uVar) {
            this.f33105M = null;
        }
        if (uVar.f33076a == 0) {
            J();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean u(android.view.KeyEvent r7) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i.v.u(android.view.KeyEvent):boolean");
    }

    public final void v(int i7) {
        u uVarA = A(i7);
        if (uVarA.f33083h != null) {
            Bundle bundle = new Bundle();
            uVarA.f33083h.t(bundle);
            if (bundle.size() > 0) {
                uVarA.f33089p = bundle;
            }
            uVarA.f33083h.w();
            uVarA.f33083h.clear();
        }
        uVarA.f33088o = true;
        uVarA.f33087n = true;
        if ((i7 == 108 || i7 == 0) && this.f33132r != null) {
            u uVarA2 = A(0);
            uVarA2.k = false;
            H(uVarA2, null);
        }
    }

    public final void w() {
        ViewGroup viewGroup;
        if (this.f33140z) {
            return;
        }
        int[] iArr = h.a.j;
        Context context = this.k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            h(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            h(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            h(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            h(10);
        }
        this.f33101I = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        y();
        this.f33126l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.f33102J) {
            viewGroup = this.H ? (ViewGroup) layoutInflaterFrom.inflate(com.formal.shortsky.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.formal.shortsky.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f33101I) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.formal.shortsky.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.f33100G = false;
            this.f33099F = false;
        } else if (this.f33099F) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.formal.shortsky.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C3836e(context, typedValue.resourceId) : context).inflate(com.formal.shortsky.R.layout.abc_screen_toolbar, (ViewGroup) null);
            InterfaceC3981o0 interfaceC3981o0 = (InterfaceC3981o0) viewGroup.findViewById(com.formal.shortsky.R.id.decor_content_parent);
            this.f33132r = interfaceC3981o0;
            interfaceC3981o0.setWindowCallback(this.f33126l.getCallback());
            if (this.f33100G) {
                ((ActionBarOverlayLayout) this.f33132r).j(109);
            }
            if (this.f33097D) {
                ((ActionBarOverlayLayout) this.f33132r).j(2);
            }
            if (this.f33098E) {
                ((ActionBarOverlayLayout) this.f33132r).j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f33099F + ", windowActionBarOverlay: " + this.f33100G + ", android:windowIsFloating: " + this.f33101I + ", windowActionModeOverlay: " + this.H + ", windowNoTitle: " + this.f33102J + " }");
        }
        C3660n c3660n = new C3660n(this);
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        S.u(viewGroup, c3660n);
        if (this.f33132r == null) {
            this.f33095B = (TextView) viewGroup.findViewById(com.formal.shortsky.R.id.title);
        }
        Method method = r1.f34806a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, null);
        } catch (IllegalAccessException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e10) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e10);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.formal.shortsky.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f33126l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f33126l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new C3303a(this, 7));
        this.f33094A = viewGroup;
        Object obj = this.j;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f33131q;
        if (!TextUtils.isEmpty(title)) {
            InterfaceC3981o0 interfaceC3981o02 = this.f33132r;
            if (interfaceC3981o02 != null) {
                interfaceC3981o02.setWindowTitle(title);
            } else {
                AbstractC3647a abstractC3647a = this.f33129o;
                if (abstractC3647a != null) {
                    abstractC3647a.o(title);
                } else {
                    TextView textView = this.f33095B;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f33094A.findViewById(R.id.content);
        View decorView = this.f33126l.getDecorView();
        contentFrameLayout2.f9308g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f33140z = true;
        u uVarA = A(0);
        if (this.f33109Q || uVarA.f33083h != null) {
            return;
        }
        C(108);
    }

    @Override // m.InterfaceC3886k
    public final boolean x(MenuC3888m menuC3888m, MenuItem menuItem) {
        u uVar;
        Window.Callback callback = this.f33126l.getCallback();
        if (callback != null && !this.f33109Q) {
            MenuC3888m menuC3888mK = menuC3888m.k();
            u[] uVarArr = this.f33104L;
            int length = uVarArr != null ? uVarArr.length : 0;
            int i7 = 0;
            while (true) {
                if (i7 < length) {
                    uVar = uVarArr[i7];
                    if (uVar != null && uVar.f33083h == menuC3888mK) {
                        break;
                    }
                    i7++;
                } else {
                    uVar = null;
                    break;
                }
            }
            if (uVar != null) {
                return callback.onMenuItemSelected(uVar.f33076a, menuItem);
            }
        }
        return false;
    }

    public final void y() {
        if (this.f33126l == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                o(((Activity) obj).getWindow());
            }
        }
        if (this.f33126l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final I2.b z(Context context) {
        if (this.f33115W == null) {
            if (a2.f.f9074e == null) {
                Context applicationContext = context.getApplicationContext();
                a2.f.f9074e = new a2.f(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f33115W = new s(this, a2.f.f9074e);
        }
        return this.f33115W;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
