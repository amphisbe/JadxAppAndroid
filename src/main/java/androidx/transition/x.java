package androidx.transition;

import M.AbstractC0561e0;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.graphics.Rect;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import k6.AbstractC3777b;

/* JADX INFO: loaded from: classes.dex */
public abstract class x implements Cloneable {
    static final boolean DBG = false;
    private static final String LOG_TAG = "Transition";
    private static final int MATCH_FIRST = 1;
    public static final int MATCH_ID = 3;
    private static final String MATCH_ID_STR = "id";
    public static final int MATCH_INSTANCE = 1;
    private static final String MATCH_INSTANCE_STR = "instance";
    public static final int MATCH_ITEM_ID = 4;
    private static final String MATCH_ITEM_ID_STR = "itemId";
    private static final int MATCH_LAST = 4;
    public static final int MATCH_NAME = 2;
    private static final String MATCH_NAME_STR = "name";
    private ArrayList<I> mEndValuesList;
    private r mEpicenterCallback;
    private InterfaceC0817v[] mListenersCache;
    private r.e mNameOverrides;
    C mPropagation;
    C0816u mSeekController;
    long mSeekOffsetInParent;
    private ArrayList<I> mStartValuesList;
    long mTotalDuration;
    private static final Animator[] EMPTY_ANIMATOR_ARRAY = new Animator[0];
    private static final int[] DEFAULT_MATCH_ORDER = {2, 1, 3, 4};
    private static final AbstractC0810n STRAIGHT_PATH_MOTION = new C0811o();
    private static ThreadLocal<r.e> sRunningAnimators = new ThreadLocal<>();
    private String mName = getClass().getName();
    private long mStartDelay = -1;
    long mDuration = -1;
    private TimeInterpolator mInterpolator = null;
    ArrayList<Integer> mTargetIds = new ArrayList<>();
    ArrayList<View> mTargets = new ArrayList<>();
    private ArrayList<String> mTargetNames = null;
    private ArrayList<Class<?>> mTargetTypes = null;
    private ArrayList<Integer> mTargetIdExcludes = null;
    private ArrayList<View> mTargetExcludes = null;
    private ArrayList<Class<?>> mTargetTypeExcludes = null;
    private ArrayList<String> mTargetNameExcludes = null;
    private ArrayList<Integer> mTargetIdChildExcludes = null;
    private ArrayList<View> mTargetChildExcludes = null;
    private ArrayList<Class<?>> mTargetTypeChildExcludes = null;
    private J mStartValues = new J();
    private J mEndValues = new J();
    F mParent = null;
    private int[] mMatchOrder = DEFAULT_MATCH_ORDER;
    boolean mCanRemoveViews = false;
    ArrayList<Animator> mCurrentAnimators = new ArrayList<>();
    private Animator[] mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
    int mNumInstances = 0;
    private boolean mPaused = false;
    boolean mEnded = false;
    private x mCloneParent = null;
    private ArrayList<InterfaceC0817v> mListeners = null;
    ArrayList<Animator> mAnimators = new ArrayList<>();
    private AbstractC0810n mPathMotion = STRAIGHT_PATH_MOTION;

