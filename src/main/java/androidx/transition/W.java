package androidx.transition;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class W extends x {
    public static final int MODE_IN = 1;
    public static final int MODE_OUT = 2;
    private static final String PROPNAME_SCREEN_LOCATION = "android:visibility:screenLocation";
    private int mMode = 3;
    static final String PROPNAME_VISIBILITY = "android:visibility:visibility";
    private static final String PROPNAME_PARENT = "android:visibility:parent";
    private static final String[] sTransitionProperties = {PROPNAME_VISIBILITY, PROPNAME_PARENT};

    public static void f(I i7) {
        int visibility = i7.f10247b.getVisibility();
        HashMap map = i7.f10246a;
        map.put(PROPNAME_VISIBILITY, Integer.valueOf(visibility));
        View view = i7.f10247b;
        map.put(PROPNAME_PARENT, view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put(PROPNAME_SCREEN_LOCATION, iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.transition.V g(androidx.transition.I r8, androidx.transition.I r9) {
        /*
            androidx.transition.V r0 = new androidx.transition.V
            r0.<init>()
            r1 = 0
            r0.f10270a = r1
            r0.f10271b = r1
            r2 = 0
            r3 = -1
            java.lang.String r4 = "android:visibility:parent"
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L2f
            java.util.HashMap r6 = r8.f10246a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L2f
            java.lang.Object r7 = r6.get(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r0.f10272c = r7
            java.lang.Object r6 = r6.get(r4)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f10274e = r6
            goto L33
        L2f:
            r0.f10272c = r3
            r0.f10274e = r2
        L33:
            if (r9 == 0) goto L52
            java.util.HashMap r6 = r9.f10246a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L52
            java.lang.Object r2 = r6.get(r5)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.f10273d = r2
            java.lang.Object r2 = r6.get(r4)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.f10275f = r2
            goto L56
        L52:
            r0.f10273d = r3
            r0.f10275f = r2
        L56:
            r2 = 1
            if (r8 == 0) goto L8a
            if (r9 == 0) goto L8a
            int r8 = r0.f10272c
            int r9 = r0.f10273d
            if (r8 != r9) goto L68
            android.view.ViewGroup r3 = r0.f10274e
            android.view.ViewGroup r4 = r0.f10275f
            if (r3 != r4) goto L68
            return r0
        L68:
            if (r8 == r9) goto L78
            if (r8 != 0) goto L71
            r0.f10271b = r1
            r0.f10270a = r2
            goto L9f
        L71:
            if (r9 != 0) goto L9f
            r0.f10271b = r2
            r0.f10270a = r2
            goto L9f
        L78:
            android.view.ViewGroup r8 = r0.f10275f
            if (r8 != 0) goto L81
            r0.f10271b = r1
            r0.f10270a = r2
            goto L9f
        L81:
            android.view.ViewGroup r8 = r0.f10274e
            if (r8 != 0) goto L9f
            r0.f10271b = r2
            r0.f10270a = r2
            goto L9f
        L8a:
            if (r8 != 0) goto L95
            int r8 = r0.f10273d
            if (r8 != 0) goto L95
            r0.f10271b = r2
            r0.f10270a = r2
            goto L9f
        L95:
            if (r9 != 0) goto L9f
            int r8 = r0.f10272c
            if (r8 != 0) goto L9f
            r0.f10271b = r1
            r0.f10270a = r2
        L9f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.W.g(androidx.transition.I, androidx.transition.I):androidx.transition.V");
    }

    @Override // androidx.transition.x
    public void captureEndValues(I i7) {
        f(i7);
    }

    @Override // androidx.transition.x
    public void captureStartValues(I i7) {
        f(i7);
    }

    @Override // androidx.transition.x
    public Animator createAnimator(ViewGroup viewGroup, I i7, I i9) {
        V vG = g(i7, i9);
        if (!vG.f10270a) {
            return null;
        }
        if (vG.f10274e == null && vG.f10275f == null) {
            return null;
        }
        return vG.f10271b ? onAppear(viewGroup, i7, vG.f10272c, i9, vG.f10273d) : onDisappear(viewGroup, i7, vG.f10272c, i9, vG.f10273d);
    }

    public int getMode() {
        return this.mMode;
    }

    @Override // androidx.transition.x
    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    @Override // androidx.transition.x
    public boolean isTransitionRequired(I i7, I i9) {
        if (i7 == null && i9 == null) {
            return false;
        }
        if (i7 != null && i9 != null && i9.f10246a.containsKey(PROPNAME_VISIBILITY) != i7.f10246a.containsKey(PROPNAME_VISIBILITY)) {
            return false;
        }
        V vG = g(i7, i9);
        if (vG.f10270a) {
            return vG.f10272c == 0 || vG.f10273d == 0;
        }
        return false;
    }

    public boolean isVisible(I i7) {
        if (i7 == null) {
            return false;
        }
        HashMap map = i7.f10246a;
        return ((Integer) map.get(PROPNAME_VISIBILITY)).intValue() == 0 && ((View) map.get(PROPNAME_PARENT)) != null;
    }

    public abstract Animator onAppear(ViewGroup viewGroup, View view, I i7, I i9);

    public Animator onAppear(ViewGroup viewGroup, I i7, int i9, I i10, int i11) {
        if ((this.mMode & 1) != 1 || i10 == null) {
            return null;
        }
        View view = i10.f10247b;
        if (i7 == null) {
            View view2 = (View) view.getParent();
            if (g(getMatchedTransitionValues(view2, false), getTransitionValues(view2, false)).f10270a) {
                return null;
            }
        }
        return onAppear(viewGroup, view, i7, i10);
    }

    public abstract Animator onDisappear(ViewGroup viewGroup, View view, I i7, I i9);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b0  */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.transition.W] */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [android.view.ViewGroupOverlay] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r13v10, types: [androidx.transition.Q] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.ViewGroupOverlay] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroupOverlay] */
    /* JADX WARN: Type inference failed for: r3v13, types: [android.view.ViewGroupOverlay] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.view.View] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator onDisappear(android.view.ViewGroup r19, androidx.transition.I r20, int r21, androidx.transition.I r22, int r23) {
        /*
            Method dump skipped, instruction units count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.W.onDisappear(android.view.ViewGroup, androidx.transition.I, int, androidx.transition.I, int):android.animation.Animator");
    }

    public void setMode(int i7) {
        if ((i7 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.mMode = i7;
    }
}
