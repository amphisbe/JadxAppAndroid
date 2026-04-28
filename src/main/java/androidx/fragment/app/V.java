package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import s0.AbstractC4400a;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class V implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0766i0 f9976a;

    public V(AbstractC0766i0 abstractC0766i0) {
        this.f9976a = abstractC0766i0;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        r0 r0VarG;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        AbstractC0766i0 abstractC0766i0 = this.f9976a;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, abstractC0766i0);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC4400a.f37196a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        String string = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue != null) {
            try {
                zIsAssignableFrom = Fragment.class.isAssignableFrom(C0752b0.a(context.getClassLoader(), attributeValue));
            } catch (ClassNotFoundException unused) {
                zIsAssignableFrom = false;
            }
            if (zIsAssignableFrom) {
                int id = view != null ? view.getId() : 0;
                if (id == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                Fragment fragment = resourceId != -1 ? abstractC0766i0.C(resourceId) : null;
                if (fragment == null && string != null) {
                    fragment = abstractC0766i0.D(string);
                }
                if (fragment == null && id != -1) {
                    fragment = abstractC0766i0.C(id);
                }
                if (fragment == null) {
                    C0752b0 c0752b0I = abstractC0766i0.I();
                    context.getClassLoader();
                    fragment = Fragment.instantiate(c0752b0I.f10004a.f10067w.f9971b, attributeValue, null);
                    fragment.mFromLayout = true;
                    fragment.mFragmentId = resourceId != 0 ? resourceId : id;
                    fragment.mContainerId = id;
                    fragment.mTag = string;
                    fragment.mInLayout = true;
                    fragment.mFragmentManager = abstractC0766i0;
                    T t10 = abstractC0766i0.f10067w;
                    fragment.mHost = t10;
                    fragment.onInflate((Context) t10.f9971b, attributeSet, fragment.mSavedFragmentState);
                    r0VarG = abstractC0766i0.a(fragment);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Fragment " + fragment + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                } else {
                    if (fragment.mInLayout) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                    }
                    fragment.mInLayout = true;
                    fragment.mFragmentManager = abstractC0766i0;
                    T t11 = abstractC0766i0.f10067w;
                    fragment.mHost = t11;
                    fragment.onInflate((Context) t11.f9971b, attributeSet, fragment.mSavedFragmentState);
                    r0VarG = abstractC0766i0.g(fragment);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Retained Fragment " + fragment + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                }
                ViewGroup viewGroup = (ViewGroup) view;
                t0.c cVar = t0.d.f37412a;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                t0.d.b(new t0.e(fragment, viewGroup, 0));
                t0.d.a(fragment).getClass();
                fragment.mContainer = viewGroup;
                r0VarG.k();
                r0VarG.j();
                View view2 = fragment.mView;
                if (view2 == null) {
                    throw new IllegalStateException(AbstractC4549a.g("Fragment ", attributeValue, " did not create a view."));
                }
                if (resourceId != 0) {
                    view2.setId(resourceId);
                }
                if (fragment.mView.getTag() == null) {
                    fragment.mView.setTag(string);
                }
                fragment.mView.addOnAttachStateChangeListener(new U(this, r0VarG));
                return fragment.mView;
            }
        }
        return null;
    }
}
