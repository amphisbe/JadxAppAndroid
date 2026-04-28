package io.objectbox.converter;

import E9.g;

/* JADX INFO: loaded from: classes4.dex */
public class IntegerLongMapConverter extends IntegerFlexMapConverter {
    @Override // io.objectbox.converter.FlexObjectConverter
    public boolean shouldRestoreAsLong(g gVar) {
        return true;
    }
}
