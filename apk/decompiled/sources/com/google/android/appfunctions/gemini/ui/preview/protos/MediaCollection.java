package com.google.android.appfunctions.gemini.ui.preview.protos;

import com.google.android.appfunctions.schema.internal.dependencies.zzar;
import com.google.android.appfunctions.schema.internal.dependencies.zzas;
import com.google.android.appfunctions.schema.internal.dependencies.zzaw;
import com.google.android.appfunctions.schema.internal.dependencies.zzax;
import com.google.android.appfunctions.schema.internal.dependencies.zzbh;
import com.google.android.appfunctions.schema.internal.dependencies.zzcm;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class MediaCollection extends zzax<MediaCollection, Builder> implements MediaCollectionOrBuilder {
    private static final MediaCollection DEFAULT_INSTANCE;
    public static final int MEDIA_ITEMS_FIELD_NUMBER = 1;
    private static volatile zzcm<MediaCollection> PARSER;
    private zzbh<MediaItem> mediaItems_ = zzax.h();

    /* JADX INFO: renamed from: com.google.android.appfunctions.gemini.ui.preview.protos.MediaCollection$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[zzaw.values().length];
            a = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder extends zzar<MediaCollection, Builder> implements MediaCollectionOrBuilder {
    }

    static {
        MediaCollection mediaCollection = new MediaCollection();
        DEFAULT_INSTANCE = mediaCollection;
        zzax.n(MediaCollection.class, mediaCollection);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzax
    public final Object g(zzaw zzawVar) {
        zzcm zzasVar;
        int iOrdinal = zzawVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzax.m(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"mediaItems_", MediaItem.class});
        }
        if (iOrdinal == 3) {
            return new MediaCollection();
        }
        if (iOrdinal == 4) {
            return new Builder(DEFAULT_INSTANCE);
        }
        if (iOrdinal == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzcm<MediaCollection> zzcmVar = PARSER;
        if (zzcmVar != null) {
            return zzcmVar;
        }
        synchronized (MediaCollection.class) {
            try {
                zzasVar = PARSER;
                if (zzasVar == null) {
                    zzasVar = new zzas();
                    PARSER = zzasVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzasVar;
    }
}
