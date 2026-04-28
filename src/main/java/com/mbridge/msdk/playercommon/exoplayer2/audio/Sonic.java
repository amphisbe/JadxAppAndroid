package com.mbridge.msdk.playercommon.exoplayer2.audio;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class Sonic {
    private static final int AMDF_FREQUENCY = 4000;
    private static final int MAXIMUM_PITCH = 400;
    private static final int MINIMUM_PITCH = 65;
    private final int channelCount;
    private final short[] downSampleBuffer;
    private short[] inputBuffer;
    private int inputFrameCount;
    private final int inputSampleRateHz;
    private int maxDiff;
    private final int maxPeriod;
    private final int maxRequiredFrameCount;
    private int minDiff;
    private final int minPeriod;
    private int newRatePosition;
    private int oldRatePosition;
    private short[] outputBuffer;
    private int outputFrameCount;
    private final float pitch;
    private short[] pitchBuffer;
    private int pitchFrameCount;
    private int prevMinDiff;
    private int prevPeriod;
    private final float rate;
    private int remainingInputToCopyFrameCount;
    private final float speed;

    public Sonic(int i7, int i9, float f5, float f10, int i10) {
        this.inputSampleRateHz = i7;
        this.channelCount = i9;
        this.speed = f5;
        this.pitch = f10;
        this.rate = i7 / i10;
        this.minPeriod = i7 / 400;
        int i11 = i7 / 65;
        this.maxPeriod = i11;
        int i12 = i11 * 2;
        this.maxRequiredFrameCount = i12;
        this.downSampleBuffer = new short[i12];
        int i13 = i12 * i9;
        this.inputBuffer = new short[i13];
        this.outputBuffer = new short[i13];
        this.pitchBuffer = new short[i13];
    }

    private void adjustRate(float f5, int i7) {
        int i9;
        int i10;
        if (this.outputFrameCount == i7) {
            return;
        }
        int i11 = this.inputSampleRateHz;
        int i12 = (int) (i11 / f5);
        while (true) {
            if (i12 <= 16384 && i11 <= 16384) {
                break;
            }
            i12 /= 2;
            i11 /= 2;
        }
        moveNewSamplesToPitchBuffer(i7);
        int i13 = 0;
        while (true) {
            int i14 = this.pitchFrameCount - 1;
            if (i13 >= i14) {
                removePitchFrames(i14);
                return;
            }
            while (true) {
                i9 = this.oldRatePosition + 1;
                int i15 = i9 * i12;
                i10 = this.newRatePosition;
                if (i15 <= i10 * i11) {
                    break;
                }
                this.outputBuffer = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, 1);
                int i16 = 0;
                while (true) {
                    int i17 = this.channelCount;
                    if (i16 < i17) {
                        this.outputBuffer[(this.outputFrameCount * i17) + i16] = interpolate(this.pitchBuffer, (i17 * i13) + i16, i11, i12);
                        i16++;
                    }
                }
                this.newRatePosition++;
                this.outputFrameCount++;
            }
            this.oldRatePosition = i9;
            if (i9 == i11) {
                this.oldRatePosition = 0;
                Assertions.checkState(i10 == i12);
                this.newRatePosition = 0;
            }
            i13++;
        }
    }

    private void changeSpeed(float f5) {
        int iInsertPitchPeriod;
        int i7 = this.inputFrameCount;
        if (i7 < this.maxRequiredFrameCount) {
            return;
        }
        int iSkipPitchPeriod = 0;
        do {
            if (this.remainingInputToCopyFrameCount > 0) {
                iInsertPitchPeriod = copyInputToOutput(iSkipPitchPeriod);
            } else {
                int iFindPitchPeriod = findPitchPeriod(this.inputBuffer, iSkipPitchPeriod);
                if (f5 > 1.0d) {
                    iSkipPitchPeriod = iFindPitchPeriod + skipPitchPeriod(this.inputBuffer, iSkipPitchPeriod, f5, iFindPitchPeriod) + iSkipPitchPeriod;
                } else {
                    iInsertPitchPeriod = insertPitchPeriod(this.inputBuffer, iSkipPitchPeriod, f5, iFindPitchPeriod);
                }
            }
            iSkipPitchPeriod += iInsertPitchPeriod;
        } while (this.maxRequiredFrameCount + iSkipPitchPeriod <= i7);
        removeProcessedInputFrames(iSkipPitchPeriod);
    }

    private int copyInputToOutput(int i7) {
        int iMin = Math.min(this.maxRequiredFrameCount, this.remainingInputToCopyFrameCount);
        copyToOutput(this.inputBuffer, i7, iMin);
        this.remainingInputToCopyFrameCount -= iMin;
        return iMin;
    }

    private void copyToOutput(short[] sArr, int i7, int i9) {
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i9);
        this.outputBuffer = sArrEnsureSpaceForAdditionalFrames;
        int i10 = this.channelCount;
        System.arraycopy(sArr, i7 * i10, sArrEnsureSpaceForAdditionalFrames, this.outputFrameCount * i10, i10 * i9);
        this.outputFrameCount += i9;
    }

    private void downSampleInput(short[] sArr, int i7, int i9) {
        int i10 = this.maxRequiredFrameCount / i9;
        int i11 = this.channelCount;
        int i12 = i9 * i11;
        int i13 = i7 * i11;
        for (int i14 = 0; i14 < i10; i14++) {
            int i15 = 0;
            for (int i16 = 0; i16 < i12; i16++) {
                i15 += sArr[(i14 * i12) + i13 + i16];
            }
            this.downSampleBuffer[i14] = (short) (i15 / i12);
        }
    }

    private short[] ensureSpaceForAdditionalFrames(short[] sArr, int i7, int i9) {
        int length = sArr.length;
        int i10 = this.channelCount;
        int i11 = length / i10;
        return i7 + i9 <= i11 ? sArr : Arrays.copyOf(sArr, (((i11 * 3) / 2) + i9) * i10);
    }

    private int findPitchPeriod(short[] sArr, int i7) {
        int iFindPitchPeriodInRange;
        int i9 = this.inputSampleRateHz;
        int i10 = i9 > 4000 ? i9 / 4000 : 1;
        if (this.channelCount == 1 && i10 == 1) {
            iFindPitchPeriodInRange = findPitchPeriodInRange(sArr, i7, this.minPeriod, this.maxPeriod);
        } else {
            downSampleInput(sArr, i7, i10);
            int iFindPitchPeriodInRange2 = findPitchPeriodInRange(this.downSampleBuffer, 0, this.minPeriod / i10, this.maxPeriod / i10);
            if (i10 != 1) {
                int i11 = iFindPitchPeriodInRange2 * i10;
                int i12 = i10 * 4;
                int i13 = i11 - i12;
                int i14 = i11 + i12;
                int i15 = this.minPeriod;
                if (i13 < i15) {
                    i13 = i15;
                }
                int i16 = this.maxPeriod;
                if (i14 > i16) {
                    i14 = i16;
                }
                if (this.channelCount == 1) {
                    iFindPitchPeriodInRange = findPitchPeriodInRange(sArr, i7, i13, i14);
                } else {
                    downSampleInput(sArr, i7, 1);
                    iFindPitchPeriodInRange = findPitchPeriodInRange(this.downSampleBuffer, 0, i13, i14);
                }
            } else {
                iFindPitchPeriodInRange = iFindPitchPeriodInRange2;
            }
        }
        int i17 = previousPeriodBetter(this.minDiff, this.maxDiff) ? this.prevPeriod : iFindPitchPeriodInRange;
        this.prevMinDiff = this.minDiff;
        this.prevPeriod = iFindPitchPeriodInRange;
        return i17;
    }

    private int findPitchPeriodInRange(short[] sArr, int i7, int i9, int i10) {
        int i11 = i7 * this.channelCount;
        int i12 = 255;
        int i13 = 1;
        int i14 = 0;
        int i15 = 0;
        while (i9 <= i10) {
            int iAbs = 0;
            for (int i16 = 0; i16 < i9; i16++) {
                iAbs += Math.abs(sArr[i11 + i16] - sArr[(i11 + i9) + i16]);
            }
            if (iAbs * i14 < i13 * i9) {
                i14 = i9;
                i13 = iAbs;
            }
            if (iAbs * i12 > i15 * i9) {
                i12 = i9;
                i15 = iAbs;
            }
            i9++;
        }
        this.minDiff = i13 / i14;
        this.maxDiff = i15 / i12;
        return i14;
    }

    private int insertPitchPeriod(short[] sArr, int i7, float f5, int i9) {
        int i10;
        if (f5 < 0.5f) {
            i10 = (int) ((i9 * f5) / (1.0f - f5));
        } else {
            this.remainingInputToCopyFrameCount = (int) ((((2.0f * f5) - 1.0f) * i9) / (1.0f - f5));
            i10 = i9;
        }
        int i11 = i9 + i10;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i11);
        this.outputBuffer = sArrEnsureSpaceForAdditionalFrames;
        int i12 = this.channelCount;
        System.arraycopy(sArr, i7 * i12, sArrEnsureSpaceForAdditionalFrames, this.outputFrameCount * i12, i12 * i9);
        overlapAdd(i10, this.channelCount, this.outputBuffer, this.outputFrameCount + i9, sArr, i7 + i9, sArr, i7);
        this.outputFrameCount += i11;
        return i10;
    }

    private short interpolate(short[] sArr, int i7, int i9, int i10) {
        short s3 = sArr[i7];
        short s5 = sArr[i7 + this.channelCount];
        int i11 = this.newRatePosition * i9;
        int i12 = this.oldRatePosition;
        int i13 = i12 * i10;
        int i14 = (i12 + 1) * i10;
        int i15 = i14 - i11;
        int i16 = i14 - i13;
        return (short) ((((i16 - i15) * s5) + (s3 * i15)) / i16);
    }

    private void moveNewSamplesToPitchBuffer(int i7) {
        int i9 = this.outputFrameCount - i7;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.pitchBuffer, this.pitchFrameCount, i9);
        this.pitchBuffer = sArrEnsureSpaceForAdditionalFrames;
        short[] sArr = this.outputBuffer;
        int i10 = this.channelCount;
        System.arraycopy(sArr, i7 * i10, sArrEnsureSpaceForAdditionalFrames, this.pitchFrameCount * i10, i10 * i9);
        this.outputFrameCount = i7;
        this.pitchFrameCount += i9;
    }

    private static void overlapAdd(int i7, int i9, short[] sArr, int i10, short[] sArr2, int i11, short[] sArr3, int i12) {
        for (int i13 = 0; i13 < i9; i13++) {
            int i14 = (i10 * i9) + i13;
            int i15 = (i12 * i9) + i13;
            int i16 = (i11 * i9) + i13;
            for (int i17 = 0; i17 < i7; i17++) {
                sArr[i14] = (short) (((sArr3[i15] * i17) + ((i7 - i17) * sArr2[i16])) / i7);
                i14 += i9;
                i16 += i9;
                i15 += i9;
            }
        }
    }

    private boolean previousPeriodBetter(int i7, int i9) {
        return i7 != 0 && this.prevPeriod != 0 && i9 <= i7 * 3 && i7 * 2 > this.prevMinDiff * 3;
    }

    private void processStreamInput() {
        int i7 = this.outputFrameCount;
        float f5 = this.speed;
        float f10 = this.pitch;
        float f11 = f5 / f10;
        float f12 = this.rate * f10;
        double d9 = f11;
        if (d9 > 1.00001d || d9 < 0.99999d) {
            changeSpeed(f11);
        } else {
            copyToOutput(this.inputBuffer, 0, this.inputFrameCount);
            this.inputFrameCount = 0;
        }
        if (f12 != 1.0f) {
            adjustRate(f12, i7);
        }
    }

    private void removePitchFrames(int i7) {
        if (i7 == 0) {
            return;
        }
        short[] sArr = this.pitchBuffer;
        int i9 = this.channelCount;
        System.arraycopy(sArr, i7 * i9, sArr, 0, (this.pitchFrameCount - i7) * i9);
        this.pitchFrameCount -= i7;
    }

    private void removeProcessedInputFrames(int i7) {
        int i9 = this.inputFrameCount - i7;
        short[] sArr = this.inputBuffer;
        int i10 = this.channelCount;
        System.arraycopy(sArr, i7 * i10, sArr, 0, i10 * i9);
        this.inputFrameCount = i9;
    }

    private int skipPitchPeriod(short[] sArr, int i7, float f5, int i9) {
        int i10;
        if (f5 >= 2.0f) {
            i10 = (int) (i9 / (f5 - 1.0f));
        } else {
            this.remainingInputToCopyFrameCount = (int) (((2.0f - f5) * i9) / (f5 - 1.0f));
            i10 = i9;
        }
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i10);
        this.outputBuffer = sArrEnsureSpaceForAdditionalFrames;
        overlapAdd(i10, this.channelCount, sArrEnsureSpaceForAdditionalFrames, this.outputFrameCount, sArr, i7, sArr, i7 + i9);
        this.outputFrameCount += i10;
        return i10;
    }

    public void flush() {
        this.inputFrameCount = 0;
        this.outputFrameCount = 0;
        this.pitchFrameCount = 0;
        this.oldRatePosition = 0;
        this.newRatePosition = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.prevPeriod = 0;
        this.prevMinDiff = 0;
        this.minDiff = 0;
        this.maxDiff = 0;
    }

    public int getFramesAvailable() {
        return this.outputFrameCount;
    }

    public void getOutput(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.channelCount, this.outputFrameCount);
        shortBuffer.put(this.outputBuffer, 0, this.channelCount * iMin);
        int i7 = this.outputFrameCount - iMin;
        this.outputFrameCount = i7;
        short[] sArr = this.outputBuffer;
        int i9 = this.channelCount;
        System.arraycopy(sArr, iMin * i9, sArr, 0, i7 * i9);
    }

    public void queueEndOfStream() {
        int i7;
        int i9 = this.inputFrameCount;
        float f5 = this.speed;
        float f10 = this.pitch;
        int i10 = this.outputFrameCount + ((int) ((((i9 / (f5 / f10)) + this.pitchFrameCount) / (this.rate * f10)) + 0.5f));
        this.inputBuffer = ensureSpaceForAdditionalFrames(this.inputBuffer, i9, (this.maxRequiredFrameCount * 2) + i9);
        int i11 = 0;
        while (true) {
            i7 = this.maxRequiredFrameCount * 2;
            int i12 = this.channelCount;
            if (i11 >= i7 * i12) {
                break;
            }
            this.inputBuffer[(i12 * i9) + i11] = 0;
            i11++;
        }
        this.inputFrameCount += i7;
        processStreamInput();
        if (this.outputFrameCount > i10) {
            this.outputFrameCount = i10;
        }
        this.inputFrameCount = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.pitchFrameCount = 0;
    }

    public void queueInput(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i7 = this.channelCount;
        int i9 = iRemaining / i7;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.inputBuffer, this.inputFrameCount, i9);
        this.inputBuffer = sArrEnsureSpaceForAdditionalFrames;
        shortBuffer.get(sArrEnsureSpaceForAdditionalFrames, this.inputFrameCount * this.channelCount, ((i7 * i9) * 2) / 2);
        this.inputFrameCount += i9;
        processStreamInput();
    }
}
