package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class ChildHelper {
    private static final boolean DEBUG = false;
    private static final String TAG = "ChildrenHelper";
    final Callback mCallback;
    final Bucket mBucket = new Bucket();
    final List<View> mHiddenViews = new ArrayList();

    public static class Bucket {
        static final int BITS_PER_WORD = 64;
        static final long LAST_BIT = Long.MIN_VALUE;
        long mData = 0;
        Bucket mNext;

        private void ensureNext() {
            if (this.mNext == null) {
                this.mNext = new Bucket();
            }
        }

        public void clear(int i7) {
            if (i7 < 64) {
                this.mData &= ~(1 << i7);
                return;
            }
            Bucket bucket = this.mNext;
            if (bucket != null) {
                bucket.clear(i7 - 64);
            }
        }

        public int countOnesBefore(int i7) {
            Bucket bucket = this.mNext;
            if (bucket == null) {
                return i7 >= 64 ? Long.bitCount(this.mData) : Long.bitCount(this.mData & ((1 << i7) - 1));
            }
            if (i7 < 64) {
                return Long.bitCount(this.mData & ((1 << i7) - 1));
            }
            return Long.bitCount(this.mData) + bucket.countOnesBefore(i7 - 64);
        }

        public boolean get(int i7) {
            if (i7 < 64) {
                return (this.mData & (1 << i7)) != 0;
            }
            ensureNext();
            return this.mNext.get(i7 - 64);
        }

        public void insert(int i7, boolean z3) {
            if (i7 >= 64) {
                ensureNext();
                this.mNext.insert(i7 - 64, z3);
                return;
            }
            long j = this.mData;
            boolean z7 = (Long.MIN_VALUE & j) != 0;
            long j9 = (1 << i7) - 1;
            this.mData = ((j & (~j9)) << 1) | (j & j9);
            if (z3) {
                set(i7);
            } else {
                clear(i7);
            }
            if (z7 || this.mNext != null) {
                ensureNext();
                this.mNext.insert(0, z7);
            }
        }

        public boolean remove(int i7) {
            if (i7 >= 64) {
                ensureNext();
                return this.mNext.remove(i7 - 64);
            }
            long j = 1 << i7;
            long j9 = this.mData;
            boolean z3 = (j9 & j) != 0;
            long j10 = j9 & (~j);
            this.mData = j10;
            long j11 = j - 1;
            this.mData = (j10 & j11) | Long.rotateRight((~j11) & j10, 1);
            Bucket bucket = this.mNext;
            if (bucket != null) {
                if (bucket.get(0)) {
                    set(63);
                }
                this.mNext.remove(0);
            }
            return z3;
        }

        public void reset() {
            this.mData = 0L;
            Bucket bucket = this.mNext;
            if (bucket != null) {
                bucket.reset();
            }
        }

        public void set(int i7) {
            if (i7 < 64) {
                this.mData |= 1 << i7;
            } else {
                ensureNext();
                this.mNext.set(i7 - 64);
            }
        }

        public String toString() {
            if (this.mNext == null) {
                return Long.toBinaryString(this.mData);
            }
            return this.mNext.toString() + "xx" + Long.toBinaryString(this.mData);
        }
    }

    public interface Callback {
        void addView(View view, int i7);

        void attachViewToParent(View view, int i7, ViewGroup.LayoutParams layoutParams);

        void detachViewFromParent(int i7);

        View getChildAt(int i7);

        int getChildCount();

        RecyclerView.ViewHolder getChildViewHolder(View view);

        int indexOfChild(View view);

        void onEnteredHiddenState(View view);

        void onLeftHiddenState(View view);

        void removeAllViews();

        void removeViewAt(int i7);
    }

    public ChildHelper(Callback callback) {
        this.mCallback = callback;
    }

    private int getOffset(int i7) {
        if (i7 < 0) {
            return -1;
        }
        int childCount = this.mCallback.getChildCount();
        int i9 = i7;
        while (i9 < childCount) {
            int iCountOnesBefore = i7 - (i9 - this.mBucket.countOnesBefore(i9));
            if (iCountOnesBefore == 0) {
                while (this.mBucket.get(i9)) {
                    i9++;
                }
                return i9;
            }
            i9 += iCountOnesBefore;
        }
        return -1;
    }

    private void hideViewInternal(View view) {
        this.mHiddenViews.add(view);
        this.mCallback.onEnteredHiddenState(view);
    }

    private boolean unhideViewInternal(View view) {
        if (!this.mHiddenViews.remove(view)) {
            return false;
        }
        this.mCallback.onLeftHiddenState(view);
        return true;
    }

    public void addView(View view, boolean z3) {
        addView(view, -1, z3);
    }

    public void attachViewToParent(View view, int i7, ViewGroup.LayoutParams layoutParams, boolean z3) {
        int childCount = i7 < 0 ? this.mCallback.getChildCount() : getOffset(i7);
        this.mBucket.insert(childCount, z3);
        if (z3) {
            hideViewInternal(view);
        }
        this.mCallback.attachViewToParent(view, childCount, layoutParams);
    }

    public void detachViewFromParent(int i7) {
        int offset = getOffset(i7);
        this.mBucket.remove(offset);
        this.mCallback.detachViewFromParent(offset);
    }

    public View findHiddenNonRemovedView(int i7) {
        int size = this.mHiddenViews.size();
        for (int i9 = 0; i9 < size; i9++) {
            View view = this.mHiddenViews.get(i9);
            RecyclerView.ViewHolder childViewHolder = this.mCallback.getChildViewHolder(view);
            if (childViewHolder.getLayoutPosition() == i7 && !childViewHolder.isInvalid() && !childViewHolder.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    public View getChildAt(int i7) {
        return this.mCallback.getChildAt(getOffset(i7));
    }

    public int getChildCount() {
        return this.mCallback.getChildCount() - this.mHiddenViews.size();
    }

    public View getUnfilteredChildAt(int i7) {
        return this.mCallback.getChildAt(i7);
    }

    public int getUnfilteredChildCount() {
        return this.mCallback.getChildCount();
    }

    public void hide(View view) {
        int iIndexOfChild = this.mCallback.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.mBucket.set(iIndexOfChild);
            hideViewInternal(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public int indexOfChild(View view) {
        int iIndexOfChild = this.mCallback.indexOfChild(view);
        if (iIndexOfChild == -1 || this.mBucket.get(iIndexOfChild)) {
            return -1;
        }
        return iIndexOfChild - this.mBucket.countOnesBefore(iIndexOfChild);
    }

    public boolean isHidden(View view) {
        return this.mHiddenViews.contains(view);
    }

    public void removeAllViewsUnfiltered() {
        this.mBucket.reset();
        for (int size = this.mHiddenViews.size() - 1; size >= 0; size--) {
            this.mCallback.onLeftHiddenState(this.mHiddenViews.get(size));
            this.mHiddenViews.remove(size);
        }
        this.mCallback.removeAllViews();
    }

    public void removeView(View view) {
        int iIndexOfChild = this.mCallback.indexOfChild(view);
        if (iIndexOfChild < 0) {
            return;
        }
        if (this.mBucket.remove(iIndexOfChild)) {
            unhideViewInternal(view);
        }
        this.mCallback.removeViewAt(iIndexOfChild);
    }

    public void removeViewAt(int i7) {
        int offset = getOffset(i7);
        View childAt = this.mCallback.getChildAt(offset);
        if (childAt == null) {
            return;
        }
        if (this.mBucket.remove(offset)) {
            unhideViewInternal(childAt);
        }
        this.mCallback.removeViewAt(offset);
    }

    public boolean removeViewIfHidden(View view) {
        int iIndexOfChild = this.mCallback.indexOfChild(view);
        if (iIndexOfChild == -1) {
            unhideViewInternal(view);
            return true;
        }
        if (!this.mBucket.get(iIndexOfChild)) {
            return false;
        }
        this.mBucket.remove(iIndexOfChild);
        unhideViewInternal(view);
        this.mCallback.removeViewAt(iIndexOfChild);
        return true;
    }

    public String toString() {
        return this.mBucket.toString() + ", hidden list:" + this.mHiddenViews.size();
    }

    public void unhide(View view) {
        int iIndexOfChild = this.mCallback.indexOfChild(view);
        if (iIndexOfChild < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.mBucket.get(iIndexOfChild)) {
            this.mBucket.clear(iIndexOfChild);
            unhideViewInternal(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public void addView(View view, int i7, boolean z3) {
        int childCount = i7 < 0 ? this.mCallback.getChildCount() : getOffset(i7);
        this.mBucket.insert(childCount, z3);
        if (z3) {
            hideViewInternal(view);
        }
        this.mCallback.addView(view, childCount);
    }
}
