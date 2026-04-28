package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import t.AbstractC4426d;
import t.C4425c;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.2.0-alpha04";
    private static t sSharedValues;
    SparseArray<View> mChildrenByIds;
    private ArrayList<b> mConstraintHelpers;
    protected i mConstraintLayoutSpec;
    private p mConstraintSet;
    private int mConstraintSetId;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected v.e mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    e mMeasurer;
    private AbstractC4426d mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private ArrayList<f> mModifiers;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<v.d> mTempMapIdToWidget;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new v.e();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new e(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        g(attributeSet, 0);
    }

    public static /* synthetic */ AbstractC4426d access$000(ConstraintLayout constraintLayout) {
        constraintLayout.getClass();
        return null;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static t getSharedValues() {
        if (sSharedValues == null) {
            t tVar = new t();
            new SparseIntArray();
            new HashMap();
            sSharedValues = tVar;
        }
        return sSharedValues;
    }

    public void addValueModifier(f fVar) {
        if (this.mModifiers == null) {
            this.mModifiers = new ArrayList<>();
        }
        this.mModifiers.add(fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02bc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:149:0x02b7 -> B:150:0x02b8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void applyConstraintsFromLayoutParams(boolean r19, android.view.View r20, v.d r21, androidx.constraintlayout.widget.d r22, android.util.SparseArray<v.d> r23) {
        /*
            Method dump skipped, instruction units count: 802
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.applyConstraintsFromLayoutParams(boolean, android.view.View, v.d, androidx.constraintlayout.widget.d, android.util.SparseArray):void");
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<b> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i7 = 0; i7 < size; i7++) {
                this.mConstraintHelpers.get(i7).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i10 = Integer.parseInt(strArrSplit[0]);
                        int i11 = Integer.parseInt(strArrSplit[1]);
                        int i12 = Integer.parseInt(strArrSplit[2]);
                        int i13 = (int) ((i10 / 1080.0f) * width);
                        int i14 = (int) ((i11 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f5 = i13;
                        float f10 = i14;
                        float f11 = i13 + ((int) ((i12 / 1080.0f) * width));
                        canvas.drawLine(f5, f10, f11, f10, paint);
                        float f12 = i14 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f11, f10, f11, f12, paint);
                        canvas.drawLine(f11, f12, f5, f12, paint);
                        canvas.drawLine(f5, f12, f5, f10, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f5, f10, f11, f12, paint);
                        canvas.drawLine(f5, f12, f11, f10, paint);
                    }
                }
            }
        }
    }

    public boolean dynamicUpdateConstraints(int i7, int i9) {
        if (this.mModifiers == null) {
            return false;
        }
        View.MeasureSpec.getSize(i7);
        View.MeasureSpec.getSize(i9);
        Iterator<f> it = this.mModifiers.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            Iterator it2 = this.mLayoutWidget.f37998q0.iterator();
            if (it2.hasNext()) {
                View view = ((v.d) it2.next()).f37958f0;
                view.getId();
                throw null;
            }
        }
        return false;
    }

    public void fillMetrics(AbstractC4426d abstractC4426d) {
        this.mLayoutWidget.f38004w0.getClass();
    }

    @Override // android.view.View
    public void forceLayout() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.forceLayout();
    }

    public final void g(AttributeSet attributeSet, int i7) {
        v.e eVar = this.mLayoutWidget;
        eVar.f37958f0 = this;
        e eVar2 = this.mMeasurer;
        eVar.f38002u0 = eVar2;
        eVar.f38000s0.f31237g = eVar2;
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, s.f9645b, i7, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index == 16) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == 17) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == 14) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == 15) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == 113) {
                    this.mOptimizationLevel = typedArrayObtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        p pVar = new p();
                        this.mConstraintSet = pVar;
                        pVar.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        v.e eVar3 = this.mLayoutWidget;
        eVar3.f37989D0 = this.mOptimizationLevel;
        C4425c.f37373q = eVar3.W(512);
    }

    public Object getDesignInformation(int i7, Object obj) {
        if (i7 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.mDesignIds;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.f37989D0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb2 = new StringBuilder();
        if (this.mLayoutWidget.j == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.mLayoutWidget.j = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.mLayoutWidget.j = "parent";
            }
        }
        v.e eVar = this.mLayoutWidget;
        if (eVar.f37962h0 == null) {
            eVar.f37962h0 = eVar.j;
            Log.v(TAG, " setDebugName " + this.mLayoutWidget.f37962h0);
        }
        for (v.d dVar : this.mLayoutWidget.f37998q0) {
            View view = dVar.f37958f0;
            if (view != null) {
                if (dVar.j == null && (id = view.getId()) != -1) {
                    dVar.j = getContext().getResources().getResourceEntryName(id);
                }
                if (dVar.f37962h0 == null) {
                    dVar.f37962h0 = dVar.j;
                    Log.v(TAG, " setDebugName " + dVar.f37962h0);
                }
            }
        }
        this.mLayoutWidget.n(sb2);
        return sb2.toString();
    }

    public View getViewById(int i7) {
        return this.mChildrenByIds.get(i7);
    }

    public final v.d getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof d) {
            return ((d) view.getLayoutParams()).f9499p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof d) {
            return ((d) view.getLayoutParams()).f9499p0;
        }
        return null;
    }

    public final void h(v.d dVar, d dVar2, SparseArray sparseArray, int i7, int i9) {
        View view = this.mChildrenByIds.get(i7);
        v.d dVar3 = (v.d) sparseArray.get(i7);
        if (dVar3 == null || view == null || !(view.getLayoutParams() instanceof d)) {
            return;
        }
        dVar2.f9476c0 = true;
        if (i9 == 6) {
            d dVar4 = (d) view.getLayoutParams();
            dVar4.f9476c0 = true;
            dVar4.f9499p0.f37926E = true;
        }
        dVar.i(6).b(dVar3.i(i9), dVar2.f9449D, dVar2.f9448C, true);
        dVar.f37926E = true;
        dVar.i(3).j();
        dVar.i(5).j();
    }

    public boolean isRtl() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public void loadLayoutDescription(int i7) {
        if (i7 == 0) {
            this.mConstraintLayoutSpec = null;
            return;
        }
        try {
            this.mConstraintLayoutSpec = new i(getContext(), this, i7);
        } catch (Resources.NotFoundException unused) {
            this.mConstraintLayoutSpec = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            d dVar = (d) childAt.getLayoutParams();
            v.d dVar2 = dVar.f9499p0;
            if (childAt.getVisibility() != 8 || dVar.f9478d0 || dVar.f9480e0 || zIsInEditMode) {
                int iR = dVar2.r();
                int iS = dVar2.s();
                childAt.layout(iR, iS, dVar2.q() + iR, dVar2.k() + iS);
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                this.mConstraintHelpers.get(i13).j();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i9) {
        boolean z3;
        v.d dVar;
        boolean zDynamicUpdateConstraints = this.mDirtyHierarchy | dynamicUpdateConstraints(i7, i9);
        this.mDirtyHierarchy = zDynamicUpdateConstraints;
        int i10 = 0;
        if (!zDynamicUpdateConstraints) {
            int childCount = getChildCount();
            int i11 = 0;
            while (true) {
                if (i11 >= childCount) {
                    break;
                }
                if (getChildAt(i11).isLayoutRequested()) {
                    this.mDirtyHierarchy = true;
                    break;
                }
                i11++;
            }
        }
        this.mOnMeasureWidthMeasureSpec = i7;
        this.mOnMeasureHeightMeasureSpec = i9;
        this.mLayoutWidget.f38003v0 = isRtl();
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            int childCount2 = getChildCount();
            int i12 = 0;
            while (true) {
                if (i12 >= childCount2) {
                    z3 = false;
                    break;
                } else {
                    if (getChildAt(i12).isLayoutRequested()) {
                        z3 = true;
                        break;
                    }
                    i12++;
                }
            }
            if (z3) {
                boolean zIsInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i13 = 0; i13 < childCount3; i13++) {
                    v.d viewWidget = getViewWidget(getChildAt(i13));
                    if (viewWidget != null) {
                        viewWidget.C();
                    }
                }
                Object obj = null;
                if (zIsInEditMode) {
                    for (int i14 = 0; i14 < childCount3; i14++) {
                        View childAt = getChildAt(i14);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                            int iIndexOf = resourceName.indexOf(47);
                            if (iIndexOf != -1) {
                                resourceName = resourceName.substring(iIndexOf + 1);
                            }
                            int id = childAt.getId();
                            if (id == 0) {
                                dVar = this.mLayoutWidget;
                            } else {
                                View viewFindViewById = this.mChildrenByIds.get(id);
                                if (viewFindViewById == null && (viewFindViewById = findViewById(id)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
                                    onViewAdded(viewFindViewById);
                                }
                                dVar = viewFindViewById == this ? this.mLayoutWidget : viewFindViewById == null ? null : ((d) viewFindViewById.getLayoutParams()).f9499p0;
                            }
                            dVar.f37962h0 = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.mConstraintSetId != -1) {
                    for (int i15 = 0; i15 < childCount3; i15++) {
                        getChildAt(i15).getId();
                    }
                }
                p pVar = this.mConstraintSet;
                if (pVar != null) {
                    pVar.a(this);
                }
                this.mLayoutWidget.f37998q0.clear();
                int size = this.mConstraintHelpers.size();
                if (size > 0) {
                    int i16 = 0;
                    while (i16 < size) {
                        b bVar = this.mConstraintHelpers.get(i16);
                        if (bVar.isInEditMode()) {
                            bVar.setIds(bVar.f9442e);
                        }
                        v.i iVar = bVar.f9441d;
                        if (iVar != null) {
                            iVar.f38067r0 = i10;
                            Arrays.fill(iVar.f38066q0, obj);
                            for (int i17 = i10; i17 < bVar.f9439b; i17++) {
                                int i18 = bVar.f9438a[i17];
                                View viewById = getViewById(i18);
                                if (viewById == null) {
                                    Integer numValueOf = Integer.valueOf(i18);
                                    HashMap map = bVar.f9444g;
                                    String str = (String) map.get(numValueOf);
                                    int iG = bVar.g(this, str);
                                    if (iG != 0) {
                                        bVar.f9438a[i17] = iG;
                                        map.put(Integer.valueOf(iG), str);
                                        viewById = getViewById(iG);
                                    }
                                }
                                if (viewById != null) {
                                    v.i iVar2 = bVar.f9441d;
                                    v.d viewWidget2 = getViewWidget(viewById);
                                    iVar2.getClass();
                                    if (viewWidget2 != iVar2 && viewWidget2 != null) {
                                        int i19 = iVar2.f38067r0 + 1;
                                        v.d[] dVarArr = iVar2.f38066q0;
                                        if (i19 > dVarArr.length) {
                                            iVar2.f38066q0 = (v.d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
                                        }
                                        v.d[] dVarArr2 = iVar2.f38066q0;
                                        int i20 = iVar2.f38067r0;
                                        dVarArr2[i20] = viewWidget2;
                                        iVar2.f38067r0 = i20 + 1;
                                    }
                                }
                            }
                            bVar.f9441d.S();
                        }
                        i16++;
                        obj = null;
                        i10 = 0;
                    }
                }
                for (int i21 = 0; i21 < childCount3; i21++) {
                    getChildAt(i21);
                }
                this.mTempMapIdToWidget.clear();
                this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
                this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
                for (int i22 = 0; i22 < childCount3; i22++) {
                    View childAt2 = getChildAt(i22);
                    this.mTempMapIdToWidget.put(childAt2.getId(), getViewWidget(childAt2));
                }
                for (int i23 = 0; i23 < childCount3; i23++) {
                    View childAt3 = getChildAt(i23);
                    v.d viewWidget3 = getViewWidget(childAt3);
                    if (viewWidget3 != null) {
                        d dVar2 = (d) childAt3.getLayoutParams();
                        v.e eVar = this.mLayoutWidget;
                        eVar.f37998q0.add(viewWidget3);
                        v.d dVar3 = viewWidget3.f37940T;
                        if (dVar3 != null) {
                            ((v.e) dVar3).f37998q0.remove(viewWidget3);
                            viewWidget3.C();
                        }
                        viewWidget3.f37940T = eVar;
                        applyConstraintsFromLayoutParams(zIsInEditMode, childAt3, viewWidget3, dVar2, this.mTempMapIdToWidget);
                    }
                }
            }
            if (z3) {
                v.e eVar2 = this.mLayoutWidget;
                eVar2.f37999r0.H(eVar2);
            }
        }
        this.mLayoutWidget.f38004w0.getClass();
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i7, i9);
        int iQ = this.mLayoutWidget.q();
        int iK = this.mLayoutWidget.k();
        v.e eVar3 = this.mLayoutWidget;
        resolveMeasuredDimension(i7, i9, iQ, iK, eVar3.f37990E0, eVar3.f37991F0);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        v.d viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof v.h)) {
            d dVar = (d) view.getLayoutParams();
            v.h hVar = new v.h();
            dVar.f9499p0 = hVar;
            dVar.f9478d0 = true;
            hVar.S(dVar.f9466V);
        }
        if (view instanceof b) {
            b bVar = (b) view;
            bVar.k();
            ((d) view.getLayoutParams()).f9480e0 = true;
            if (!this.mConstraintHelpers.contains(bVar)) {
                this.mConstraintHelpers.add(bVar);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        v.d viewWidget = getViewWidget(view);
        this.mLayoutWidget.f37998q0.remove(viewWidget);
        viewWidget.C();
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = true;
    }

    public void parseLayoutDescription(int i7) {
        this.mConstraintLayoutSpec = new i(getContext(), this, i7);
    }

    public void removeValueModifier(f fVar) {
        if (fVar == null) {
            return;
        }
        this.mModifiers.remove(fVar);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.requestLayout();
    }

    public void resolveMeasuredDimension(int i7, int i9, int i10, int i11, boolean z3, boolean z7) {
        e eVar = this.mMeasurer;
        int i12 = eVar.f9514e;
        int iResolveSizeAndState = View.resolveSizeAndState(i10 + eVar.f9513d, i7, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i11 + i12, i9, 0) & 16777215;
        int iMin = Math.min(this.mMaxWidth, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.mMaxHeight, iResolveSizeAndState2);
        if (z3) {
            iMin |= 16777216;
        }
        if (z7) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.mLastMeasureWidth = iMin;
        this.mLastMeasureHeight = iMin2;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0100 A[PHI: r7
  0x0100: PHI (r7v3 boolean) = (r7v2 boolean), (r7v25 boolean) binds: [B:19:0x00a3, B:349:0x0100] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void resolveSystem(v.e r24, int r25, int r26, int r27) {
        /*
            Method dump skipped, instruction units count: 1574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.resolveSystem(v.e, int, int, int):void");
    }

    public void setConstraintSet(p pVar) {
        this.mConstraintSet = pVar;
    }

    public void setDesignInformation(int i7, Object obj, Object obj2) {
        if (i7 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.mDesignIds.put(strSubstring, num);
        }
    }

    @Override // android.view.View
    public void setId(int i7) {
        this.mChildrenByIds.remove(getId());
        super.setId(i7);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i7) {
        if (i7 == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i7;
        requestLayout();
    }

    public void setMaxWidth(int i7) {
        if (i7 == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i7;
        requestLayout();
    }

    public void setMinHeight(int i7) {
        if (i7 == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i7;
        requestLayout();
    }

    public void setMinWidth(int i7) {
        if (i7 == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i7;
        requestLayout();
    }

    public void setOnConstraintsChanged(q qVar) {
        i iVar = this.mConstraintLayoutSpec;
        if (iVar != null) {
            iVar.getClass();
        }
    }

    public void setOptimizationLevel(int i7) {
        this.mOptimizationLevel = i7;
        v.e eVar = this.mLayoutWidget;
        eVar.f37989D0 = i7;
        C4425c.f37373q = eVar.W(512);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setSelfDimensionBehaviour(v.e r9, int r10, int r11, int r12, int r13) {
        /*
            r8 = this;
            androidx.constraintlayout.widget.e r0 = r8.mMeasurer
            int r1 = r0.f9514e
            int r0 = r0.f9513d
            int r2 = r8.getChildCount()
            r3 = 0
            r4 = 1
            r5 = 1073741824(0x40000000, float:2.0)
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = 2
            if (r10 == r6) goto L2e
            if (r10 == 0) goto L22
            if (r10 == r5) goto L1a
            r11 = r3
        L18:
            r10 = r4
            goto L37
        L1a:
            int r10 = r8.mMaxWidth
            int r10 = r10 - r0
            int r11 = java.lang.Math.min(r10, r11)
            goto L18
        L22:
            if (r2 != 0) goto L2c
            int r10 = r8.mMinWidth
            int r11 = java.lang.Math.max(r3, r10)
        L2a:
            r10 = r7
            goto L37
        L2c:
            r11 = r3
            goto L2a
        L2e:
            if (r2 != 0) goto L2a
            int r10 = r8.mMinWidth
            int r11 = java.lang.Math.max(r3, r10)
            goto L2a
        L37:
            if (r12 == r6) goto L53
            if (r12 == 0) goto L48
            if (r12 == r5) goto L40
            r13 = r3
        L3e:
            r7 = r4
            goto L5b
        L40:
            int r12 = r8.mMaxHeight
            int r12 = r12 - r1
            int r13 = java.lang.Math.min(r12, r13)
            goto L3e
        L48:
            if (r2 != 0) goto L51
            int r12 = r8.mMinHeight
            int r13 = java.lang.Math.max(r3, r12)
            goto L5b
        L51:
            r13 = r3
            goto L5b
        L53:
            if (r2 != 0) goto L5b
            int r12 = r8.mMinHeight
            int r13 = java.lang.Math.max(r3, r12)
        L5b:
            int r12 = r9.q()
            if (r11 != r12) goto L67
            int r12 = r9.k()
            if (r13 == r12) goto L6b
        L67:
            dc.m r12 = r9.f38000s0
            r12.f31233c = r4
        L6b:
            r9.f37945Y = r3
            r9.f37946Z = r3
            int r12 = r8.mMaxWidth
            int r12 = r12 - r0
            int[] r2 = r9.f37924C
            r2[r3] = r12
            int r12 = r8.mMaxHeight
            int r12 = r12 - r1
            r2[r4] = r12
            r9.f37950b0 = r3
            r9.f37952c0 = r3
            r9.M(r10)
            r9.O(r11)
            r9.N(r7)
            r9.L(r13)
            int r10 = r8.mMinWidth
            int r10 = r10 - r0
            if (r10 >= 0) goto L93
            r9.f37950b0 = r3
            goto L95
        L93:
            r9.f37950b0 = r10
        L95:
            int r10 = r8.mMinHeight
            int r10 = r10 - r1
            if (r10 >= 0) goto L9d
            r9.f37952c0 = r3
            goto L9f
        L9d:
            r9.f37952c0 = r10
        L9f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.setSelfDimensionBehaviour(v.e, int, int, int, int):void");
    }

    public void setState(int i7, int i9, int i10) {
        i iVar = this.mConstraintLayoutSpec;
        if (iVar != null) {
            float f5 = i9;
            float f10 = i10;
            int i11 = iVar.f9529b;
            SparseArray sparseArray = iVar.f9531d;
            int i12 = 0;
            ConstraintLayout constraintLayout = iVar.f9528a;
            if (i11 == i7) {
                g gVar = i7 == -1 ? (g) sparseArray.valueAt(0) : (g) sparseArray.get(i11);
                int i13 = iVar.f9530c;
                if (i13 == -1 || !((h) gVar.f9519b.get(i13)).a(f5, f10)) {
                    while (true) {
                        ArrayList arrayList = gVar.f9519b;
                        if (i12 >= arrayList.size()) {
                            i12 = -1;
                            break;
                        } else if (((h) arrayList.get(i12)).a(f5, f10)) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    if (iVar.f9530c == i12) {
                        return;
                    }
                    ArrayList arrayList2 = gVar.f9519b;
                    p pVar = i12 == -1 ? null : ((h) arrayList2.get(i12)).f9527f;
                    if (i12 != -1) {
                        int i14 = ((h) arrayList2.get(i12)).f9526e;
                    }
                    if (pVar == null) {
                        return;
                    }
                    iVar.f9530c = i12;
                    pVar.a(constraintLayout);
                    constraintLayout.setConstraintSet(null);
                    constraintLayout.requestLayout();
                    return;
                }
                return;
            }
            iVar.f9529b = i7;
            g gVar2 = (g) sparseArray.get(i7);
            while (true) {
                ArrayList arrayList3 = gVar2.f9519b;
                if (i12 >= arrayList3.size()) {
                    i12 = -1;
                    break;
                } else if (((h) arrayList3.get(i12)).a(f5, f10)) {
                    break;
                } else {
                    i12++;
                }
            }
            ArrayList arrayList4 = gVar2.f9519b;
            p pVar2 = i12 == -1 ? gVar2.f9521d : ((h) arrayList4.get(i12)).f9527f;
            if (i12 != -1) {
                int i15 = ((h) arrayList4.get(i12)).f9526e;
            }
            if (pVar2 != null) {
                iVar.f9530c = i12;
                pVar2.a(constraintLayout);
                constraintLayout.setConstraintSet(null);
                constraintLayout.requestLayout();
                return;
            }
            Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i7 + ", dim =" + f5 + ", " + f10);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public d generateDefaultLayoutParams() {
        return new d(-2, -2);
    }

    @Override // android.view.ViewGroup
    public d generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        d dVar = new d(context, attributeSet);
        dVar.f9471a = -1;
        dVar.f9473b = -1;
        dVar.f9475c = -1.0f;
        dVar.f9477d = true;
        dVar.f9479e = -1;
        dVar.f9481f = -1;
        dVar.f9483g = -1;
        dVar.f9485h = -1;
        dVar.f9487i = -1;
        dVar.j = -1;
        dVar.k = -1;
        dVar.f9491l = -1;
        dVar.f9492m = -1;
        dVar.f9494n = -1;
        dVar.f9496o = -1;
        dVar.f9498p = -1;
        dVar.f9500q = 0;
        dVar.f9501r = 0.0f;
        dVar.f9502s = -1;
        dVar.f9503t = -1;
        dVar.f9504u = -1;
        dVar.f9505v = -1;
        dVar.f9506w = Integer.MIN_VALUE;
        dVar.f9507x = Integer.MIN_VALUE;
        dVar.f9508y = Integer.MIN_VALUE;
        dVar.f9509z = Integer.MIN_VALUE;
        dVar.f9446A = Integer.MIN_VALUE;
        dVar.f9447B = Integer.MIN_VALUE;
        dVar.f9448C = Integer.MIN_VALUE;
        dVar.f9449D = 0;
        dVar.f9450E = 0.5f;
        dVar.f9451F = 0.5f;
        dVar.f9452G = null;
        dVar.H = -1.0f;
        dVar.f9453I = -1.0f;
        dVar.f9454J = 0;
        dVar.f9455K = 0;
        dVar.f9456L = 0;
        dVar.f9457M = 0;
        dVar.f9458N = 0;
        dVar.f9459O = 0;
        dVar.f9460P = 0;
        dVar.f9461Q = 0;
        dVar.f9462R = 1.0f;
        dVar.f9463S = 1.0f;
        dVar.f9464T = -1;
        dVar.f9465U = -1;
        dVar.f9466V = -1;
        dVar.f9467W = false;
        dVar.f9468X = false;
        dVar.f9469Y = null;
        dVar.f9470Z = 0;
        dVar.f9472a0 = true;
        dVar.f9474b0 = true;
        dVar.f9476c0 = false;
        dVar.f9478d0 = false;
        dVar.f9480e0 = false;
        dVar.f9482f0 = -1;
        dVar.f9484g0 = -1;
        dVar.f9486h0 = -1;
        dVar.f9488i0 = -1;
        dVar.f9489j0 = Integer.MIN_VALUE;
        dVar.f9490k0 = Integer.MIN_VALUE;
        dVar.l0 = 0.5f;
        dVar.f9499p0 = new v.d();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.f9645b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            int i9 = c.f9445a.get(index);
            switch (i9) {
                case 1:
                    dVar.f9466V = typedArrayObtainStyledAttributes.getInt(index, dVar.f9466V);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f9498p);
                    dVar.f9498p = resourceId;
                    if (resourceId == -1) {
                        dVar.f9498p = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 3:
                    dVar.f9500q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f9500q);
                    break;
                case 4:
                    float f5 = typedArrayObtainStyledAttributes.getFloat(index, dVar.f9501r) % 360.0f;
                    dVar.f9501r = f5;
                    if (f5 < 0.0f) {
                        dVar.f9501r = (360.0f - f5) % 360.0f;
                    }
                    break;
                case 5:
                    dVar.f9471a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, dVar.f9471a);
                    break;
                case 6:
                    dVar.f9473b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, dVar.f9473b);
                    break;
                case 7:
                    dVar.f9475c = typedArrayObtainStyledAttributes.getFloat(index, dVar.f9475c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f9479e);
                    dVar.f9479e = resourceId2;
                    if (resourceId2 == -1) {
                        dVar.f9479e = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f9481f);
                    dVar.f9481f = resourceId3;
                    if (resourceId3 == -1) {
                        dVar.f9481f = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f9483g);
                    dVar.f9483g = resourceId4;
                    if (resourceId4 == -1) {
                        dVar.f9483g = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f9485h);
                    dVar.f9485h = resourceId5;
                    if (resourceId5 == -1) {
                        dVar.f9485h = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f9487i);
                    dVar.f9487i = resourceId6;
                    if (resourceId6 == -1) {
                        dVar.f9487i = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.j);
                    dVar.j = resourceId7;
                    if (resourceId7 == -1) {
                        dVar.j = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.k);
                    dVar.k = resourceId8;
                    if (resourceId8 == -1) {
                        dVar.k = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f9491l);
                    dVar.f9491l = resourceId9;
                    if (resourceId9 == -1) {
                        dVar.f9491l = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f9492m);
                    dVar.f9492m = resourceId10;
                    if (resourceId10 == -1) {
                        dVar.f9492m = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f9502s);
                    dVar.f9502s = resourceId11;
                    if (resourceId11 == -1) {
                        dVar.f9502s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f9503t);
                    dVar.f9503t = resourceId12;
                    if (resourceId12 == -1) {
                        dVar.f9503t = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f9504u);
                    dVar.f9504u = resourceId13;
                    if (resourceId13 == -1) {
                        dVar.f9504u = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f9505v);
                    dVar.f9505v = resourceId14;
                    if (resourceId14 == -1) {
                        dVar.f9505v = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    dVar.f9506w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f9506w);
                    break;
                case 22:
                    dVar.f9507x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f9507x);
                    break;
                case 23:
                    dVar.f9508y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f9508y);
                    break;
                case 24:
                    dVar.f9509z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f9509z);
                    break;
                case 25:
                    dVar.f9446A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f9446A);
                    break;
                case 26:
                    dVar.f9447B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f9447B);
                    break;
                case 27:
                    dVar.f9467W = typedArrayObtainStyledAttributes.getBoolean(index, dVar.f9467W);
                    break;
                case 28:
                    dVar.f9468X = typedArrayObtainStyledAttributes.getBoolean(index, dVar.f9468X);
                    break;
                case 29:
                    dVar.f9450E = typedArrayObtainStyledAttributes.getFloat(index, dVar.f9450E);
                    break;
                case 30:
                    dVar.f9451F = typedArrayObtainStyledAttributes.getFloat(index, dVar.f9451F);
                    break;
                case 31:
                    int i10 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    dVar.f9456L = i10;
                    if (i10 == 1) {
                        Log.e(TAG, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case 32:
                    int i11 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    dVar.f9457M = i11;
                    if (i11 == 1) {
                        Log.e(TAG, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case 33:
                    try {
                        dVar.f9458N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f9458N);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, dVar.f9458N) == -2) {
                            dVar.f9458N = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        dVar.f9460P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f9460P);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, dVar.f9460P) == -2) {
                            dVar.f9460P = -2;
                        }
                    }
                    break;
                case 35:
                    dVar.f9462R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, dVar.f9462R));
                    dVar.f9456L = 2;
                    break;
                case 36:
                    try {
                        dVar.f9459O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f9459O);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, dVar.f9459O) == -2) {
                            dVar.f9459O = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        dVar.f9461Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f9461Q);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, dVar.f9461Q) == -2) {
                            dVar.f9461Q = -2;
                        }
                    }
                    break;
                case 38:
                    dVar.f9463S = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, dVar.f9463S));
                    dVar.f9457M = 2;
                    break;
                default:
                    switch (i9) {
                        case 44:
                            p.h(dVar, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            dVar.H = typedArrayObtainStyledAttributes.getFloat(index, dVar.H);
                            break;
                        case 46:
                            dVar.f9453I = typedArrayObtainStyledAttributes.getFloat(index, dVar.f9453I);
                            break;
                        case 47:
                            dVar.f9454J = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            dVar.f9455K = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            dVar.f9464T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, dVar.f9464T);
                            break;
                        case 50:
                            dVar.f9465U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, dVar.f9465U);
                            break;
                        case 51:
                            dVar.f9469Y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f9494n);
                            dVar.f9494n = resourceId15;
                            if (resourceId15 == -1) {
                                dVar.f9494n = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, dVar.f9496o);
                            dVar.f9496o = resourceId16;
                            if (resourceId16 == -1) {
                                dVar.f9496o = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 54:
                            dVar.f9449D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f9449D);
                            break;
                        case 55:
                            dVar.f9448C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dVar.f9448C);
                            break;
                        default:
                            switch (i9) {
                                case 64:
                                    p.g(dVar, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    p.g(dVar, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    dVar.f9470Z = typedArrayObtainStyledAttributes.getInt(index, dVar.f9470Z);
                                    break;
                                case 67:
                                    dVar.f9477d = typedArrayObtainStyledAttributes.getBoolean(index, dVar.f9477d);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        dVar.a();
        return dVar;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new v.e();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new e(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        g(attributeSet, i7);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        d dVar = new d(layoutParams);
        dVar.f9471a = -1;
        dVar.f9473b = -1;
        dVar.f9475c = -1.0f;
        dVar.f9477d = true;
        dVar.f9479e = -1;
        dVar.f9481f = -1;
        dVar.f9483g = -1;
        dVar.f9485h = -1;
        dVar.f9487i = -1;
        dVar.j = -1;
        dVar.k = -1;
        dVar.f9491l = -1;
        dVar.f9492m = -1;
        dVar.f9494n = -1;
        dVar.f9496o = -1;
        dVar.f9498p = -1;
        dVar.f9500q = 0;
        dVar.f9501r = 0.0f;
        dVar.f9502s = -1;
        dVar.f9503t = -1;
        dVar.f9504u = -1;
        dVar.f9505v = -1;
        dVar.f9506w = Integer.MIN_VALUE;
        dVar.f9507x = Integer.MIN_VALUE;
        dVar.f9508y = Integer.MIN_VALUE;
        dVar.f9509z = Integer.MIN_VALUE;
        dVar.f9446A = Integer.MIN_VALUE;
        dVar.f9447B = Integer.MIN_VALUE;
        dVar.f9448C = Integer.MIN_VALUE;
        dVar.f9449D = 0;
        dVar.f9450E = 0.5f;
        dVar.f9451F = 0.5f;
        dVar.f9452G = null;
        dVar.H = -1.0f;
        dVar.f9453I = -1.0f;
        dVar.f9454J = 0;
        dVar.f9455K = 0;
        dVar.f9456L = 0;
        dVar.f9457M = 0;
        dVar.f9458N = 0;
        dVar.f9459O = 0;
        dVar.f9460P = 0;
        dVar.f9461Q = 0;
        dVar.f9462R = 1.0f;
        dVar.f9463S = 1.0f;
        dVar.f9464T = -1;
        dVar.f9465U = -1;
        dVar.f9466V = -1;
        dVar.f9467W = false;
        dVar.f9468X = false;
        dVar.f9469Y = null;
        dVar.f9470Z = 0;
        dVar.f9472a0 = true;
        dVar.f9474b0 = true;
        dVar.f9476c0 = false;
        dVar.f9478d0 = false;
        dVar.f9480e0 = false;
        dVar.f9482f0 = -1;
        dVar.f9484g0 = -1;
        dVar.f9486h0 = -1;
        dVar.f9488i0 = -1;
        dVar.f9489j0 = Integer.MIN_VALUE;
        dVar.f9490k0 = Integer.MIN_VALUE;
        dVar.l0 = 0.5f;
        dVar.f9499p0 = new v.d();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) dVar).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) dVar).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) dVar).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) dVar).bottomMargin = marginLayoutParams.bottomMargin;
            dVar.setMarginStart(marginLayoutParams.getMarginStart());
            dVar.setMarginEnd(marginLayoutParams.getMarginEnd());
        }
        if (layoutParams instanceof d) {
            d dVar2 = (d) layoutParams;
            dVar.f9471a = dVar2.f9471a;
            dVar.f9473b = dVar2.f9473b;
            dVar.f9475c = dVar2.f9475c;
            dVar.f9477d = dVar2.f9477d;
            dVar.f9479e = dVar2.f9479e;
            dVar.f9481f = dVar2.f9481f;
            dVar.f9483g = dVar2.f9483g;
            dVar.f9485h = dVar2.f9485h;
            dVar.f9487i = dVar2.f9487i;
            dVar.j = dVar2.j;
            dVar.k = dVar2.k;
            dVar.f9491l = dVar2.f9491l;
            dVar.f9492m = dVar2.f9492m;
            dVar.f9494n = dVar2.f9494n;
            dVar.f9496o = dVar2.f9496o;
            dVar.f9498p = dVar2.f9498p;
            dVar.f9500q = dVar2.f9500q;
            dVar.f9501r = dVar2.f9501r;
            dVar.f9502s = dVar2.f9502s;
            dVar.f9503t = dVar2.f9503t;
            dVar.f9504u = dVar2.f9504u;
            dVar.f9505v = dVar2.f9505v;
            dVar.f9506w = dVar2.f9506w;
            dVar.f9507x = dVar2.f9507x;
            dVar.f9508y = dVar2.f9508y;
            dVar.f9509z = dVar2.f9509z;
            dVar.f9446A = dVar2.f9446A;
            dVar.f9447B = dVar2.f9447B;
            dVar.f9448C = dVar2.f9448C;
            dVar.f9449D = dVar2.f9449D;
            dVar.f9450E = dVar2.f9450E;
            dVar.f9451F = dVar2.f9451F;
            dVar.f9452G = dVar2.f9452G;
            dVar.H = dVar2.H;
            dVar.f9453I = dVar2.f9453I;
            dVar.f9454J = dVar2.f9454J;
            dVar.f9455K = dVar2.f9455K;
            dVar.f9467W = dVar2.f9467W;
            dVar.f9468X = dVar2.f9468X;
            dVar.f9456L = dVar2.f9456L;
            dVar.f9457M = dVar2.f9457M;
            dVar.f9458N = dVar2.f9458N;
            dVar.f9460P = dVar2.f9460P;
            dVar.f9459O = dVar2.f9459O;
            dVar.f9461Q = dVar2.f9461Q;
            dVar.f9462R = dVar2.f9462R;
            dVar.f9463S = dVar2.f9463S;
            dVar.f9464T = dVar2.f9464T;
            dVar.f9465U = dVar2.f9465U;
            dVar.f9466V = dVar2.f9466V;
            dVar.f9472a0 = dVar2.f9472a0;
            dVar.f9474b0 = dVar2.f9474b0;
            dVar.f9476c0 = dVar2.f9476c0;
            dVar.f9478d0 = dVar2.f9478d0;
            dVar.f9482f0 = dVar2.f9482f0;
            dVar.f9484g0 = dVar2.f9484g0;
            dVar.f9486h0 = dVar2.f9486h0;
            dVar.f9488i0 = dVar2.f9488i0;
            dVar.f9489j0 = dVar2.f9489j0;
            dVar.f9490k0 = dVar2.f9490k0;
            dVar.l0 = dVar2.l0;
            dVar.f9469Y = dVar2.f9469Y;
            dVar.f9470Z = dVar2.f9470Z;
            dVar.f9499p0 = dVar2.f9499p0;
        }
        return dVar;
    }
}
