package com.mbridge.msdk.playercommon.exoplayer2.source;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public interface ShuffleOrder {

    public static class DefaultShuffleOrder implements ShuffleOrder {
        private final int[] indexInShuffled;
        private final Random random;
        private final int[] shuffled;

        public DefaultShuffleOrder(int i7) {
            this(i7, new Random());
        }

        private static int[] createShuffledList(int i7, Random random) {
            int[] iArr = new int[i7];
            int i9 = 0;
            while (i9 < i7) {
                int i10 = i9 + 1;
                int iNextInt = random.nextInt(i10);
                iArr[i9] = iArr[iNextInt];
                iArr[iNextInt] = i9;
                i9 = i10;
            }
            return iArr;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndClear() {
            return new DefaultShuffleOrder(0, new Random(this.random.nextLong()));
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndInsert(int i7, int i9) {
            int[] iArr = new int[i9];
            int[] iArr2 = new int[i9];
            int i10 = 0;
            int i11 = 0;
            while (i11 < i9) {
                iArr[i11] = this.random.nextInt(this.shuffled.length + 1);
                int i12 = i11 + 1;
                int iNextInt = this.random.nextInt(i12);
                iArr2[i11] = iArr2[iNextInt];
                iArr2[iNextInt] = i11 + i7;
                i11 = i12;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.shuffled.length + i9];
            int i13 = 0;
            int i14 = 0;
            while (true) {
                int[] iArr4 = this.shuffled;
                if (i10 >= iArr4.length + i9) {
                    return new DefaultShuffleOrder(iArr3, new Random(this.random.nextLong()));
                }
                if (i13 >= i9 || i14 != iArr[i13]) {
                    int i15 = i14 + 1;
                    int i16 = iArr4[i14];
                    iArr3[i10] = i16;
                    if (i16 >= i7) {
                        iArr3[i10] = i16 + i9;
                    }
                    i14 = i15;
                } else {
                    iArr3[i10] = iArr2[i13];
                    i13++;
                }
                i10++;
            }
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndRemove(int i7) {
            int[] iArr = new int[this.shuffled.length - 1];
            int i9 = 0;
            boolean z3 = false;
            while (true) {
                int[] iArr2 = this.shuffled;
                if (i9 >= iArr2.length) {
                    return new DefaultShuffleOrder(iArr, new Random(this.random.nextLong()));
                }
                int i10 = iArr2[i9];
                if (i10 == i7) {
                    z3 = true;
                } else {
                    int i11 = z3 ? i9 - 1 : i9;
                    if (i10 > i7) {
                        i10--;
                    }
                    iArr[i11] = i10;
                }
                i9++;
            }
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public int getFirstIndex() {
            int[] iArr = this.shuffled;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public int getLastIndex() {
            int[] iArr = this.shuffled;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public int getLength() {
            return this.shuffled.length;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public int getNextIndex(int i7) {
            int i9 = this.indexInShuffled[i7] + 1;
            int[] iArr = this.shuffled;
            if (i9 < iArr.length) {
                return iArr[i9];
            }
            return -1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public int getPreviousIndex(int i7) {
            int i9 = this.indexInShuffled[i7] - 1;
            if (i9 >= 0) {
                return this.shuffled[i9];
            }
            return -1;
        }

        public DefaultShuffleOrder(int i7, long j) {
            this(i7, new Random(j));
        }

        private DefaultShuffleOrder(int i7, Random random) {
            this(createShuffledList(i7, random), random);
        }

        private DefaultShuffleOrder(int[] iArr, Random random) {
            this.shuffled = iArr;
            this.random = random;
            this.indexInShuffled = new int[iArr.length];
            for (int i7 = 0; i7 < iArr.length; i7++) {
                this.indexInShuffled[iArr[i7]] = i7;
            }
        }
    }

    public static final class UnshuffledShuffleOrder implements ShuffleOrder {
        private final int length;

        public UnshuffledShuffleOrder(int i7) {
            this.length = i7;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndClear() {
            return new UnshuffledShuffleOrder(0);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndInsert(int i7, int i9) {
            return new UnshuffledShuffleOrder(this.length + i9);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndRemove(int i7) {
            return new UnshuffledShuffleOrder(this.length - 1);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public int getFirstIndex() {
            return this.length > 0 ? 0 : -1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public int getLastIndex() {
            int i7 = this.length;
            if (i7 > 0) {
                return i7 - 1;
            }
            return -1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public int getLength() {
            return this.length;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public int getNextIndex(int i7) {
            int i9 = i7 + 1;
            if (i9 < this.length) {
                return i9;
            }
            return -1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public int getPreviousIndex(int i7) {
            int i9 = i7 - 1;
            if (i9 >= 0) {
                return i9;
            }
            return -1;
        }
    }

    ShuffleOrder cloneAndClear();

    ShuffleOrder cloneAndInsert(int i7, int i9);

    ShuffleOrder cloneAndRemove(int i7);

    int getFirstIndex();

    int getLastIndex();

    int getLength();

    int getNextIndex(int i7);

    int getPreviousIndex(int i7);
}
