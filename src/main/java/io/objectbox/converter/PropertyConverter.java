package io.objectbox.converter;

/* JADX INFO: loaded from: classes4.dex */
public interface PropertyConverter<P, D> {
    D convertToDatabaseValue(P p7);

    P convertToEntityProperty(D d9);
}
