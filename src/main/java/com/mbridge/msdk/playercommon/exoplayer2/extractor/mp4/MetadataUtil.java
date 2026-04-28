package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import Z1.a;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ApicFrame;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.CommentFrame;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Frame;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.InternalFrame;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.TextInformationFrame;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
final class MetadataUtil {
    private static final String LANGUAGE_UNDEFINED = "und";
    private static final String TAG = "MetadataUtil";
    private static final int SHORT_TYPE_NAME_1 = Util.getIntegerCodeForString("nam");
    private static final int SHORT_TYPE_NAME_2 = Util.getIntegerCodeForString("trk");
    private static final int SHORT_TYPE_COMMENT = Util.getIntegerCodeForString("cmt");
    private static final int SHORT_TYPE_YEAR = Util.getIntegerCodeForString("day");
    private static final int SHORT_TYPE_ARTIST = Util.getIntegerCodeForString("ART");
    private static final int SHORT_TYPE_ENCODER = Util.getIntegerCodeForString("too");
    private static final int SHORT_TYPE_ALBUM = Util.getIntegerCodeForString("alb");
    private static final int SHORT_TYPE_COMPOSER_1 = Util.getIntegerCodeForString("com");
    private static final int SHORT_TYPE_COMPOSER_2 = Util.getIntegerCodeForString("wrt");
    private static final int SHORT_TYPE_LYRICS = Util.getIntegerCodeForString("lyr");
    private static final int SHORT_TYPE_GENRE = Util.getIntegerCodeForString("gen");
    private static final int TYPE_COVER_ART = Util.getIntegerCodeForString("covr");
    private static final int TYPE_GENRE = Util.getIntegerCodeForString("gnre");
    private static final int TYPE_GROUPING = Util.getIntegerCodeForString("grp");
    private static final int TYPE_DISK_NUMBER = Util.getIntegerCodeForString("disk");
    private static final int TYPE_TRACK_NUMBER = Util.getIntegerCodeForString("trkn");
    private static final int TYPE_TEMPO = Util.getIntegerCodeForString("tmpo");
    private static final int TYPE_COMPILATION = Util.getIntegerCodeForString("cpil");
    private static final int TYPE_ALBUM_ARTIST = Util.getIntegerCodeForString("aART");
    private static final int TYPE_SORT_TRACK_NAME = Util.getIntegerCodeForString("sonm");
    private static final int TYPE_SORT_ALBUM = Util.getIntegerCodeForString("soal");
    private static final int TYPE_SORT_ARTIST = Util.getIntegerCodeForString("soar");
    private static final int TYPE_SORT_ALBUM_ARTIST = Util.getIntegerCodeForString("soaa");
    private static final int TYPE_SORT_COMPOSER = Util.getIntegerCodeForString("soco");
    private static final int TYPE_RATING = Util.getIntegerCodeForString("rtng");
    private static final int TYPE_GAPLESS_ALBUM = Util.getIntegerCodeForString("pgap");
    private static final int TYPE_TV_SORT_SHOW = Util.getIntegerCodeForString("sosn");
    private static final int TYPE_TV_SHOW = Util.getIntegerCodeForString("tvsh");
    private static final int TYPE_INTERNAL = Util.getIntegerCodeForString(InternalFrame.ID);
    private static final String[] STANDARD_GENRES = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop"};

    private MetadataUtil() {
    }

