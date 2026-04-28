package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class DefaultAllocator implements Allocator {
    private static final int AVAILABLE_EXTRA_CAPACITY = 100;
    private int allocatedCount;
    private Allocation[] availableAllocations;
    private int availableCount;
    private final int individualAllocationSize;
    private final byte[] initialAllocationBlock;
    private final Allocation[] singleAllocationReleaseHolder;
    private int targetBufferSize;
    private final boolean trimOnReset;

    public DefaultAllocator(boolean z3, int i7) {
        this(z3, i7, 0);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
    public synchronized Allocation allocate() {
        Allocation allocation;
        try {
            this.allocatedCount++;
            int i7 = this.availableCount;
            if (i7 > 0) {
                Allocation[] allocationArr = this.availableAllocations;
                int i9 = i7 - 1;
                this.availableCount = i9;
                allocation = allocationArr[i9];
                allocationArr[i9] = null;
            } else {
                allocation = new Allocation(new byte[this.individualAllocationSize], 0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return allocation;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
    public int getIndividualAllocationLength() {
        return this.individualAllocationSize;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
    public synchronized int getTotalBytesAllocated() {
        return this.allocatedCount * this.individualAllocationSize;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
    public synchronized void release(Allocation allocation) {
        Allocation[] allocationArr = this.singleAllocationReleaseHolder;
        allocationArr[0] = allocation;
        release(allocationArr);
    }

    public synchronized void reset() {
        if (this.trimOnReset) {
            setTargetBufferSize(0);
        }
    }

    public synchronized void setTargetBufferSize(int i7) {
        boolean z3 = i7 < this.targetBufferSize;
        this.targetBufferSize = i7;
        if (z3) {
            trim();
        }
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
    public synchronized void trim() {
        try {
            int i7 = 0;
            int iMax = Math.max(0, Util.ceilDivide(this.targetBufferSize, this.individualAllocationSize) - this.allocatedCount);
            int i9 = this.availableCount;
            if (iMax >= i9) {
                return;
            }
            if (this.initialAllocationBlock != null) {
                int i10 = i9 - 1;
                while (i7 <= i10) {
                    Allocation[] allocationArr = this.availableAllocations;
                    Allocation allocation = allocationArr[i7];
                    byte[] bArr = allocation.data;
                    byte[] bArr2 = this.initialAllocationBlock;
                    if (bArr == bArr2) {
                        i7++;
                    } else {
                        Allocation allocation2 = allocationArr[i10];
                        if (allocation2.data != bArr2) {
                            i10--;
                        } else {
                            allocationArr[i7] = allocation2;
                            allocationArr[i10] = allocation;
                            i10--;
                            i7++;
                        }
                    }
                }
                iMax = Math.max(iMax, i7);
                if (iMax >= this.availableCount) {
                    return;
                }
            }
            Arrays.fill(this.availableAllocations, iMax, this.availableCount, (Object) null);
            this.availableCount = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    public DefaultAllocator(boolean z3, int i7, int i9) {
        Assertions.checkArgument(i7 > 0);
        Assertions.checkArgument(i9 >= 0);
        this.trimOnReset = z3;
        this.individualAllocationSize = i7;
        this.availableCount = i9;
        this.availableAllocations = new Allocation[i9 + 100];
        if (i9 > 0) {
            this.initialAllocationBlock = new byte[i9 * i7];
            for (int i10 = 0; i10 < i9; i10++) {
                this.availableAllocations[i10] = new Allocation(this.initialAllocationBlock, i10 * i7);
            }
        } else {
            this.initialAllocationBlock = null;
        }
        this.singleAllocationReleaseHolder = new Allocation[1];
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
    public synchronized void release(Allocation[] allocationArr) {
        try {
            int i7 = this.availableCount;
            int length = allocationArr.length + i7;
            Allocation[] allocationArr2 = this.availableAllocations;
            if (length >= allocationArr2.length) {
                this.availableAllocations = (Allocation[]) Arrays.copyOf(allocationArr2, Math.max(allocationArr2.length * 2, i7 + allocationArr.length));
            }
            for (Allocation allocation : allocationArr) {
                byte[] bArr = allocation.data;
                if (bArr != this.initialAllocationBlock && bArr.length != this.individualAllocationSize) {
                    throw new IllegalArgumentException("Unexpected allocation: " + System.identityHashCode(allocation.data) + ", " + System.identityHashCode(this.initialAllocationBlock) + ", " + allocation.data.length + ", " + this.individualAllocationSize);
                }
                Allocation[] allocationArr3 = this.availableAllocations;
                int i9 = this.availableCount;
                this.availableCount = i9 + 1;
                allocationArr3[i9] = allocation;
            }
            this.allocatedCount -= allocationArr.length;
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }
}
