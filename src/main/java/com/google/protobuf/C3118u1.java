package com.google.protobuf;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.protobuf.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3118u1 {
    private final ArrayDeque<ByteString> prefixesStack;

    private C3118u1() {
        this.prefixesStack = new ArrayDeque<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteString balance(ByteString byteString, ByteString byteString2) {
        doBalance(byteString);
        doBalance(byteString2);
        ByteString byteStringPop = this.prefixesStack.pop();
        while (!this.prefixesStack.isEmpty()) {
            byteStringPop = new C3127x1(this.prefixesStack.pop(), byteStringPop, null);
        }
        return byteStringPop;
    }

    private void doBalance(ByteString byteString) {
        if (byteString.isBalanced()) {
            insert(byteString);
            return;
        }
        if (!(byteString instanceof C3127x1)) {
            throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + byteString.getClass());
        }
        C3127x1 c3127x1 = (C3127x1) byteString;
        doBalance(c3127x1.left);
        doBalance(c3127x1.right);
    }

    private int getDepthBinForLength(int i7) {
        int iBinarySearch = Arrays.binarySearch(C3127x1.minLengthByDepth, i7);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }

    private void insert(ByteString byteString) {
        C3115t1 c3115t1;
        int depthBinForLength = getDepthBinForLength(byteString.size());
        int iMinLength = C3127x1.minLength(depthBinForLength + 1);
        if (this.prefixesStack.isEmpty() || this.prefixesStack.peek().size() >= iMinLength) {
            this.prefixesStack.push(byteString);
            return;
        }
        int iMinLength2 = C3127x1.minLength(depthBinForLength);
        ByteString byteStringPop = this.prefixesStack.pop();
        while (true) {
            c3115t1 = null;
            if (this.prefixesStack.isEmpty() || this.prefixesStack.peek().size() >= iMinLength2) {
                break;
            } else {
                byteStringPop = new C3127x1(this.prefixesStack.pop(), byteStringPop, c3115t1);
            }
        }
        C3127x1 c3127x1 = new C3127x1(byteStringPop, byteString, c3115t1);
        while (!this.prefixesStack.isEmpty()) {
            if (this.prefixesStack.peek().size() >= C3127x1.minLength(getDepthBinForLength(c3127x1.size()) + 1)) {
                break;
            } else {
                c3127x1 = new C3127x1(this.prefixesStack.pop(), c3127x1, c3115t1);
            }
        }
        this.prefixesStack.push(c3127x1);
    }

    public /* synthetic */ C3118u1(C3115t1 c3115t1) {
        this();
    }
}