    private static CommentFrame parseCommentAttribute(int i7, ParsableByteArray parsableByteArray) {
        int i9 = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == Atom.TYPE_data) {
            parsableByteArray.skipBytes(8);
            String nullTerminatedString = parsableByteArray.readNullTerminatedString(i9 - 16);
            return new CommentFrame("und", nullTerminatedString, nullTerminatedString);
        }
        Log.w(TAG, "Failed to parse comment attribute: " + Atom.getAtomTypeString(i7));
        return null;
    }

    private static ApicFrame parseCoverArt(ParsableByteArray parsableByteArray) {
        int i7 = parsableByteArray.readInt();
        if (parsableByteArray.readInt() != Atom.TYPE_data) {
            Log.w(TAG, "Failed to parse cover art attribute");
            return null;
        }
        int fullAtomFlags = Atom.parseFullAtomFlags(parsableByteArray.readInt());
        String str = fullAtomFlags == 13 ? "image/jpeg" : fullAtomFlags == 14 ? "image/png" : null;
        if (str == null) {
            a.w(fullAtomFlags, "Unrecognized cover art flags: ", TAG);
            return null;
        }
        parsableByteArray.skipBytes(4);
        int i9 = i7 - 16;
        byte[] bArr = new byte[i9];
        parsableByteArray.readBytes(bArr, 0, i9);
        return new ApicFrame(str, null, 3, bArr);
    }

    public static Metadata.Entry parseIlstElement(ParsableByteArray parsableByteArray) {
        int i7 = parsableByteArray.readInt() + parsableByteArray.getPosition();
        int i9 = parsableByteArray.readInt();
        int i10 = (i9 >> 24) & 255;
        try {
            if (i10 == 169 || i10 == 65533) {
                int i11 = 16777215 & i9;
                if (i11 == SHORT_TYPE_COMMENT) {
                    return parseCommentAttribute(i9, parsableByteArray);
                }
                if (i11 != SHORT_TYPE_NAME_1 && i11 != SHORT_TYPE_NAME_2) {
                    if (i11 != SHORT_TYPE_COMPOSER_1 && i11 != SHORT_TYPE_COMPOSER_2) {
                        if (i11 == SHORT_TYPE_YEAR) {
                            return parseTextAttribute(i9, "TDRC", parsableByteArray);
                        }
                        if (i11 == SHORT_TYPE_ARTIST) {
                            return parseTextAttribute(i9, "TPE1", parsableByteArray);
                        }
                        if (i11 == SHORT_TYPE_ENCODER) {
                            return parseTextAttribute(i9, "TSSE", parsableByteArray);
                        }
                        if (i11 == SHORT_TYPE_ALBUM) {
                            return parseTextAttribute(i9, "TALB", parsableByteArray);
                        }
                        if (i11 == SHORT_TYPE_LYRICS) {
                            return parseTextAttribute(i9, "USLT", parsableByteArray);
                        }
                        if (i11 == SHORT_TYPE_GENRE) {
                            return parseTextAttribute(i9, "TCON", parsableByteArray);
                        }
                        if (i11 == TYPE_GROUPING) {
                            return parseTextAttribute(i9, "TIT1", parsableByteArray);
                        }
                    }
                    return parseTextAttribute(i9, "TCOM", parsableByteArray);
                }
                return parseTextAttribute(i9, "TIT2", parsableByteArray);
            }
            if (i9 == TYPE_GENRE) {
                return parseStandardGenreAttribute(parsableByteArray);
            }
            if (i9 == TYPE_DISK_NUMBER) {
                return parseIndexAndCountAttribute(i9, "TPOS", parsableByteArray);
            }
            if (i9 == TYPE_TRACK_NUMBER) {
                return parseIndexAndCountAttribute(i9, "TRCK", parsableByteArray);
            }
            if (i9 == TYPE_TEMPO) {
                return parseUint8Attribute(i9, "TBPM", parsableByteArray, true, false);
            }
            if (i9 == TYPE_COMPILATION) {
                return parseUint8Attribute(i9, "TCMP", parsableByteArray, true, true);
            }
            if (i9 == TYPE_COVER_ART) {
                return parseCoverArt(parsableByteArray);
            }
            if (i9 == TYPE_ALBUM_ARTIST) {
                return parseTextAttribute(i9, "TPE2", parsableByteArray);
            }
            if (i9 == TYPE_SORT_TRACK_NAME) {
                return parseTextAttribute(i9, "TSOT", parsableByteArray);
            }
            if (i9 == TYPE_SORT_ALBUM) {
                return parseTextAttribute(i9, "TSO2", parsableByteArray);
            }
            if (i9 == TYPE_SORT_ARTIST) {
                return parseTextAttribute(i9, "TSOA", parsableByteArray);
            }
            if (i9 == TYPE_SORT_ALBUM_ARTIST) {
                return parseTextAttribute(i9, "TSOP", parsableByteArray);
            }
            if (i9 == TYPE_SORT_COMPOSER) {
                return parseTextAttribute(i9, "TSOC", parsableByteArray);
            }
            if (i9 == TYPE_RATING) {
                return parseUint8Attribute(i9, "ITUNESADVISORY", parsableByteArray, false, false);
            }
            if (i9 == TYPE_GAPLESS_ALBUM) {
                return parseUint8Attribute(i9, "ITUNESGAPLESS", parsableByteArray, false, true);
            }
            if (i9 == TYPE_TV_SORT_SHOW) {
                return parseTextAttribute(i9, "TVSHOWSORT", parsableByteArray);
            }
            if (i9 == TYPE_TV_SHOW) {
                return parseTextAttribute(i9, "TVSHOW", parsableByteArray);
            }
            if (i9 == TYPE_INTERNAL) {
                return parseInternalAttribute(parsableByteArray, i7);
            }
            Log.d(TAG, "Skipped unknown metadata entry: " + Atom.getAtomTypeString(i9));
            parsableByteArray.setPosition(i7);
            return null;
        } finally {
            parsableByteArray.setPosition(i7);
        }
    }

    private static TextInformationFrame parseIndexAndCountAttribute(int i7, String str, ParsableByteArray parsableByteArray) {
        int i9 = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == Atom.TYPE_data && i9 >= 22) {
            parsableByteArray.skipBytes(10);
            int unsignedShort = parsableByteArray.readUnsignedShort();
            if (unsignedShort > 0) {
                String strK = AbstractC3879d.k(unsignedShort, "");
                int unsignedShort2 = parsableByteArray.readUnsignedShort();
                if (unsignedShort2 > 0) {
                    strK = strK + "/" + unsignedShort2;
                }
                return new TextInformationFrame(str, null, strK);
            }
        }
        Log.w(TAG, "Failed to parse index/count attribute: " + Atom.getAtomTypeString(i7));
        return null;
    }

    private static Id3Frame parseInternalAttribute(ParsableByteArray parsableByteArray, int i7) {
        String nullTerminatedString = null;
        String nullTerminatedString2 = null;
        int i9 = -1;
        int i10 = -1;
        while (parsableByteArray.getPosition() < i7) {
            int position = parsableByteArray.getPosition();
            int i11 = parsableByteArray.readInt();
            int i12 = parsableByteArray.readInt();
            parsableByteArray.skipBytes(4);
            if (i12 == Atom.TYPE_mean) {
                nullTerminatedString = parsableByteArray.readNullTerminatedString(i11 - 12);
            } else if (i12 == Atom.TYPE_name) {
                nullTerminatedString2 = parsableByteArray.readNullTerminatedString(i11 - 12);
            } else {
                if (i12 == Atom.TYPE_data) {
                    i9 = position;
                    i10 = i11;
                }
                parsableByteArray.skipBytes(i11 - 12);
            }
        }
        if (nullTerminatedString == null || nullTerminatedString2 == null || i9 == -1) {
            return null;
        }
        parsableByteArray.setPosition(i9);
        parsableByteArray.skipBytes(16);
        return new InternalFrame(nullTerminatedString, nullTerminatedString2, parsableByteArray.readNullTerminatedString(i10 - 16));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.TextInformationFrame parseStandardGenreAttribute(com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray r3) {
        /*
            int r3 = parseUint8AttributeValue(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.MetadataUtil.STANDARD_GENRES
            int r2 = r1.length
            if (r3 > r2) goto L11
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L12
        L11:
            r3 = r0
        L12:
            if (r3 == 0) goto L1c
            com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.TextInformationFrame r1 = new com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.TextInformationFrame
            java.lang.String r2 = "TCON"
            r1.<init>(r2, r0, r3)
            return r1
        L1c:
            java.lang.String r3 = "MetadataUtil"
            java.lang.String r1 = "Failed to parse standard genre code"
            android.util.Log.w(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.MetadataUtil.parseStandardGenreAttribute(com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray):com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.TextInformationFrame");
    }

    private static TextInformationFrame parseTextAttribute(int i7, String str, ParsableByteArray parsableByteArray) {
        int i9 = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == Atom.TYPE_data) {
            parsableByteArray.skipBytes(8);
            return new TextInformationFrame(str, null, parsableByteArray.readNullTerminatedString(i9 - 16));
        }
        Log.w(TAG, "Failed to parse text attribute: " + Atom.getAtomTypeString(i7));
        return null;
    }

    private static Id3Frame parseUint8Attribute(int i7, String str, ParsableByteArray parsableByteArray, boolean z3, boolean z7) {
        int uint8AttributeValue = parseUint8AttributeValue(parsableByteArray);
        if (z7) {
            uint8AttributeValue = Math.min(1, uint8AttributeValue);
        }
        if (uint8AttributeValue >= 0) {
            return z3 ? new TextInformationFrame(str, null, Integer.toString(uint8AttributeValue)) : new CommentFrame("und", str, Integer.toString(uint8AttributeValue));
        }
        Log.w(TAG, "Failed to parse uint8 attribute: " + Atom.getAtomTypeString(i7));
        return null;
    }

    private static int parseUint8AttributeValue(ParsableByteArray parsableByteArray) {
        parsableByteArray.skipBytes(4);
        if (parsableByteArray.readInt() == Atom.TYPE_data) {
            parsableByteArray.skipBytes(8);
            return parsableByteArray.readUnsignedByte();
        }
        Log.w(TAG, "Failed to parse uint8 attribute value");
        return -1;
    }
}