    public static void a(J j, View view, I i7) {
        j.f10249a.put(view, i7);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = j.f10250b;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        String strK = M.S.k(view);
        if (strK != null) {
            r.e eVar = j.f10252d;
            if (eVar.containsKey(strK)) {
                eVar.put(strK, null);
            } else {
                eVar.put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                r.i iVar = j.f10251c;
                if (iVar.f36563a) {
                    iVar.b();
                }
                if (r.h.b(iVar.f36564b, iVar.f36566d, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    iVar.e(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) iVar.c(null, itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    iVar.e(itemIdAtPosition, null);
                }
            }
        }
    }

    public static r.e c() {
        r.e eVar = sRunningAnimators.get();
        if (eVar != null) {
            return eVar;
        }
        r.e eVar2 = new r.e();
        sRunningAnimators.set(eVar2);
        return eVar2;
    }

    public static boolean d(I i7, I i9, String str) {
        Object obj = i7.f10246a.get(str);
        Object obj2 = i9.f10246a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public x addListener(InterfaceC0817v interfaceC0817v) {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList<>();
        }
        this.mListeners.add(interfaceC0817v);
        return this;
    }

    public x addTarget(View view) {
        this.mTargets.add(view);
        return this;
    }

    public void animate(Animator animator) {
        if (animator == null) {
            end();
            return;
        }
        if (getDuration() >= 0) {
            animator.setDuration(getDuration());
        }
        if (getStartDelay() >= 0) {
            animator.setStartDelay(animator.getStartDelay() + getStartDelay());
        }
        if (getInterpolator() != null) {
            animator.setInterpolator(getInterpolator());
        }
        animator.addListener(new G5.a(this, 8));
        animator.start();
    }

    public final void b(View view, boolean z3) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.mTargetIdExcludes;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.mTargetExcludes;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.mTargetTypeExcludes;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        if (this.mTargetTypeExcludes.get(i7).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    I i9 = new I(view);
                    if (z3) {
                        captureStartValues(i9);
                    } else {
                        captureEndValues(i9);
                    }
                    i9.f10248c.add(this);
                    capturePropagationValues(i9);
                    if (z3) {
                        a(this.mStartValues, view, i9);
                    } else {
                        a(this.mEndValues, view, i9);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.mTargetIdChildExcludes;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.mTargetChildExcludes;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.mTargetTypeChildExcludes;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i10 = 0; i10 < size2; i10++) {
                                    if (this.mTargetTypeChildExcludes.get(i10).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                                b(viewGroup.getChildAt(i11), z3);
                            }
                        }
                    }
                }
            }
        }
    }

    public void cancel() {
        int size = this.mCurrentAnimators.size();
        Animator[] animatorArr = (Animator[]) this.mCurrentAnimators.toArray(this.mAnimatorCache);
        this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
        for (int i7 = size - 1; i7 >= 0; i7--) {
            Animator animator = animatorArr[i7];
            animatorArr[i7] = null;
            animator.cancel();
        }
        this.mAnimatorCache = animatorArr;
        notifyListeners(InterfaceC0818w.c8, false);
    }

    public abstract void captureEndValues(I i7);

    public void capturePropagationValues(I i7) {
    }

    public abstract void captureStartValues(I i7);

    public void captureValues(ViewGroup viewGroup, boolean z3) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        r.e eVar;
        clearValues(z3);
        if ((this.mTargetIds.size() > 0 || this.mTargets.size() > 0) && (((arrayList = this.mTargetNames) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetTypes) == null || arrayList2.isEmpty()))) {
            for (int i7 = 0; i7 < this.mTargetIds.size(); i7++) {
                View viewFindViewById = viewGroup.findViewById(this.mTargetIds.get(i7).intValue());
                if (viewFindViewById != null) {
                    I i9 = new I(viewFindViewById);
                    if (z3) {
                        captureStartValues(i9);
                    } else {
                        captureEndValues(i9);
                    }
                    i9.f10248c.add(this);
                    capturePropagationValues(i9);
                    if (z3) {
                        a(this.mStartValues, viewFindViewById, i9);
                    } else {
                        a(this.mEndValues, viewFindViewById, i9);
                    }
                }
            }
            for (int i10 = 0; i10 < this.mTargets.size(); i10++) {
                View view = this.mTargets.get(i10);
                I i11 = new I(view);
                if (z3) {
                    captureStartValues(i11);
                } else {
                    captureEndValues(i11);
                }
                i11.f10248c.add(this);
                capturePropagationValues(i11);
                if (z3) {
                    a(this.mStartValues, view, i11);
                } else {
                    a(this.mEndValues, view, i11);
                }
            }
        } else {
            b(viewGroup, z3);
        }
        if (z3 || (eVar = this.mNameOverrides) == null) {
            return;
        }
        int i12 = eVar.f36573c;
        ArrayList arrayList3 = new ArrayList(i12);
        for (int i13 = 0; i13 < i12; i13++) {
            arrayList3.add((View) this.mStartValues.f10252d.remove((String) this.mNameOverrides.i(i13)));
        }
        for (int i14 = 0; i14 < i12; i14++) {
            View view2 = (View) arrayList3.get(i14);
            if (view2 != null) {
                this.mStartValues.f10252d.put((String) this.mNameOverrides.m(i14), view2);
            }
        }
    }

    public void clearValues(boolean z3) {
        if (z3) {
            this.mStartValues.f10249a.clear();
            this.mStartValues.f10250b.clear();
            this.mStartValues.f10251c.a();
        } else {
            this.mEndValues.f10249a.clear();
            this.mEndValues.f10250b.clear();
            this.mEndValues.f10251c.a();
        }
    }

    public Animator createAnimator(ViewGroup viewGroup, I i7, I i9) {
        return null;
    }

    public void createAnimators(ViewGroup viewGroup, J j, J j9, ArrayList<I> arrayList, ArrayList<I> arrayList2) {
        int i7;
        View view;
        I i9;
        Animator animator;
        Animator animator2;
        I i10;
        r.e eVarC = c();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z3 = getRootTransition().mSeekController != null;
        int i11 = 0;
        while (i11 < size) {
            I i12 = arrayList.get(i11);
            I i13 = arrayList2.get(i11);
            if (i12 != null && !i12.f10248c.contains(this)) {
                i12 = null;
            }
            if (i13 != null && !i13.f10248c.contains(this)) {
                i13 = null;
            }
            if ((i12 != null || i13 != null) && (i12 == null || i13 == null || isTransitionRequired(i12, i13))) {
                Animator animatorCreateAnimator = createAnimator(viewGroup, i12, i13);
                if (animatorCreateAnimator != null) {
                    if (i13 != null) {
                        String[] transitionProperties = getTransitionProperties();
                        view = i13.f10247b;
                        if (transitionProperties != null && transitionProperties.length > 0) {
                            i10 = new I(view);
                            I i14 = (I) j9.f10249a.getOrDefault(view, null);
                            i7 = size;
                            if (i14 != null) {
                                int i15 = 0;
                                while (i15 < transitionProperties.length) {
                                    HashMap map = i10.f10246a;
                                    String str = transitionProperties[i15];
                                    map.put(str, i14.f10246a.get(str));
                                    i15++;
                                    transitionProperties = transitionProperties;
                                }
                            }
                            int i16 = eVarC.f36573c;
                            int i17 = 0;
                            while (true) {
                                if (i17 >= i16) {
                                    animator2 = animatorCreateAnimator;
                                    break;
                                }
                                C0813q c0813q = (C0813q) eVarC.getOrDefault((Animator) eVarC.i(i17), null);
                                if (c0813q.f10307c != null && c0813q.f10305a == view && c0813q.f10306b.equals(getName()) && c0813q.f10307c.equals(i10)) {
                                    animator2 = null;
                                    break;
                                }
                                i17++;
                            }
                        } else {
                            i7 = size;
                            animator2 = animatorCreateAnimator;
                            i10 = null;
                        }
                        animator = animator2;
                        i9 = i10;
                    } else {
                        i7 = size;
                        view = i12.f10247b;
                        i9 = null;
                        animator = animatorCreateAnimator;
                    }
                    if (animator != null) {
                        String name = getName();
                        WindowId windowId = viewGroup.getWindowId();
                        C0813q c0813q2 = new C0813q();
                        c0813q2.f10305a = view;
                        c0813q2.f10306b = name;
                        c0813q2.f10307c = i9;
                        c0813q2.f10308d = windowId;
                        c0813q2.f10309e = this;
                        c0813q2.f10310f = animator;
                        Object obj = animator;
                        if (z3) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.play(animator);
                            obj = animatorSet;
                        }
                        eVarC.put(obj, c0813q2);
                        this.mAnimators.add((Animator) obj);
                    }
                }
                i11++;
                size = i7;
            }
            i7 = size;
            i11++;
            size = i7;
        }
        if (sparseIntArray.size() != 0) {
            for (int i18 = 0; i18 < sparseIntArray.size(); i18++) {
                C0813q c0813q3 = (C0813q) eVarC.getOrDefault(this.mAnimators.get(sparseIntArray.keyAt(i18)), null);
                c0813q3.f10310f.setStartDelay(c0813q3.f10310f.getStartDelay() + (((long) sparseIntArray.valueAt(i18)) - Long.MAX_VALUE));
            }
        }
    }

    public D createSeekController() {
        C0816u c0816u = new C0816u(this);
        this.mSeekController = c0816u;
        addListener(c0816u);
        return this.mSeekController;
    }

    public final void e(x xVar, InterfaceC0818w interfaceC0818w, boolean z3) {
        x xVar2 = this.mCloneParent;
        if (xVar2 != null) {
            xVar2.e(xVar, interfaceC0818w, z3);
        }
        ArrayList<InterfaceC0817v> arrayList = this.mListeners;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.mListeners.size();
        InterfaceC0817v[] interfaceC0817vArr = this.mListenersCache;
        if (interfaceC0817vArr == null) {
            interfaceC0817vArr = new InterfaceC0817v[size];
        }
        this.mListenersCache = null;
        InterfaceC0817v[] interfaceC0817vArr2 = (InterfaceC0817v[]) this.mListeners.toArray(interfaceC0817vArr);
        for (int i7 = 0; i7 < size; i7++) {
            interfaceC0818w.b(interfaceC0817vArr2[i7], xVar, z3);
            interfaceC0817vArr2[i7] = null;
        }
        this.mListenersCache = interfaceC0817vArr2;
    }

    public void end() {
        int i7 = this.mNumInstances - 1;
        this.mNumInstances = i7;
        if (i7 == 0) {
            notifyListeners(InterfaceC0818w.b8, false);
            for (int i9 = 0; i9 < this.mStartValues.f10251c.g(); i9++) {
                View view = (View) this.mStartValues.f10251c.h(i9);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i10 = 0; i10 < this.mEndValues.f10251c.g(); i10++) {
                View view2 = (View) this.mEndValues.f10251c.h(i10);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.mEnded = true;
        }
    }

    public x excludeChildren(View view, boolean z3) {
        ArrayList<View> arrayListC = this.mTargetChildExcludes;
        if (view != null) {
            arrayListC = z3 ? AbstractC3777b.c(arrayListC, view) : AbstractC3777b.t(arrayListC, view);
        }
        this.mTargetChildExcludes = arrayListC;
        return this;
    }

    public x excludeTarget(View view, boolean z3) {
        ArrayList<View> arrayListC = this.mTargetExcludes;
        if (view != null) {
            arrayListC = z3 ? AbstractC3777b.c(arrayListC, view) : AbstractC3777b.t(arrayListC, view);
        }
        this.mTargetExcludes = arrayListC;
        return this;
    }

    public void forceToEnd(ViewGroup viewGroup) {
        r.e eVarC = c();
        int i7 = eVarC.f36573c;
        if (viewGroup == null || i7 == 0) {
            return;
        }
        WindowId windowId = viewGroup.getWindowId();
        r.e eVar = new r.e(eVarC);
        eVarC.clear();
        for (int i9 = i7 - 1; i9 >= 0; i9--) {
            C0813q c0813q = (C0813q) eVar.m(i9);
            if (c0813q.f10305a != null && windowId.equals(c0813q.f10308d)) {
                ((Animator) eVar.i(i9)).end();
            }
        }
    }

    public long getDuration() {
        return this.mDuration;
    }

    public Rect getEpicenter() {
        r rVar = this.mEpicenterCallback;
        if (rVar == null) {
            return null;
        }
        return rVar.a();
    }

    public r getEpicenterCallback() {
        return this.mEpicenterCallback;
    }

    public TimeInterpolator getInterpolator() {
        return this.mInterpolator;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x002d, code lost:
    
        if (r3 < 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002f, code lost:
    
        if (r7 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        r6 = r5.mEndValuesList;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0034, code lost:
    
        r6 = r5.mStartValuesList;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003d, code lost:
    
        return r6.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.transition.I getMatchedTransitionValues(android.view.View r6, boolean r7) {
        /*
            r5 = this;
            androidx.transition.F r0 = r5.mParent
            if (r0 == 0) goto L9
            androidx.transition.I r6 = r0.getMatchedTransitionValues(r6, r7)
            return r6
        L9:
            if (r7 == 0) goto Le
            java.util.ArrayList<androidx.transition.I> r0 = r5.mStartValuesList
            goto L10
        Le:
            java.util.ArrayList<androidx.transition.I> r0 = r5.mEndValuesList
        L10:
            r1 = 0
            if (r0 != 0) goto L14
            return r1
        L14:
            int r2 = r0.size()
            r3 = 0
        L19:
            if (r3 >= r2) goto L2c
            java.lang.Object r4 = r0.get(r3)
            androidx.transition.I r4 = (androidx.transition.I) r4
            if (r4 != 0) goto L24
            return r1
        L24:
            android.view.View r4 = r4.f10247b
            if (r4 != r6) goto L29
            goto L2d
        L29:
            int r3 = r3 + 1
            goto L19
        L2c:
            r3 = -1
        L2d:
            if (r3 < 0) goto L3d
            if (r7 == 0) goto L34
            java.util.ArrayList<androidx.transition.I> r6 = r5.mEndValuesList
            goto L36
        L34:
            java.util.ArrayList<androidx.transition.I> r6 = r5.mStartValuesList
        L36:
            java.lang.Object r6 = r6.get(r3)
            r1 = r6
            androidx.transition.I r1 = (androidx.transition.I) r1
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.x.getMatchedTransitionValues(android.view.View, boolean):androidx.transition.I");
    }

    public String getName() {
        return this.mName;
    }

    public AbstractC0810n getPathMotion() {
        return this.mPathMotion;
    }

    public C getPropagation() {
        return null;
    }

    public final x getRootTransition() {
        F f5 = this.mParent;
        return f5 != null ? f5.getRootTransition() : this;
    }

    public long getStartDelay() {
        return this.mStartDelay;
    }

    public List<Integer> getTargetIds() {
        return this.mTargetIds;
    }

    public List<String> getTargetNames() {
        return this.mTargetNames;
    }

    public List<Class<?>> getTargetTypes() {
        return this.mTargetTypes;
    }

    public List<View> getTargets() {
        return this.mTargets;
    }

    public final long getTotalDurationMillis() {
        return this.mTotalDuration;
    }

    public String[] getTransitionProperties() {
        return null;
    }

    public I getTransitionValues(View view, boolean z3) {
        F f5 = this.mParent;
        if (f5 != null) {
            return f5.getTransitionValues(view, z3);
        }
        return (I) (z3 ? this.mStartValues : this.mEndValues).f10249a.getOrDefault(view, null);
    }

    public boolean hasAnimators() {
        return !this.mCurrentAnimators.isEmpty();
    }

    public boolean isSeekingSupported() {
        return false;
    }

    public boolean isTransitionRequired(I i7, I i9) {
        if (i7 == null || i9 == null) {
            return false;
        }
        String[] transitionProperties = getTransitionProperties();
        if (transitionProperties == null) {
            Iterator it = i7.f10246a.keySet().iterator();
            while (it.hasNext()) {
                if (d(i7, i9, (String) it.next())) {
                }
            }
            return false;
        }
        for (String str : transitionProperties) {
            if (!d(i7, i9, str)) {
            }
        }
        return false;
        return true;
    }

    public boolean isValidTarget(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.mTargetIdExcludes;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.mTargetExcludes;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.mTargetTypeExcludes;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i7 = 0; i7 < size; i7++) {
                if (this.mTargetTypeExcludes.get(i7).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.mTargetNameExcludes != null) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            if (M.S.k(view) != null && this.mTargetNameExcludes.contains(M.S.k(view))) {
                return false;
            }
        }
        if ((this.mTargetIds.size() == 0 && this.mTargets.size() == 0 && (((arrayList = this.mTargetTypes) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetNames) == null || arrayList2.isEmpty()))) || this.mTargetIds.contains(Integer.valueOf(id)) || this.mTargets.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.mTargetNames;
        if (arrayList6 != null) {
            WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
            if (arrayList6.contains(M.S.k(view))) {
                return true;
            }
        }
        if (this.mTargetTypes != null) {
            for (int i9 = 0; i9 < this.mTargetTypes.size(); i9++) {
                if (this.mTargetTypes.get(i9).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void notifyListeners(InterfaceC0818w interfaceC0818w, boolean z3) {
        e(this, interfaceC0818w, z3);
    }

    public void pause(View view) {
        if (this.mEnded) {
            return;
        }
        int size = this.mCurrentAnimators.size();
        Animator[] animatorArr = (Animator[]) this.mCurrentAnimators.toArray(this.mAnimatorCache);
        this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
        for (int i7 = size - 1; i7 >= 0; i7--) {
            Animator animator = animatorArr[i7];
            animatorArr[i7] = null;
            animator.pause();
        }
        this.mAnimatorCache = animatorArr;
        notifyListeners(InterfaceC0818w.f10319d8, false);
        this.mPaused = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0216  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void playTransition(android.view.ViewGroup r17) {
        /*
            Method dump skipped, instruction units count: 621
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.x.playTransition(android.view.ViewGroup):void");
    }

    public void prepareAnimatorsForSeeking() {
        r.e eVarC = c();
        this.mTotalDuration = 0L;
        for (int i7 = 0; i7 < this.mAnimators.size(); i7++) {
            Animator animator = this.mAnimators.get(i7);
            C0813q c0813q = (C0813q) eVarC.getOrDefault(animator, null);
            if (animator != null && c0813q != null) {
                long duration = getDuration();
                Animator animator2 = c0813q.f10310f;
                if (duration >= 0) {
                    animator2.setDuration(getDuration());
                }
                if (getStartDelay() >= 0) {
                    animator2.setStartDelay(animator2.getStartDelay() + getStartDelay());
                }
                if (getInterpolator() != null) {
                    animator2.setInterpolator(getInterpolator());
                }
                this.mCurrentAnimators.add(animator);
                this.mTotalDuration = Math.max(this.mTotalDuration, AbstractC0814s.a(animator));
            }
        }
        this.mAnimators.clear();
    }

    public x removeListener(InterfaceC0817v interfaceC0817v) {
        x xVar;
        ArrayList<InterfaceC0817v> arrayList = this.mListeners;
        if (arrayList == null) {
            return this;
        }
        if (!arrayList.remove(interfaceC0817v) && (xVar = this.mCloneParent) != null) {
            xVar.removeListener(interfaceC0817v);
        }
        if (this.mListeners.size() == 0) {
            this.mListeners = null;
        }
        return this;
    }

    public x removeTarget(View view) {
        this.mTargets.remove(view);
        return this;
    }

    public void resume(View view) {
        if (this.mPaused) {
            if (!this.mEnded) {
                int size = this.mCurrentAnimators.size();
                Animator[] animatorArr = (Animator[]) this.mCurrentAnimators.toArray(this.mAnimatorCache);
                this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
                for (int i7 = size - 1; i7 >= 0; i7--) {
                    Animator animator = animatorArr[i7];
                    animatorArr[i7] = null;
                    animator.resume();
                }
                this.mAnimatorCache = animatorArr;
                notifyListeners(InterfaceC0818w.f10320e8, false);
            }
            this.mPaused = false;
        }
    }

    public void runAnimators() {
        start();
        r.e eVarC = c();
        for (Animator animator : this.mAnimators) {
            if (eVarC.containsKey(animator)) {
                start();
                if (animator != null) {
                    animator.addListener(new C0812p(this, eVarC));
                    animate(animator);
                }
            }
        }
        this.mAnimators.clear();
        end();
    }

    public void setCanRemoveViews(boolean z3) {
        this.mCanRemoveViews = z3;
    }

    public void setCurrentPlayTimeMillis(long j, long j9) {
        long totalDurationMillis = getTotalDurationMillis();
        int i7 = 0;
        boolean z3 = j < j9;
        int i9 = (j9 > 0L ? 1 : (j9 == 0L ? 0 : -1));
        if ((i9 < 0 && j >= 0) || (j9 > totalDurationMillis && j <= totalDurationMillis)) {
            this.mEnded = false;
            notifyListeners(InterfaceC0818w.a8, z3);
        }
        Animator[] animatorArr = (Animator[]) this.mCurrentAnimators.toArray(this.mAnimatorCache);
        this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
        for (int size = this.mCurrentAnimators.size(); i7 < size; size = size) {
            Animator animator = animatorArr[i7];
            animatorArr[i7] = null;
            AbstractC0814s.b(animator, Math.min(Math.max(0L, j), AbstractC0814s.a(animator)));
            i7++;
            i9 = i9;
        }
        int i10 = i9;
        this.mAnimatorCache = animatorArr;
        if ((j <= totalDurationMillis || j9 > totalDurationMillis) && (j >= 0 || i10 < 0)) {
            return;
        }
        if (j > totalDurationMillis) {
            this.mEnded = true;
        }
        notifyListeners(InterfaceC0818w.b8, z3);
    }

    public x setDuration(long j) {
        this.mDuration = j;
        return this;
    }

    public void setEpicenterCallback(r rVar) {
        this.mEpicenterCallback = rVar;
    }

    public x setInterpolator(TimeInterpolator timeInterpolator) {
        this.mInterpolator = timeInterpolator;
        return this;
    }

    public void setMatchOrder(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.mMatchOrder = DEFAULT_MATCH_ORDER;
            return;
        }
        for (int i7 = 0; i7 < iArr.length; i7++) {
            int i9 = iArr[i7];
            if (i9 < 1 || i9 > 4) {
                throw new IllegalArgumentException("matches contains invalid value");
            }
            for (int i10 = 0; i10 < i7; i10++) {
                if (iArr[i10] == i9) {
                    throw new IllegalArgumentException("matches contains a duplicate value");
                }
            }
        }
        this.mMatchOrder = (int[]) iArr.clone();
    }

    public void setPathMotion(AbstractC0810n abstractC0810n) {
        if (abstractC0810n == null) {
            this.mPathMotion = STRAIGHT_PATH_MOTION;
        } else {
            this.mPathMotion = abstractC0810n;
        }
    }

    public void setPropagation(C c5) {
    }

    public x setStartDelay(long j) {
        this.mStartDelay = j;
        return this;
    }

    public void start() {
        if (this.mNumInstances == 0) {
            notifyListeners(InterfaceC0818w.a8, false);
            this.mEnded = false;
        }
        this.mNumInstances++;
    }

    public String toString() {
        return toString("");
    }

    public x addTarget(int i7) {
        if (i7 != 0) {
            this.mTargetIds.add(Integer.valueOf(i7));
        }
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public x mo12clone() {
        try {
            x xVar = (x) super.clone();
            xVar.mAnimators = new ArrayList<>();
            xVar.mStartValues = new J();
            xVar.mEndValues = new J();
            xVar.mStartValuesList = null;
            xVar.mEndValuesList = null;
            xVar.mSeekController = null;
            xVar.mCloneParent = this;
            xVar.mListeners = null;
            return xVar;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    public x removeTarget(int i7) {
        if (i7 != 0) {
            this.mTargetIds.remove(Integer.valueOf(i7));
        }
        return this;
    }

    public String toString(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(": ");
        if (this.mDuration != -1) {
            sb2.append("dur(");
            sb2.append(this.mDuration);
            sb2.append(") ");
        }
        if (this.mStartDelay != -1) {
            sb2.append("dly(");
            sb2.append(this.mStartDelay);
            sb2.append(") ");
        }
        if (this.mInterpolator != null) {
            sb2.append("interp(");
            sb2.append(this.mInterpolator);
            sb2.append(") ");
        }
        if (this.mTargetIds.size() > 0 || this.mTargets.size() > 0) {
            sb2.append("tgts(");
            if (this.mTargetIds.size() > 0) {
                for (int i7 = 0; i7 < this.mTargetIds.size(); i7++) {
                    if (i7 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.mTargetIds.get(i7));
                }
            }
            if (this.mTargets.size() > 0) {
                for (int i9 = 0; i9 < this.mTargets.size(); i9++) {
                    if (i9 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.mTargets.get(i9));
                }
            }
            sb2.append(")");
        }
        return sb2.toString();
    }

    public x addTarget(String str) {
        if (this.mTargetNames == null) {
            this.mTargetNames = new ArrayList<>();
        }
        this.mTargetNames.add(str);
        return this;
    }

    public x removeTarget(String str) {
        ArrayList<String> arrayList = this.mTargetNames;
        if (arrayList != null) {
            arrayList.remove(str);
        }
        return this;
    }

    public x excludeChildren(int i7, boolean z3) {
        ArrayList<Integer> arrayListT = this.mTargetIdChildExcludes;
        if (i7 > 0) {
            if (z3) {
                arrayListT = AbstractC3777b.c(arrayListT, Integer.valueOf(i7));
            } else {
                arrayListT = AbstractC3777b.t(arrayListT, Integer.valueOf(i7));
            }
        }
        this.mTargetIdChildExcludes = arrayListT;
        return this;
    }

    public x excludeTarget(int i7, boolean z3) {
        ArrayList<Integer> arrayListT = this.mTargetIdExcludes;
        if (i7 > 0) {
            if (z3) {
                arrayListT = AbstractC3777b.c(arrayListT, Integer.valueOf(i7));
            } else {
                arrayListT = AbstractC3777b.t(arrayListT, Integer.valueOf(i7));
            }
        }
        this.mTargetIdExcludes = arrayListT;
        return this;
    }

    public x removeTarget(Class<?> cls) {
        ArrayList<Class<?>> arrayList = this.mTargetTypes;
        if (arrayList != null) {
            arrayList.remove(cls);
        }
        return this;
    }

    public x addTarget(Class<?> cls) {
        if (this.mTargetTypes == null) {
            this.mTargetTypes = new ArrayList<>();
        }
        this.mTargetTypes.add(cls);
        return this;
    }

    public x excludeChildren(Class<?> cls, boolean z3) {
        ArrayList<Class<?>> arrayListT = this.mTargetTypeChildExcludes;
        if (cls != null) {
            if (z3) {
                arrayListT = AbstractC3777b.c(arrayListT, cls);
            } else {
                arrayListT = AbstractC3777b.t(arrayListT, cls);
            }
        }
        this.mTargetTypeChildExcludes = arrayListT;
        return this;
    }

    public x excludeTarget(String str, boolean z3) {
        ArrayList<String> arrayListT = this.mTargetNameExcludes;
        if (str != null) {
            if (z3) {
                arrayListT = AbstractC3777b.c(arrayListT, str);
            } else {
                arrayListT = AbstractC3777b.t(arrayListT, str);
            }
        }
        this.mTargetNameExcludes = arrayListT;
        return this;
    }

    public x excludeTarget(Class<?> cls, boolean z3) {
        ArrayList<Class<?>> arrayListT = this.mTargetTypeExcludes;
        if (cls != null) {
            if (z3) {
                arrayListT = AbstractC3777b.c(arrayListT, cls);
            } else {
                arrayListT = AbstractC3777b.t(arrayListT, cls);
            }
        }
        this.mTargetTypeExcludes = arrayListT;
        return this;
    }
}
