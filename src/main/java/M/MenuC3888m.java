package m;

import M.AbstractC0565g0;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: m.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class MenuC3888m implements Menu {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f34366y = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f34368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC3886k f34371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f34372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f34373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f34374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f34375i;
    public final ArrayList j;
    public boolean k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f34377m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f34378n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f34379o;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public C3890o f34386v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f34388x;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f34376l = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f34380p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f34381q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f34382r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f34383s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f34384t = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList f34385u = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f34387w = false;

    public MenuC3888m(Context context) {
        boolean zB;
        boolean z3 = false;
        this.f34367a = context;
        Resources resources = context.getResources();
        this.f34368b = resources;
        this.f34372f = new ArrayList();
        this.f34373g = new ArrayList();
        this.f34374h = true;
        this.f34375i = new ArrayList();
        this.j = new ArrayList();
        this.k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            if (Build.VERSION.SDK_INT >= 28) {
                zB = AbstractC0565g0.b(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zB = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zB) {
                z3 = true;
            }
        }
        this.f34370d = z3;
    }

    public final C3890o a(int i7, int i9, int i10, CharSequence charSequence) {
        int i11;
        int i12 = ((-65536) & i10) >> 16;
        if (i12 < 0 || i12 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i13 = (f34366y[i12] << 16) | (65535 & i10);
        C3890o c3890o = new C3890o(this, i7, i9, i10, i13, charSequence, this.f34376l);
        ArrayList arrayList = this.f34372f;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i11 = 0;
                break;
            }
            if (((C3890o) arrayList.get(size)).f34398d <= i13) {
                i11 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i11, c3890o);
        p(true);
        return c3890o;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i7, int i9, int i10, ComponentName componentName, Intent[] intentArr, Intent intent, int i11, MenuItem[] menuItemArr) {
        int i12;
        PackageManager packageManager = this.f34367a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i11 & 1) == 0) {
            removeGroup(i7);
        }
        for (int i13 = 0; i13 < size; i13++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i13);
            int i14 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i14 < 0 ? intent : intentArr[i14]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            C3890o c3890oA = a(i7, i9, i10, resolveInfo.loadLabel(packageManager));
            c3890oA.setIcon(resolveInfo.loadIcon(packageManager));
            c3890oA.f34401g = intent2;
            if (menuItemArr != null && (i12 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i12] = c3890oA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(InterfaceC3901z interfaceC3901z, Context context) {
        this.f34385u.add(new WeakReference(interfaceC3901z));
        interfaceC3901z.c(context, this);
        this.k = true;
    }

    public final void c(boolean z3) {
        if (this.f34383s) {
            return;
        }
        this.f34383s = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f34385u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC3901z interfaceC3901z = (InterfaceC3901z) weakReference.get();
            if (interfaceC3901z == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC3901z.a(this, z3);
            }
        }
        this.f34383s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        C3890o c3890o = this.f34386v;
        if (c3890o != null) {
            d(c3890o);
        }
        this.f34372f.clear();
        p(true);
    }

    public final void clearHeader() {
        this.f34378n = null;
        this.f34377m = null;
        this.f34379o = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(C3890o c3890o) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f34385u;
        boolean zG = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f34386v == c3890o) {
            w();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                InterfaceC3901z interfaceC3901z = (InterfaceC3901z) weakReference.get();
                if (interfaceC3901z != null) {
                    zG = interfaceC3901z.g(c3890o);
                    if (zG) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            v();
            if (zG) {
                this.f34386v = null;
            }
        }
        return zG;
    }

    public boolean e(MenuC3888m menuC3888m, MenuItem menuItem) {
        InterfaceC3886k interfaceC3886k = this.f34371e;
        return interfaceC3886k != null && interfaceC3886k.x(menuC3888m, menuItem);
    }

    public boolean f(C3890o c3890o) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f34385u;
        boolean zF = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC3901z interfaceC3901z = (InterfaceC3901z) weakReference.get();
            if (interfaceC3901z != null) {
                zF = interfaceC3901z.f(c3890o);
                if (zF) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        v();
        if (zF) {
            this.f34386v = c3890o;
        }
        return zF;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i7) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f34372f;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C3890o c3890o = (C3890o) arrayList.get(i9);
            if (c3890o.f34395a == i7) {
                return c3890o;
            }
            if (c3890o.hasSubMenu() && (menuItemFindItem = c3890o.f34407o.findItem(i7)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final C3890o g(int i7, KeyEvent keyEvent) {
        ArrayList arrayList = this.f34384t;
        arrayList.clear();
        h(arrayList, i7, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (C3890o) arrayList.get(0);
        }
        boolean zN = n();
        for (int i9 = 0; i9 < size; i9++) {
            C3890o c3890o = (C3890o) arrayList.get(i9);
            char c5 = zN ? c3890o.j : c3890o.f34402h;
            char[] cArr = keyData.meta;
            if ((c5 == cArr[0] && (metaState & 2) == 0) || ((c5 == cArr[2] && (metaState & 2) != 0) || (zN && c5 == '\b' && i7 == 67))) {
                return c3890o;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i7) {
        return (MenuItem) this.f34372f.get(i7);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(java.util.ArrayList r17, int r18, android.view.KeyEvent r19) {
        /*
            r16 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r16.n()
            int r4 = r19.getModifiers()
            android.view.KeyCharacterMap$KeyData r5 = new android.view.KeyCharacterMap$KeyData
            r5.<init>()
            boolean r6 = r2.getKeyData(r5)
            r7 = 67
            if (r6 != 0) goto L1e
            if (r1 == r7) goto L1e
            return
        L1e:
            r6 = r16
            java.util.ArrayList r8 = r6.f34372f
            int r9 = r8.size()
            r10 = 0
            r11 = r10
        L28:
            if (r11 >= r9) goto L7a
            java.lang.Object r12 = r8.get(r11)
            m.o r12 = (m.C3890o) r12
            boolean r13 = r12.hasSubMenu()
            if (r13 == 0) goto L3b
            m.F r13 = r12.f34407o
            r13.h(r0, r1, r2)
        L3b:
            if (r3 == 0) goto L40
            char r13 = r12.j
            goto L42
        L40:
            char r13 = r12.f34402h
        L42:
            if (r3 == 0) goto L47
            int r14 = r12.k
            goto L49
        L47:
            int r14 = r12.f34403i
        L49:
            r15 = 69647(0x1100f, float:9.7596E-41)
            r7 = r4 & r15
            r14 = r14 & r15
            if (r7 != r14) goto L69
            if (r13 == 0) goto L69
            char[] r7 = r5.meta
            char r14 = r7[r10]
            if (r13 == r14) goto L6c
            r14 = 2
            char r7 = r7[r14]
            if (r13 == r7) goto L6c
            if (r3 == 0) goto L69
            r7 = 8
            if (r13 != r7) goto L69
            r7 = 67
            if (r1 != r7) goto L77
            goto L6e
        L69:
            r7 = 67
            goto L77
        L6c:
            r7 = 67
        L6e:
            boolean r13 = r12.isEnabled()
            if (r13 == 0) goto L77
            r0.add(r12)
        L77:
            int r11 = r11 + 1
            goto L28
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m.MenuC3888m.h(java.util.ArrayList, int, android.view.KeyEvent):void");
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f34388x) {
            return true;
        }
        ArrayList arrayList = this.f34372f;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (((C3890o) arrayList.get(i7)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList arrayListL = l();
        if (this.k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f34385u;
            boolean zH = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                InterfaceC3901z interfaceC3901z = (InterfaceC3901z) weakReference.get();
                if (interfaceC3901z == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zH |= interfaceC3901z.h();
                }
            }
            ArrayList arrayList = this.f34375i;
            ArrayList arrayList2 = this.j;
            if (zH) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListL.size();
                for (int i7 = 0; i7 < size; i7++) {
                    C3890o c3890o = (C3890o) arrayListL.get(i7);
                    if (c3890o.f()) {
                        arrayList.add(c3890o);
                    } else {
                        arrayList2.add(c3890o);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(l());
            }
            this.k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i7, KeyEvent keyEvent) {
        return g(i7, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public MenuC3888m k() {
        return this;
    }

    public final ArrayList l() {
        boolean z3 = this.f34374h;
        ArrayList arrayList = this.f34373g;
        if (!z3) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f34372f;
        int size = arrayList2.size();
        for (int i7 = 0; i7 < size; i7++) {
            C3890o c3890o = (C3890o) arrayList2.get(i7);
            if (c3890o.isVisible()) {
                arrayList.add(c3890o);
            }
        }
        this.f34374h = false;
        this.k = true;
        return arrayList;
    }

    public boolean m() {
        return this.f34387w;
    }

    public boolean n() {
        return this.f34369c;
    }

    public boolean o() {
        return this.f34370d;
    }

    public final void p(boolean z3) {
        if (this.f34380p) {
            this.f34381q = true;
            if (z3) {
                this.f34382r = true;
                return;
            }
            return;
        }
        if (z3) {
            this.f34374h = true;
            this.k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f34385u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC3901z interfaceC3901z = (InterfaceC3901z) weakReference.get();
            if (interfaceC3901z == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC3901z.e();
            }
        }
        v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i7, int i9) {
        return q(findItem(i7), null, i9);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i7, KeyEvent keyEvent, int i9) {
        C3890o c3890oG = g(i7, keyEvent);
        boolean zQ = c3890oG != null ? q(c3890oG, null, i9) : false;
        if ((i9 & 2) != 0) {
            c(true);
        }
        return zQ;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean q(android.view.MenuItem r7, m.InterfaceC3901z r8, int r9) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m.MenuC3888m.q(android.view.MenuItem, m.z, int):boolean");
    }

    public final void r(InterfaceC3901z interfaceC3901z) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f34385u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC3901z interfaceC3901z2 = (InterfaceC3901z) weakReference.get();
            if (interfaceC3901z2 == null || interfaceC3901z2 == interfaceC3901z) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i7) {
        ArrayList arrayList = this.f34372f;
        int size = arrayList.size();
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (((C3890o) arrayList.get(i10)).f34396b == i7) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            int size2 = arrayList.size() - i10;
            while (true) {
                int i11 = i9 + 1;
                if (i9 >= size2 || ((C3890o) arrayList.get(i10)).f34396b != i7) {
                    break;
                }
                if (i10 >= 0) {
                    ArrayList arrayList2 = this.f34372f;
                    if (i10 < arrayList2.size()) {
                        arrayList2.remove(i10);
                    }
                }
                i9 = i11;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i7) {
        ArrayList arrayList = this.f34372f;
        int size = arrayList.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                i9 = -1;
                break;
            } else if (((C3890o) arrayList.get(i9)).f34395a == i7) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 >= 0) {
            ArrayList arrayList2 = this.f34372f;
            if (i9 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i9);
            p(true);
        }
    }

    public final void s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = this.f34372f.size();
        for (int i7 = 0; i7 < size; i7++) {
            MenuItem item = getItem(i7);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC3875F) item.getSubMenu()).s(bundle);
            }
        }
        int i9 = bundle.getInt("android:menu:expandedactionview");
        if (i9 <= 0 || (menuItemFindItem = findItem(i9)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i7, boolean z3, boolean z7) {
        ArrayList arrayList = this.f34372f;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C3890o c3890o = (C3890o) arrayList.get(i9);
            if (c3890o.f34396b == i7) {
                c3890o.f34416x = (c3890o.f34416x & (-5)) | (z7 ? 4 : 0);
                c3890o.setCheckable(z3);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z3) {
        this.f34387w = z3;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i7, boolean z3) {
        ArrayList arrayList = this.f34372f;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C3890o c3890o = (C3890o) arrayList.get(i9);
            if (c3890o.f34396b == i7) {
                c3890o.setEnabled(z3);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i7, boolean z3) {
        ArrayList arrayList = this.f34372f;
        int size = arrayList.size();
        boolean z7 = false;
        for (int i9 = 0; i9 < size; i9++) {
            C3890o c3890o = (C3890o) arrayList.get(i9);
            if (c3890o.f34396b == i7) {
                int i10 = c3890o.f34416x;
                int i11 = (i10 & (-9)) | (z3 ? 0 : 8);
                c3890o.f34416x = i11;
                if (i10 != i11) {
                    z7 = true;
                }
            }
        }
        if (z7) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z3) {
        this.f34369c = z3;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f34372f.size();
    }

    public final void t(Bundle bundle) {
        int size = this.f34372f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i7 = 0; i7 < size; i7++) {
            MenuItem item = getItem(i7);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC3875F) item.getSubMenu()).t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void u(int i7, CharSequence charSequence, int i9, Drawable drawable, View view) {
        if (view != null) {
            this.f34379o = view;
            this.f34377m = null;
            this.f34378n = null;
        } else {
            if (i7 > 0) {
                this.f34377m = this.f34368b.getText(i7);
            } else if (charSequence != null) {
                this.f34377m = charSequence;
            }
            if (i9 > 0) {
                this.f34378n = C.h.getDrawable(this.f34367a, i9);
            } else if (drawable != null) {
                this.f34378n = drawable;
            }
            this.f34379o = null;
        }
        p(false);
    }

    public final void v() {
        this.f34380p = false;
        if (this.f34381q) {
            this.f34381q = false;
            p(this.f34382r);
        }
    }

    public final void w() {
        if (this.f34380p) {
            return;
        }
        this.f34380p = true;
        this.f34381q = false;
        this.f34382r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i7) {
        return a(0, 0, 0, this.f34368b.getString(i7));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i7) {
        return addSubMenu(0, 0, 0, this.f34368b.getString(i7));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i7, int i9, int i10, CharSequence charSequence) {
        return a(i7, i9, i10, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i7, int i9, int i10, CharSequence charSequence) {
        C3890o c3890oA = a(i7, i9, i10, charSequence);
        SubMenuC3875F subMenuC3875F = new SubMenuC3875F(this.f34367a, this, c3890oA);
        c3890oA.f34407o = subMenuC3875F;
        subMenuC3875F.setHeaderTitle(c3890oA.f34399e);
        return subMenuC3875F;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i7, int i9, int i10, int i11) {
        return a(i7, i9, i10, this.f34368b.getString(i11));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i7, int i9, int i10, int i11) {
        return addSubMenu(i7, i9, i10, this.f34368b.getString(i11));
    }
}
