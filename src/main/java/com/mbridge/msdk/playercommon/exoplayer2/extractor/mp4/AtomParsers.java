package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import android.util.Pair;
import com.adjust.sdk.Constants;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.audio.Ac3Util;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.CodecSpecificDataUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class AtomParsers {
    private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 3;
    private static final String TAG = "AtomParsers";
    private static final int TYPE_vide = Util.getIntegerCodeForString("vide");
    private static final int TYPE_soun = Util.getIntegerCodeForString("soun");
    private static final int TYPE_text = Util.getIntegerCodeForString(MimeTypes.BASE_TYPE_TEXT);
    private static final int TYPE_sbtl = Util.getIntegerCodeForString("sbtl");
    private static final int TYPE_subt = Util.getIntegerCodeForString("subt");
    private static final int TYPE_clcp = Util.getIntegerCodeForString("clcp");
    private static final int TYPE_meta = Util.getIntegerCodeForString(Constants.REFERRER_API_META);

    public static final class ChunkIterator {
        private final ParsableByteArray chunkOffsets;
        private final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        private int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        private int remainingSamplesPerChunkChanges;
        private final ParsableByteArray stsc;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z3) {
            this.stsc = parsableByteArray;
            this.chunkOffsets = parsableByteArray2;
            this.chunkOffsetsAreLongs = z3;
            parsableByteArray2.setPosition(12);
            this.length = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray.setPosition(12);
            this.remainingSamplesPerChunkChanges = parsableByteArray.readUnsignedIntToInt();
            Assertions.checkState(parsableByteArray.readInt() == 1, "first_chunk must be 1");
            this.index = -1;
        }

        public boolean moveNext() {
            int i7 = this.index + 1;
            this.index = i7;
            if (i7 == this.length) {
                return false;
            }
            this.offset = this.chunkOffsetsAreLongs ? this.chunkOffsets.readUnsignedLongToLong() : this.chunkOffsets.readUnsignedInt();
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                this.numSamples = this.stsc.readUnsignedIntToInt();
                this.stsc.skipBytes(4);
                int i9 = this.remainingSamplesPerChunkChanges - 1;
                this.remainingSamplesPerChunkChanges = i9;
                this.nextSamplesPerChunkChangeIndex = i9 > 0 ? this.stsc.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    public interface SampleSizeBox {
        int getSampleCount();

        boolean isFixedSampleSize();

        int readNextSampleSize();
    }

    public static final class StsdData {
        public static final int STSD_HEADER_SIZE = 8;
        public Format format;
        public int nalUnitLengthFieldLength;
        public int requiredSampleTransformation = 0;
        public final TrackEncryptionBox[] trackEncryptionBoxes;

        public StsdData(int i7) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[i7];
        }
    }

    public static final class StszSampleSizeBox implements SampleSizeBox {
        private final ParsableByteArray data;
        private final int fixedSampleSize;
        private final int sampleCount;

        public StszSampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fixedSampleSize = parsableByteArray.readUnsignedIntToInt();
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public boolean isFixedSampleSize() {
            return this.fixedSampleSize != 0;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i7 = this.fixedSampleSize;
            return i7 == 0 ? this.data.readUnsignedIntToInt() : i7;
        }
    }

    public static final class Stz2SampleSizeBox implements SampleSizeBox {
        private int currentByte;
        private final ParsableByteArray data;
        private final int fieldSize;
        private final int sampleCount;
        private int sampleIndex;

        public Stz2SampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fieldSize = parsableByteArray.readUnsignedIntToInt() & 255;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public boolean isFixedSampleSize() {
            return false;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i7 = this.fieldSize;
            if (i7 == 8) {
                return this.data.readUnsignedByte();
            }
            if (i7 == 16) {
                return this.data.readUnsignedShort();
            }
            int i9 = this.sampleIndex;
            this.sampleIndex = i9 + 1;
            if (i9 % 2 != 0) {
                return this.currentByte & 15;
            }
            int unsignedByte = this.data.readUnsignedByte();
            this.currentByte = unsignedByte;
            return (unsignedByte & 240) >> 4;
        }
    }

    public static final class TkhdData {
        private final long duration;
        private final int id;
        private final int rotationDegrees;

        public TkhdData(int i7, long j, int i9) {
            this.id = i7;
            this.duration = j;
            this.rotationDegrees = i9;
        }
    }

    public static final class UnhandledEditListException extends ParserException {
    }

    private AtomParsers() {
    }

    private static boolean canApplyEditWithGaplessInfo(long[] jArr, long j, long j9, long j10) {
        int length = jArr.length - 1;
        return jArr[0] <= j9 && j9 < jArr[Util.constrainValue(3, 0, length)] && jArr[Util.constrainValue(jArr.length - 3, 0, length)] < j10 && j10 <= j;
    }

    private static int findEsdsPosition(ParsableByteArray parsableByteArray, int i7, int i9) {
        int position = parsableByteArray.getPosition();
        while (position - i7 < i9) {
            parsableByteArray.setPosition(position);
            int i10 = parsableByteArray.readInt();
            Assertions.checkArgument(i10 > 0, "childAtomSize should be positive");
            if (parsableByteArray.readInt() == Atom.TYPE_esds) {
                return position;
            }
            position += i10;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void parseAudioSampleEntry(ParsableByteArray parsableByteArray, int i7, int i9, int i10, int i11, String str, boolean z3, DrmInitData drmInitData, StsdData stsdData, int i12) throws ParserException {
        int unsignedShort;
        int unsignedFixedPoint1616;
        int unsignedIntToInt;
        String str2;
        String str3;
        DrmInitData drmInitData2;
        boolean z7;
        int i13;
        int i14;
        int i15;
        int i16 = i9;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i16 + 16);
        int i17 = 0;
        if (z3) {
            unsignedShort = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
        } else {
            parsableByteArray.skipBytes(8);
            unsignedShort = 0;
        }
        int i18 = 2;
        boolean z10 = true;
        if (unsignedShort == 0 || unsignedShort == 1) {
            int unsignedShort2 = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
            unsignedFixedPoint1616 = parsableByteArray.readUnsignedFixedPoint1616();
            if (unsignedShort == 1) {
                parsableByteArray.skipBytes(16);
            }
            unsignedIntToInt = unsignedShort2;
        } else {
            if (unsignedShort != 2) {
                return;
            }
            parsableByteArray.skipBytes(16);
            unsignedFixedPoint1616 = (int) Math.round(parsableByteArray.readDouble());
            unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            parsableByteArray.skipBytes(20);
        }
        int position = parsableByteArray.getPosition();
        int iIntValue = i7;
        if (iIntValue == Atom.TYPE_enca) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i16, i10);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i12] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        DrmInitData drmInitData3 = drmInitDataCopyWithSchemeType;
        int i19 = Atom.TYPE_ac_3;
        String str4 = MimeTypes.AUDIO_RAW;
        String str5 = iIntValue == i19 ? MimeTypes.AUDIO_AC3 : iIntValue == Atom.TYPE_ec_3 ? MimeTypes.AUDIO_E_AC3 : iIntValue == Atom.TYPE_dtsc ? MimeTypes.AUDIO_DTS : (iIntValue == Atom.TYPE_dtsh || iIntValue == Atom.TYPE_dtsl) ? MimeTypes.AUDIO_DTS_HD : iIntValue == Atom.TYPE_dtse ? MimeTypes.AUDIO_DTS_EXPRESS : iIntValue == Atom.TYPE_samr ? MimeTypes.AUDIO_AMR_NB : iIntValue == Atom.TYPE_sawb ? MimeTypes.AUDIO_AMR_WB : (iIntValue == Atom.TYPE_lpcm || iIntValue == Atom.TYPE_sowt) ? MimeTypes.AUDIO_RAW : iIntValue == Atom.TYPE__mp3 ? MimeTypes.AUDIO_MPEG : iIntValue == Atom.TYPE_alac ? MimeTypes.AUDIO_ALAC : null;
        int iIntValue2 = unsignedFixedPoint1616;
        int iIntValue3 = unsignedIntToInt;
        int i20 = position;
        byte[] bArr = null;
        while (i20 - i16 < i10) {
            parsableByteArray.setPosition(i20);
            int i21 = parsableByteArray.readInt();
            Assertions.checkArgument(i21 > 0 ? z10 : i17, "childAtomSize should be positive");
            int i22 = parsableByteArray.readInt();
            int i23 = Atom.TYPE_esds;
            if (i22 == i23) {
                str2 = str5;
                str3 = str4;
                drmInitData2 = drmInitData3;
                z7 = z10;
                i13 = i18;
                i14 = i17;
            } else if (z3 && i22 == Atom.TYPE_wave) {
                str2 = str5;
                str3 = str4;
                drmInitData2 = drmInitData3;
                i13 = i18;
                i14 = i17;
                z7 = true;
            } else {
                if (i22 == Atom.TYPE_dac3) {
                    parsableByteArray.setPosition(i20 + 8);
                    stsdData.format = Ac3Util.parseAc3AnnexFFormat(parsableByteArray, Integer.toString(i11), str, drmInitData3);
                } else if (i22 == Atom.TYPE_dec3) {
                    parsableByteArray.setPosition(i20 + 8);
                    stsdData.format = Ac3Util.parseEAc3AnnexFFormat(parsableByteArray, Integer.toString(i11), str, drmInitData3);
                } else {
                    if (i22 == Atom.TYPE_ddts) {
                        i15 = i20;
                        str2 = str5;
                        str3 = str4;
                        drmInitData2 = drmInitData3;
                        z7 = true;
                        i13 = i18;
                        i14 = i17;
                        stsdData.format = Format.createAudioSampleFormat(Integer.toString(i11), str5, null, -1, -1, iIntValue3, iIntValue2, null, drmInitData2, 0, str);
                        i21 = i21;
                    } else {
                        i15 = i20;
                        str2 = str5;
                        str3 = str4;
                        drmInitData2 = drmInitData3;
                        i13 = i18;
                        i14 = i17;
                        z7 = true;
                        if (i22 == Atom.TYPE_alac) {
                            byte[] bArr2 = new byte[i21];
                            i20 = i15;
                            parsableByteArray.setPosition(i20);
                            parsableByteArray.readBytes(bArr2, i14, i21);
                            bArr = bArr2;
                        }
                        str5 = str2;
                        i20 += i21;
                        i17 = i14;
                        z10 = z7;
                        drmInitData3 = drmInitData2;
                        i18 = i13;
                        str4 = str3;
                        i16 = i9;
                    }
                    i20 = i15;
                    str5 = str2;
                    i20 += i21;
                    i17 = i14;
                    z10 = z7;
                    drmInitData3 = drmInitData2;
                    i18 = i13;
                    str4 = str3;
                    i16 = i9;
                }
                str2 = str5;
                str3 = str4;
                drmInitData2 = drmInitData3;
                i13 = i18;
                i14 = i17;
                z7 = true;
                str5 = str2;
                i20 += i21;
                i17 = i14;
                z10 = z7;
                drmInitData3 = drmInitData2;
                i18 = i13;
                str4 = str3;
                i16 = i9;
            }
            int iFindEsdsPosition = i22 == i23 ? i20 : findEsdsPosition(parsableByteArray, i20, i21);
            if (iFindEsdsPosition != -1) {
                Pair<String, byte[]> esdsFromParent = parseEsdsFromParent(parsableByteArray, iFindEsdsPosition);
                str5 = (String) esdsFromParent.first;
                bArr = (byte[]) esdsFromParent.second;
                if (MimeTypes.AUDIO_AAC.equals(str5)) {
                    Pair<Integer, Integer> aacAudioSpecificConfig = CodecSpecificDataUtil.parseAacAudioSpecificConfig(bArr);
                    iIntValue2 = ((Integer) aacAudioSpecificConfig.first).intValue();
                    iIntValue3 = ((Integer) aacAudioSpecificConfig.second).intValue();
                }
            } else {
                str5 = str2;
            }
            i20 += i21;
            i17 = i14;
            z10 = z7;
            drmInitData3 = drmInitData2;
            i18 = i13;
            str4 = str3;
            i16 = i9;
        }
        String str6 = str5;
        String str7 = str4;
        DrmInitData drmInitData4 = drmInitData3;
        int i24 = i18;
        if (stsdData.format != null || str6 == null) {
            return;
        }
        stsdData.format = Format.createAudioSampleFormat(Integer.toString(i11), str6, null, -1, -1, iIntValue3, iIntValue2, str7.equals(str6) ? i24 : -1, bArr != null ? Collections.singletonList(bArr) : null, drmInitData4, 0, str);
    }

    public static Pair<Integer, TrackEncryptionBox> parseCommonEncryptionSinfFromParent(ParsableByteArray parsableByteArray, int i7, int i9) {
        int i10 = i7 + 8;
        int i11 = -1;
        int i12 = 0;
        String string = null;
        Integer numValueOf = null;
        while (i10 - i7 < i9) {
            parsableByteArray.setPosition(i10);
            int i13 = parsableByteArray.readInt();
            int i14 = parsableByteArray.readInt();
            if (i14 == Atom.TYPE_frma) {
                numValueOf = Integer.valueOf(parsableByteArray.readInt());
            } else if (i14 == Atom.TYPE_schm) {
                parsableByteArray.skipBytes(4);
                string = parsableByteArray.readString(4);
            } else if (i14 == Atom.TYPE_schi) {
                i11 = i10;
                i12 = i13;
            }
            i10 += i13;
        }
        if (!C.CENC_TYPE_cenc.equals(string) && !C.CENC_TYPE_cbc1.equals(string) && !C.CENC_TYPE_cens.equals(string) && !C.CENC_TYPE_cbcs.equals(string)) {
            return null;
        }
        Assertions.checkArgument(numValueOf != null, "frma atom is mandatory");
        Assertions.checkArgument(i11 != -1, "schi atom is mandatory");
        TrackEncryptionBox schiFromParent = parseSchiFromParent(parsableByteArray, i11, i12, string);
        Assertions.checkArgument(schiFromParent != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, schiFromParent);
    }

    private static Pair<long[], long[]> parseEdts(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomOfType;
        if (containerAtom == null || (leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_elst)) == null) {
            return Pair.create(null, null);
        }
        ParsableByteArray parsableByteArray = leafAtomOfType.data;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i7 = 0; i7 < unsignedIntToInt; i7++) {
            jArr[i7] = fullAtomVersion == 1 ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
            jArr2[i7] = fullAtomVersion == 1 ? parsableByteArray.readLong() : parsableByteArray.readInt();
            if (parsableByteArray.readShort() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            parsableByteArray.skipBytes(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static Pair<String, byte[]> parseEsdsFromParent(ParsableByteArray parsableByteArray, int i7) {
        parsableByteArray.setPosition(i7 + 12);
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int unsignedByte = parsableByteArray.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedShort());
        }
        if ((unsignedByte & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if (MimeTypes.AUDIO_MPEG.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS_HD.equals(mimeTypeFromMp4ObjectType)) {
            return Pair.create(mimeTypeFromMp4ObjectType, null);
        }
        parsableByteArray.skipBytes(12);
        parsableByteArray.skipBytes(1);
        int expandableClassSize = parseExpandableClassSize(parsableByteArray);
        byte[] bArr = new byte[expandableClassSize];
        parsableByteArray.readBytes(bArr, 0, expandableClassSize);
        return Pair.create(mimeTypeFromMp4ObjectType, bArr);
    }

    private static int parseExpandableClassSize(ParsableByteArray parsableByteArray) {
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int i7 = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = parsableByteArray.readUnsignedByte();
            i7 = (i7 << 7) | (unsignedByte & 127);
        }
        return i7;
    }

    private static int parseHdlr(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(16);
        int i7 = parsableByteArray.readInt();
        if (i7 == TYPE_soun) {
            return 1;
        }
        if (i7 == TYPE_vide) {
            return 2;
        }
        if (i7 == TYPE_text || i7 == TYPE_sbtl || i7 == TYPE_subt || i7 == TYPE_clcp) {
            return 3;
        }
        return i7 == TYPE_meta ? 4 : -1;
    }

    private static Metadata parseIlst(ParsableByteArray parsableByteArray, int i7) {
        parsableByteArray.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.getPosition() < i7) {
            Metadata.Entry ilstElement = MetadataUtil.parseIlstElement(parsableByteArray);
            if (ilstElement != null) {
                arrayList.add(ilstElement);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static Pair<Long, String> parseMdhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 4 : 8);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        return Pair.create(Long.valueOf(unsignedInt), "" + ((char) (((unsignedShort >> 10) & 31) + 96)) + ((char) (((unsignedShort >> 5) & 31) + 96)) + ((char) ((unsignedShort & 31) + 96)));
    }

    private static Metadata parseMetaAtom(ParsableByteArray parsableByteArray, int i7) {
        parsableByteArray.skipBytes(12);
        while (parsableByteArray.getPosition() < i7) {
            int position = parsableByteArray.getPosition();
            int i9 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_ilst) {
                parsableByteArray.setPosition(position);
                return parseIlst(parsableByteArray, position + i9);
            }
            parsableByteArray.skipBytes(i9 - 8);
        }
        return null;
    }

    private static long parseMvhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        parsableByteArray.skipBytes(Atom.parseFullAtomVersion(parsableByteArray.readInt()) != 0 ? 16 : 8);
        return parsableByteArray.readUnsignedInt();
    }

    private static float parsePaspFromParent(ParsableByteArray parsableByteArray, int i7) {
        parsableByteArray.setPosition(i7 + 8);
        return parsableByteArray.readUnsignedIntToInt() / parsableByteArray.readUnsignedIntToInt();
    }

    private static byte[] parseProjFromParent(ParsableByteArray parsableByteArray, int i7, int i9) {
        int i10 = i7 + 8;
        while (i10 - i7 < i9) {
            parsableByteArray.setPosition(i10);
            int i11 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_proj) {
                return Arrays.copyOfRange(parsableByteArray.data, i10, i11 + i10);
            }
            i10 += i11;
        }
        return null;
    }

    private static Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData(ParsableByteArray parsableByteArray, int i7, int i9) {
        Pair<Integer, TrackEncryptionBox> commonEncryptionSinfFromParent;
        int position = parsableByteArray.getPosition();
        while (position - i7 < i9) {
            parsableByteArray.setPosition(position);
            int i10 = parsableByteArray.readInt();
            Assertions.checkArgument(i10 > 0, "childAtomSize should be positive");
            if (parsableByteArray.readInt() == Atom.TYPE_sinf && (commonEncryptionSinfFromParent = parseCommonEncryptionSinfFromParent(parsableByteArray, position, i10)) != null) {
                return commonEncryptionSinfFromParent;
            }
            position += i10;
        }
        return null;
    }

    private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray parsableByteArray, int i7, int i9, String str) {
        int i10;
        int i11;
        int i12 = i7 + 8;
        while (true) {
            byte[] bArr = null;
            if (i12 - i7 >= i9) {
                return null;
            }
            parsableByteArray.setPosition(i12);
            int i13 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_tenc) {
                int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
                parsableByteArray.skipBytes(1);
                if (fullAtomVersion == 0) {
                    parsableByteArray.skipBytes(1);
                    i11 = 0;
                    i10 = 0;
                } else {
                    int unsignedByte = parsableByteArray.readUnsignedByte();
                    i10 = unsignedByte & 15;
                    i11 = (unsignedByte & 240) >> 4;
                }
                boolean z3 = parsableByteArray.readUnsignedByte() == 1;
                int unsignedByte2 = parsableByteArray.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                parsableByteArray.readBytes(bArr2, 0, 16);
                if (z3 && unsignedByte2 == 0) {
                    int unsignedByte3 = parsableByteArray.readUnsignedByte();
                    bArr = new byte[unsignedByte3];
                    parsableByteArray.readBytes(bArr, 0, unsignedByte3);
                }
                return new TrackEncryptionBox(z3, str, unsignedByte2, bArr2, i11, i10, bArr);
            }
            i12 += i13;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0372 A[EDGE_INSN: B:211:0x0372->B:150:0x0372 BREAK  A[LOOP:5: B:140:0x0335->B:149:0x036c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0469 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.TrackSampleTable parseStbl(com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Track r41, com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom.ContainerAtom r42, com.mbridge.msdk.playercommon.exoplayer2.extractor.GaplessInfoHolder r43) throws com.mbridge.msdk.playercommon.exoplayer2.ParserException {
        /*
            Method dump skipped, instruction units count: 1199
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.parseStbl(com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Track, com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom$ContainerAtom, com.mbridge.msdk.playercommon.exoplayer2.extractor.GaplessInfoHolder):com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.TrackSampleTable");
    }

    private static StsdData parseStsd(ParsableByteArray parsableByteArray, int i7, int i9, String str, DrmInitData drmInitData, boolean z3) throws ParserException {
        parsableByteArray.setPosition(12);
        int i10 = parsableByteArray.readInt();
        StsdData stsdData = new StsdData(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            int position = parsableByteArray.getPosition();
            int i12 = parsableByteArray.readInt();
            Assertions.checkArgument(i12 > 0, "childAtomSize should be positive");
            int i13 = parsableByteArray.readInt();
            if (i13 == Atom.TYPE_avc1 || i13 == Atom.TYPE_avc3 || i13 == Atom.TYPE_encv || i13 == Atom.TYPE_mp4v || i13 == Atom.TYPE_hvc1 || i13 == Atom.TYPE_hev1 || i13 == Atom.TYPE_s263 || i13 == Atom.TYPE_vp08 || i13 == Atom.TYPE_vp09) {
                parseVideoSampleEntry(parsableByteArray, i13, position, i12, i7, i9, drmInitData, stsdData, i11);
            } else if (i13 == Atom.TYPE_mp4a || i13 == Atom.TYPE_enca || i13 == Atom.TYPE_ac_3 || i13 == Atom.TYPE_ec_3 || i13 == Atom.TYPE_dtsc || i13 == Atom.TYPE_dtse || i13 == Atom.TYPE_dtsh || i13 == Atom.TYPE_dtsl || i13 == Atom.TYPE_samr || i13 == Atom.TYPE_sawb || i13 == Atom.TYPE_lpcm || i13 == Atom.TYPE_sowt || i13 == Atom.TYPE__mp3 || i13 == Atom.TYPE_alac) {
                parseAudioSampleEntry(parsableByteArray, i13, position, i12, i7, str, z3, drmInitData, stsdData, i11);
            } else if (i13 == Atom.TYPE_TTML || i13 == Atom.TYPE_tx3g || i13 == Atom.TYPE_wvtt || i13 == Atom.TYPE_stpp || i13 == Atom.TYPE_c608) {
                parseTextSampleEntry(parsableByteArray, i13, position, i12, i7, str, stsdData);
            } else if (i13 == Atom.TYPE_camm) {
                stsdData.format = Format.createSampleFormat(Integer.toString(i7), MimeTypes.APPLICATION_CAMERA_MOTION, null, -1, null);
            }
            parsableByteArray.setPosition(position + i12);
        }
        return stsdData;
    }

    private static void parseTextSampleEntry(ParsableByteArray parsableByteArray, int i7, int i9, int i10, int i11, String str, StsdData stsdData) throws ParserException {
        parsableByteArray.setPosition(i9 + 16);
        int i12 = Atom.TYPE_TTML;
        String str2 = MimeTypes.APPLICATION_TTML;
        List listSingletonList = null;
        long j = Long.MAX_VALUE;
        if (i7 != i12) {
            if (i7 == Atom.TYPE_tx3g) {
                int i13 = i10 - 16;
                byte[] bArr = new byte[i13];
                parsableByteArray.readBytes(bArr, 0, i13);
                listSingletonList = Collections.singletonList(bArr);
                str2 = MimeTypes.APPLICATION_TX3G;
            } else if (i7 == Atom.TYPE_wvtt) {
                str2 = MimeTypes.APPLICATION_MP4VTT;
            } else if (i7 == Atom.TYPE_stpp) {
                j = 0;
            } else {
                if (i7 != Atom.TYPE_c608) {
                    throw new IllegalStateException();
                }
                stsdData.requiredSampleTransformation = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            }
        }
        stsdData.format = Format.createTextSampleFormat(Integer.toString(i11), str2, null, -1, 0, str, -1, null, j, listSingletonList);
    }

    private static TkhdData parseTkhd(ParsableByteArray parsableByteArray) {
        long j;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        int i7 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int position = parsableByteArray.getPosition();
        int i9 = fullAtomVersion == 0 ? 4 : 8;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i11 >= i9) {
                parsableByteArray.skipBytes(i9);
                break;
            }
            if (parsableByteArray.data[position + i11] != -1) {
                long unsignedInt = fullAtomVersion == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
                if (unsignedInt != 0) {
                    j = unsignedInt;
                }
            } else {
                i11++;
            }
        }
        parsableByteArray.skipBytes(16);
        int i12 = parsableByteArray.readInt();
        int i13 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int i14 = parsableByteArray.readInt();
        int i15 = parsableByteArray.readInt();
        if (i12 == 0 && i13 == 65536 && i14 == -65536 && i15 == 0) {
            i10 = 90;
        } else if (i12 == 0 && i13 == -65536 && i14 == 65536 && i15 == 0) {
            i10 = 270;
        } else if (i12 == -65536 && i13 == 0 && i14 == 0 && i15 == -65536) {
            i10 = 180;
        }
        return new TkhdData(i7, j, i10);
    }

    public static Track parseTrak(Atom.ContainerAtom containerAtom, Atom.LeafAtom leafAtom, long j, DrmInitData drmInitData, boolean z3, boolean z7) throws ParserException {
        Atom.LeafAtom leafAtom2;
        long j9;
        long[] jArr;
        long[] jArr2;
        Atom.ContainerAtom containerAtomOfType = containerAtom.getContainerAtomOfType(Atom.TYPE_mdia);
        int hdlr = parseHdlr(containerAtomOfType.getLeafAtomOfType(Atom.TYPE_hdlr).data);
        if (hdlr == -1) {
            return null;
        }
        TkhdData tkhd = parseTkhd(containerAtom.getLeafAtomOfType(Atom.TYPE_tkhd).data);
        if (j == -9223372036854775807L) {
            leafAtom2 = leafAtom;
            j9 = tkhd.duration;
        } else {
            leafAtom2 = leafAtom;
            j9 = j;
        }
        long mvhd = parseMvhd(leafAtom2.data);
        long jScaleLargeTimestamp = j9 != -9223372036854775807L ? Util.scaleLargeTimestamp(j9, 1000000L, mvhd) : -9223372036854775807L;
        Atom.ContainerAtom containerAtomOfType2 = containerAtomOfType.getContainerAtomOfType(Atom.TYPE_minf).getContainerAtomOfType(Atom.TYPE_stbl);
        Pair<Long, String> mdhd = parseMdhd(containerAtomOfType.getLeafAtomOfType(Atom.TYPE_mdhd).data);
        StsdData stsd = parseStsd(containerAtomOfType2.getLeafAtomOfType(Atom.TYPE_stsd).data, tkhd.id, tkhd.rotationDegrees, (String) mdhd.second, drmInitData, z7);
        if (z3) {
            jArr = null;
            jArr2 = null;
        } else {
            Pair<long[], long[]> edts = parseEdts(containerAtom.getContainerAtomOfType(Atom.TYPE_edts));
            long[] jArr3 = (long[]) edts.first;
            jArr2 = (long[]) edts.second;
            jArr = jArr3;
        }
        if (stsd.format == null) {
            return null;
        }
        return new Track(tkhd.id, hdlr, ((Long) mdhd.first).longValue(), mvhd, jScaleLargeTimestamp, stsd.format, stsd.requiredSampleTransformation, stsd.trackEncryptionBoxes, stsd.nalUnitLengthFieldLength, jArr, jArr2);
    }

    public static Metadata parseUdta(Atom.LeafAtom leafAtom, boolean z3) {
        if (z3) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtom.data;
        parsableByteArray.setPosition(8);
        while (parsableByteArray.bytesLeft() >= 8) {
            int position = parsableByteArray.getPosition();
            int i7 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_meta) {
                parsableByteArray.setPosition(position);
                return parseMetaAtom(parsableByteArray, position + i7);
            }
            parsableByteArray.skipBytes(i7 - 8);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x013e A[PHI: r13
  0x013e: PHI (r13v2 int) = (r13v1 int), (r13v3 int) binds: [B:72:0x0133, B:74:0x0136] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void parseVideoSampleEntry(com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray r21, int r22, int r23, int r24, int r25, int r26, com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData r27, com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.StsdData r28, int r29) throws com.mbridge.msdk.playercommon.exoplayer2.ParserException {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.parseVideoSampleEntry(com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray, int, int, int, int, int, com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData, com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers$StsdData, int):void");
    }
}
