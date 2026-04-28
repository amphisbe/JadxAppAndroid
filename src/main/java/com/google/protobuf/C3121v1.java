package com.google.protobuf;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.protobuf.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3121v1 implements Iterator {
    private final ArrayDeque<C3127x1> breadCrumbs;
    private AbstractC3110s next;

    public /* synthetic */ C3121v1(ByteString byteString, C3115t1 c3115t1) {
        this(byteString);
    }

    private AbstractC3110s getLeafByLeft(ByteString byteString) {
        while (byteString instanceof C3127x1) {
            C3127x1 c3127x1 = (C3127x1) byteString;
            this.breadCrumbs.push(c3127x1);
            byteString = c3127x1.left;
        }
        return (AbstractC3110s) byteString;
    }

    private AbstractC3110s getNextNonEmptyLeaf() {
        AbstractC3110s leafByLeft;
        do {
            ArrayDeque<C3127x1> arrayDeque = this.breadCrumbs;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                return null;
            }
            leafByLeft = getLeafByLeft(this.breadCrumbs.pop().right);
        } while (leafByLeft.isEmpty());
        return leafByLeft;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.next != null;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    private C3121v1(ByteString byteString) {
        if (!(byteString instanceof C3127x1)) {
            this.breadCrumbs = null;
            this.next = (AbstractC3110s) byteString;
            return;
        }
        C3127x1 c3127x1 = (C3127x1) byteString;
        ArrayDeque<C3127x1> arrayDeque = new ArrayDeque<>(c3127x1.getTreeDepth());
        this.breadCrumbs = arrayDeque;
        arrayDeque.push(c3127x1);
        this.next = getLeafByLeft(c3127x1.left);
    }

    @Override // java.util.Iterator
    public AbstractC3110s next() {
        AbstractC3110s abstractC3110s = this.next;
        if (abstractC3110s == null) {
            throw new NoSuchElementException();
        }
        this.next = getNextNonEmptyLeaf();
        return abstractC3110s;
    }
}
