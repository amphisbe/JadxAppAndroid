package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class Sniffer {
    private static final int[] COMPATIBLE_BRANDS = {Util.getIntegerCodeForString("isom"), Util.getIntegerCodeForString("iso2"), Util.getIntegerCodeForString("iso3"), Util.getIntegerCodeForString("iso4"), Util.getIntegerCodeForString("iso5"), Util.getIntegerCodeForString("iso6"), Util.getIntegerCodeForString("avc1"), Util.getIntegerCodeForString("hvc1"), Util.getIntegerCodeForString("hev1"), Util.getIntegerCodeForString("mp41"), Util.getIntegerCodeForString("mp42"), Util.getIntegerCodeForString("3g2a"), Util.getIntegerCodeForString("3g2b"), Util.getIntegerCodeForString("3gr6"), Util.getIntegerCodeForString("3gs6"), Util.getIntegerCodeForString("3ge6"), Util.getIntegerCodeForString("3gg6"), Util.getIntegerCodeForString("M4V "), Util.getIntegerCodeForString("M4A "), Util.getIntegerCodeForString("f4v "), Util.getIntegerCodeForString("kddi"), Util.getIntegerCodeForString("M4VP"), Util.getIntegerCodeForString("qt  "), Util.getIntegerCodeForString("MSNV")};
    private static final int SEARCH_LENGTH = 4096;

    private Sniffer() {
    }

    private static boolean isCompatibleBrand(int i7) {
        if ((i7 >>> 8) == Util.getIntegerCodeForString("3gp")) {
            return true;
        }
        for (int i9 : COMPATIBLE_BRANDS) {
            if (i9 == i7) {
                return true;
            }
        }
        return false;
    }

    public static boolean sniffFragmented(ExtractorInput extractorInput) throws InterruptedException, IOException {
        return sniffInternal(extractorInput, true);
    }

    private static boolean sniffInternal(ExtractorInput extractorInput, boolean z3) throws InterruptedException, IOException {
        boolean z7;
        boolean z10;
        int i7;
        long length = extractorInput.getLength();
        long j = -1;
        if (length == -1 || length > 4096) {
            length = 4096;
        }
        int i9 = (int) length;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        int i10 = 0;
        boolean z11 = false;
        while (i10 < i9) {
            parsableByteArray.reset(8);
            extractorInput.peekFully(parsableByteArray.data, 0, 8);
            long unsignedInt = parsableByteArray.readUnsignedInt();
            int i11 = parsableByteArray.readInt();
            if (unsignedInt == 1) {
                extractorInput.peekFully(parsableByteArray.data, 8, 8);
                parsableByteArray.setLimit(16);
                i7 = 16;
                unsignedInt = parsableByteArray.readUnsignedLongToLong();
            } else {
                if (unsignedInt == 0) {
                    long length2 = extractorInput.getLength();
                    if (length2 != j) {
                        unsignedInt = ((long) 8) + (length2 - extractorInput.getPosition());
                    }
                }
                i7 = 8;
            }
            long j9 = i7;
            if (unsignedInt < j9) {
                return false;
            }
            i10 += i7;
            if (i11 != Atom.TYPE_moov) {
                if (i11 == Atom.TYPE_moof || i11 == Atom.TYPE_mvex) {
                    z7 = true;
                    z10 = true;
                    break;
                }
                if ((((long) i10) + unsignedInt) - j9 >= i9) {
                    break;
                }
                int i12 = (int) (unsignedInt - j9);
                i10 += i12;
                if (i11 == Atom.TYPE_ftyp) {
                    if (i12 < 8) {
                        return false;
                    }
                    parsableByteArray.reset(i12);
                    extractorInput.peekFully(parsableByteArray.data, 0, i12);
                    int i13 = i12 / 4;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= i13) {
                            break;
                        }
                        if (i14 == 1) {
                            parsableByteArray.skipBytes(4);
                        } else if (isCompatibleBrand(parsableByteArray.readInt())) {
                            z11 = true;
                            break;
                        }
                        i14++;
                    }
                    if (!z11) {
                        return false;
                    }
                } else if (i12 != 0) {
                    extractorInput.advancePeekPosition(i12);
                }
                j = -1;
            }
        }
        z7 = true;
        z10 = false;
        if (z11 && z3 == z10) {
            return z7;
        }
        return false;
    }

    public static boolean sniffUnfragmented(ExtractorInput extractorInput) throws InterruptedException, IOException {
        return sniffInternal(extractorInput, false);
    }
}
