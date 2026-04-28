package androidx.fragment.app;

import android.util.Log;
import androidx.view.Lifecycle;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0749a extends v0 implements InterfaceC0760f0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AbstractC0766i0 f9987q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f9988r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9989s;

    public C0749a(AbstractC0766i0 abstractC0766i0) {
        abstractC0766i0.I();
        T t10 = abstractC0766i0.f10067w;
        if (t10 != null) {
            t10.f9971b.getClassLoader();
        }
        this.f10162a = new ArrayList();
        this.f10174o = false;
        this.f9989s = -1;
        this.f9987q = abstractC0766i0;
    }

    @Override // androidx.fragment.app.InterfaceC0760f0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f10168g) {
            return true;
        }
        this.f9987q.f10050d.add(this);
        return true;
    }

    @Override // androidx.fragment.app.v0
    public final void c(int i7, Fragment fragment, String str, int i9) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            t0.d.c(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb2 = new StringBuilder("Can't change tag of fragment ");
                sb2.append(fragment);
                sb2.append(": was ");
                throw new IllegalStateException(Z1.a.m(sb2, fragment.mTag, " now ", str));
            }
            fragment.mTag = str;
        }
        if (i7 != 0) {
            if (i7 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i10 = fragment.mFragmentId;
            if (i10 != 0 && i10 != i7) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i7);
            }
            fragment.mFragmentId = i7;
            fragment.mContainerId = i7;
        }
        b(new u0(fragment, i9));
        fragment.mFragmentManager = this.f9987q;
    }

    public final void e(int i7) {
        if (this.f10168g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i7);
            }
            ArrayList arrayList = this.f10162a;
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                u0 u0Var = (u0) arrayList.get(i9);
                Fragment fragment = u0Var.f10153b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i7;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Bump nesting of " + u0Var.f10153b + " to " + u0Var.f10153b.mBackStackNesting);
                    }
                }
            }
        }
    }

    public final void f() {
        ArrayList arrayList = this.f10162a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            u0 u0Var = (u0) arrayList.get(size);
            if (u0Var.f10154c) {
                if (u0Var.f10152a == 8) {
                    u0Var.f10154c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i7 = u0Var.f10153b.mContainerId;
                    u0Var.f10152a = 2;
                    u0Var.f10154c = false;
                    for (int i9 = size - 1; i9 >= 0; i9--) {
                        u0 u0Var2 = (u0) arrayList.get(i9);
                        if (u0Var2.f10154c && u0Var2.f10153b.mContainerId == i7) {
                            arrayList.remove(i9);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public final int g() {
        return h(false, true);
    }

    public final int h(boolean z3, boolean z7) {
        if (this.f9988r) {
            throw new IllegalStateException("commit already called");
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new F0());
            i("  ", printWriter, true);
            printWriter.close();
        }
        this.f9988r = true;
        boolean z10 = this.f10168g;
        AbstractC0766i0 abstractC0766i0 = this.f9987q;
        if (z10) {
            this.f9989s = abstractC0766i0.k.getAndIncrement();
        } else {
            this.f9989s = -1;
        }
        if (z7) {
            abstractC0766i0.x(this, z3);
        }
        return this.f9989s;
    }

    public final void i(String str, PrintWriter printWriter, boolean z3) {
        String str2;
        if (z3) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f10169h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f9989s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f9988r);
            if (this.f10167f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f10167f));
            }
            if (this.f10163b != 0 || this.f10164c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f10163b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f10164c));
            }
            if (this.f10165d != 0 || this.f10166e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f10165d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f10166e));
            }
            if (this.f10170i != 0 || this.j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f10170i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (this.k != 0 || this.f10171l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f10171l);
            }
        }
        ArrayList arrayList = this.f10162a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            u0 u0Var = (u0) arrayList.get(i7);
            switch (u0Var.f10152a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + u0Var.f10152a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i7);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(u0Var.f10153b);
            if (z3) {
                if (u0Var.f10155d != 0 || u0Var.f10156e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(u0Var.f10155d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(u0Var.f10156e));
                }
                if (u0Var.f10157f != 0 || u0Var.f10158g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(u0Var.f10157f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(u0Var.f10158g));
                }
            }
        }
    }

    public final C0749a j(Fragment fragment) {
        AbstractC0766i0 abstractC0766i0 = fragment.mFragmentManager;
        if (abstractC0766i0 == null || abstractC0766i0 == this.f9987q) {
            b(new u0(fragment, 3));
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public final C0749a k(Fragment fragment, Lifecycle.State state) {
        AbstractC0766i0 abstractC0766i0 = fragment.mFragmentManager;
        AbstractC0766i0 abstractC0766i02 = this.f9987q;
        if (abstractC0766i0 != abstractC0766i02) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + abstractC0766i02);
        }
        if (state == Lifecycle.State.INITIALIZED && fragment.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + " after the Fragment has been created");
        }
        if (state == Lifecycle.State.DESTROYED) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
        u0 u0Var = new u0();
        u0Var.f10152a = 10;
        u0Var.f10153b = fragment;
        u0Var.f10154c = false;
        u0Var.f10159h = fragment.mMaxState;
        u0Var.f10160i = state;
        b(u0Var);
        return this;
    }

    public final C0749a l(ShortPlayFragment shortPlayFragment) {
        AbstractC0766i0 abstractC0766i0 = shortPlayFragment.mFragmentManager;
        if (abstractC0766i0 == null || abstractC0766i0 == this.f9987q) {
            b(new u0(shortPlayFragment, 5));
            return this;
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + shortPlayFragment.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f9989s >= 0) {
            sb2.append(" #");
            sb2.append(this.f9989s);
        }
        if (this.f10169h != null) {
            sb2.append(" ");
            sb2.append(this.f10169h);
        }
        sb2.append("}");
        return sb2.toString();
    }
}
