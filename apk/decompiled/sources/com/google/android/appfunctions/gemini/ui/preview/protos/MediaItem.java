package com.google.android.appfunctions.gemini.ui.preview.protos;

import com.google.android.appfunctions.schema.internal.dependencies.zzar;
import com.google.android.appfunctions.schema.internal.dependencies.zzas;
import com.google.android.appfunctions.schema.internal.dependencies.zzaw;
import com.google.android.appfunctions.schema.internal.dependencies.zzax;
import com.google.android.appfunctions.schema.internal.dependencies.zzbb;
import com.google.android.appfunctions.schema.internal.dependencies.zzbc;
import com.google.android.appfunctions.schema.internal.dependencies.zzbd;
import com.google.android.appfunctions.schema.internal.dependencies.zzcf;
import com.google.android.appfunctions.schema.internal.dependencies.zzcm;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class MediaItem extends zzax<MediaItem, Builder> implements MediaItemOrBuilder {
    private static final MediaItem DEFAULT_INSTANCE;
    public static final int MEDIA_URL_FIELD_NUMBER = 2;
    private static volatile zzcm<MediaItem> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int VIDEO_METADATA_FIELD_NUMBER = 3;
    private int bitField0_;
    private String mediaUrl_ = "";
    private int type_;
    private VideoMetadata videoMetadata_;

    /* JADX INFO: renamed from: com.google.android.appfunctions.gemini.ui.preview.protos.MediaItem$1, reason: invalid class name */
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
    public static final class Builder extends zzar<MediaItem, Builder> implements MediaItemOrBuilder {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public enum Type implements zzbb {
        /* JADX INFO: Fake field, exist only in values array */
        TYPE_UNSPECIFIED(0),
        /* JADX INFO: Fake field, exist only in values array */
        IMAGE(1),
        /* JADX INFO: Fake field, exist only in values array */
        VIDEO(2),
        UNRECOGNIZED(-1);

        public final int f;

        /* JADX INFO: renamed from: com.google.android.appfunctions.gemini.ui.preview.protos.MediaItem$Type$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public class AnonymousClass1 implements zzbc<Type> {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static final class TypeVerifier implements zzbd {
        }

        Type(int i) {
            this.f = i;
        }

        @Override // com.google.android.appfunctions.schema.internal.dependencies.zzbb
        public final int g() {
            if (this != UNRECOGNIZED) {
                return this.f;
            }
            j.x("Can't get the number of an unknown enum value.");
            return 0;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return Integer.toString(this.f);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class VideoMetadata extends zzax<VideoMetadata, Builder> implements VideoMetadataOrBuilder {
        private static final VideoMetadata DEFAULT_INSTANCE;
        public static final int DURATION_MS_FIELD_NUMBER = 1;
        private static volatile zzcm<VideoMetadata> PARSER;
        private int bitField0_;
        private long durationMs_;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static final class Builder extends zzar<VideoMetadata, Builder> implements VideoMetadataOrBuilder {
        }

        static {
            VideoMetadata videoMetadata = new VideoMetadata();
            DEFAULT_INSTANCE = videoMetadata;
            zzax.n(VideoMetadata.class, videoMetadata);
        }

        @Override // com.google.android.appfunctions.schema.internal.dependencies.zzax
        public final Object g(zzaw zzawVar) {
            zzcm zzasVar;
            int iOrdinal = zzawVar.ordinal();
            if (iOrdinal == 0) {
                return (byte) 1;
            }
            if (iOrdinal == 2) {
                return zzax.m(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဂ\u0000", new Object[]{"bitField0_", "durationMs_"});
            }
            if (iOrdinal == 3) {
                return new VideoMetadata();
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
            zzcm<VideoMetadata> zzcmVar = PARSER;
            if (zzcmVar != null) {
                return zzcmVar;
            }
            synchronized (VideoMetadata.class) {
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

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface VideoMetadataOrBuilder extends zzcf {
    }

    static {
        MediaItem mediaItem = new MediaItem();
        DEFAULT_INSTANCE = mediaItem;
        zzax.n(MediaItem.class, mediaItem);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzax
    public final Object g(zzaw zzawVar) {
        zzcm zzasVar;
        int iOrdinal = zzawVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzax.m(DEFAULT_INSTANCE, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ለ\u0001\u0003ဉ\u0002", new Object[]{"bitField0_", "type_", "mediaUrl_", "videoMetadata_"});
        }
        if (iOrdinal == 3) {
            return new MediaItem();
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
        zzcm<MediaItem> zzcmVar = PARSER;
        if (zzcmVar != null) {
            return zzcmVar;
        }
        synchronized (MediaItem.class) {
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
