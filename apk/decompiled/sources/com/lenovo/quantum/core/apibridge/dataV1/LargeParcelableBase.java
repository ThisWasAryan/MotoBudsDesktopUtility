package com.lenovo.quantum.core.apibridge.dataV1;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SharedMemory;
import android.system.ErrnoException;
import android.system.OsConstants;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.sdk.logging.Logger;
import defpackage.e3;
import defpackage.j;
import defpackage.wa;
import java.io.Closeable;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b&\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001dB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH$J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H$J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0004H$J\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u000fH\u0002J\"\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0018\u001a\u00020\u000fH\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016J\u0010\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\nH\u0002J\"\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\nH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/lenovo/quantum/core/apibridge/dataV1/LargeParcelableBase;", "Landroid/os/Parcelable;", "Ljava/io/Closeable;", "inParcel", "Landroid/os/Parcel;", "<init>", "(Landroid/os/Parcel;)V", "mLock", "", "mSharedMemory", "Landroid/os/SharedMemory;", "serialize", "", "dest", "flags", "", "serializeNullPayload", "deserialize", "src", "writeToParcel", "updatePayloadSize", "startPosition", "writeSharedMemoryCompatibleToParcel", "memory", "describeContents", "close", "deserializeSharedMemoryAndClose", "serializeMemoryFdOrPayloadToParcel", "sharedMemory", "Companion", "sdk_release"}, k = 1, mv = {2, 2, LargeParcelableBase.FD_HEADER}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class LargeParcelableBase implements Parcelable, Closeable {
    private static final int DBG_DUMP_LENGTH = 16;
    private static final int FD_HEADER = 0;
    public static final int MAX_DIRECT_PAYLOAD_SIZE = 32768;
    private static final int NONNULL_PAYLOAD = 1;
    private static final int NULL_PAYLOAD = 0;

    @NotNull
    private final Object mLock = new Object();

    @Nullable
    private SharedMemory mSharedMemory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private static final boolean DBG_PAYLOAD = Logger.INSTANCE.getDEBUG();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class Companion {
        public static Parcel copyFromSharedMemory(SharedMemory sharedMemory) {
            sharedMemory.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.getClass();
            ByteBuffer byteBufferMapReadOnly = null;
            try {
                try {
                    byteBufferMapReadOnly = sharedMemory.mapReadOnly();
                    int iLimit = byteBufferMapReadOnly.limit();
                    byte[] bArr = new byte[iLimit];
                    byteBufferMapReadOnly.get(bArr);
                    parcelObtain.unmarshall(bArr, LargeParcelableBase.FD_HEADER, iLimit);
                    parcelObtain.setDataPosition(LargeParcelableBase.FD_HEADER);
                    if (LargeParcelableBase.DBG_PAYLOAD) {
                        int iMin = Math.min(16, iLimit);
                        StringBuilder sb = new StringBuilder();
                        sb.append("unmarshalled:");
                        int iDataPosition = parcelObtain.dataPosition();
                        byte[] bArrMarshall = parcelObtain.marshall();
                        for (int i = LargeParcelableBase.FD_HEADER; i < iMin; i++) {
                            sb.append((int) bArrMarshall[i]);
                            if (i != iMin - 1) {
                                sb.append(',');
                            }
                        }
                        sb.append("=startPosition:");
                        sb.append(iDataPosition);
                        sb.append("=memory:");
                        for (int i2 = LargeParcelableBase.FD_HEADER; i2 < iMin; i2++) {
                            sb.append((int) byteBufferMapReadOnly.get(i2));
                            if (i2 != iMin - 1) {
                                sb.append(',');
                            }
                        }
                        sb.append("=interim_payload:");
                        for (int i3 = LargeParcelableBase.FD_HEADER; i3 < iMin; i3++) {
                            sb.append((int) bArr[i3]);
                            if (i3 != iMin - 1) {
                                sb.append(',');
                            }
                        }
                        Logger logger = Logger.INSTANCE;
                        String tag = logger.getTag();
                        if (logger.getDEBUG()) {
                            logger.d(tag, sb.toString());
                        }
                        parcelObtain.setDataPosition(iDataPosition);
                    }
                    SharedMemory.unmap(byteBufferMapReadOnly);
                    return parcelObtain;
                } catch (ErrnoException e) {
                    throw new IllegalArgumentException("cannot create Parcelable from SharedMemory", e);
                } catch (Exception e2) {
                    throw new IllegalArgumentException("failed to deserialize", e2);
                }
            } catch (Throwable th) {
                if (byteBufferMapReadOnly != null) {
                    SharedMemory.unmap(byteBufferMapReadOnly);
                }
                throw th;
            }
        }

        public static SharedMemory serializeParcelToSharedMemory(Parcel parcel) {
            parcel.getClass();
            int iDataSize = parcel.dataSize();
            ByteBuffer byteBufferMapReadWrite = null;
            try {
                try {
                    try {
                        SharedMemory sharedMemoryCreate = SharedMemory.create("LargeParcelableBase", iDataSize);
                        byteBufferMapReadWrite = sharedMemoryCreate.mapReadWrite();
                        byte[] bArrMarshall = parcel.marshall();
                        byteBufferMapReadWrite.put(bArrMarshall, LargeParcelableBase.FD_HEADER, iDataSize);
                        if (LargeParcelableBase.DBG_PAYLOAD) {
                            int iMin = Math.min(16, bArrMarshall.length);
                            StringBuilder sb = new StringBuilder();
                            sb.append("marshalled:");
                            for (int i = LargeParcelableBase.FD_HEADER; i < iMin; i++) {
                                sb.append((int) bArrMarshall[i]);
                                if (i != iMin - 1) {
                                    sb.append(',');
                                }
                            }
                            sb.append("=memory:");
                            for (int i2 = LargeParcelableBase.FD_HEADER; i2 < iMin; i2++) {
                                sb.append((int) byteBufferMapReadWrite.get(i2));
                                if (i2 != iMin - 1) {
                                    sb.append(',');
                                }
                            }
                            Logger logger = Logger.INSTANCE;
                            String tag = logger.getTag();
                            if (logger.getDEBUG()) {
                                logger.d(tag, sb.toString());
                            }
                        }
                        if (sharedMemoryCreate.setProtect(OsConstants.PROT_READ)) {
                            SharedMemory.unmap(byteBufferMapReadWrite);
                            return sharedMemoryCreate;
                        }
                        sharedMemoryCreate.close();
                        throw new SecurityException("Failed to set read-only protection on shared memory");
                    } catch (ErrnoException e) {
                        throw new IllegalArgumentException("Failed to use shared memory", e);
                    }
                } catch (Exception e2) {
                    throw new IllegalArgumentException("failed to serialize", e2);
                }
            } catch (Throwable th) {
                if (byteBufferMapReadWrite != null) {
                    SharedMemory.unmap(byteBufferMapReadWrite);
                }
                throw th;
            }
        }
    }

    public LargeParcelableBase(@Nullable Parcel parcel) {
        if (parcel != null) {
            int iDataPosition = parcel.dataPosition();
            int i = parcel.readInt();
            deserialize(parcel);
            int iDataPosition2 = parcel.dataPosition();
            boolean z = parcel.readInt() != 0;
            if (z) {
                int i2 = parcel.readInt();
                if (i2 != 0) {
                    j.v(wa.e(i2, "Invalid data, wrong fdHeader, expected 0 while got "));
                    throw null;
                }
                SharedMemory sharedMemory = (SharedMemory) SharedMemory.CREATOR.createFromParcel(parcel);
                sharedMemory.getClass();
                deserializeSharedMemoryAndClose(sharedMemory);
            }
            parcel.setDataPosition(iDataPosition + i);
            if (DBG_PAYLOAD) {
                Logger logger = Logger.INSTANCE;
                String tag = logger.getTag();
                if (logger.getDEBUG()) {
                    int iDataAvail = parcel.dataAvail();
                    StringBuilder sbH = wa.h(iDataPosition, i, "Read, start:", " totalPayloadSize:", "  sharedMemoryPosition:");
                    sbH.append(iDataPosition2);
                    sbH.append("  hasSharedMemory:");
                    sbH.append(z);
                    sbH.append("  dataAvail: ");
                    sbH.append(iDataAvail);
                    logger.d(tag, sbH.toString());
                }
            }
        }
    }

    private final void deserializeSharedMemoryAndClose(SharedMemory memory) {
        Parcel parcelCopyFromSharedMemory = null;
        try {
            INSTANCE.getClass();
            parcelCopyFromSharedMemory = Companion.copyFromSharedMemory(memory);
            int i = parcelCopyFromSharedMemory.readInt();
            if (DBG_PAYLOAD) {
                Logger logger = Logger.INSTANCE;
                String tag = logger.getTag();
                if (logger.getDEBUG()) {
                    logger.d(tag, "file size in shared memory file: " + i);
                }
            }
            deserialize(parcelCopyFromSharedMemory);
            memory.close();
            parcelCopyFromSharedMemory.recycle();
        } catch (Throwable th) {
            memory.close();
            if (parcelCopyFromSharedMemory != null) {
                parcelCopyFromSharedMemory.recycle();
            }
            throw th;
        }
    }

    private final int serializeMemoryFdOrPayloadToParcel(Parcel dest, int flags, SharedMemory sharedMemory) {
        int iDataPosition = dest.dataPosition();
        dest.writeInt(FD_HEADER);
        if (sharedMemory != null) {
            serializeNullPayload(dest);
            writeSharedMemoryCompatibleToParcel(dest, sharedMemory, flags);
        } else {
            serialize(dest, flags);
            writeSharedMemoryCompatibleToParcel(dest, null, flags);
        }
        return updatePayloadSize(dest, iDataPosition);
    }

    private final int updatePayloadSize(Parcel dest, int startPosition) {
        int iDataPosition = dest.dataPosition();
        int i = iDataPosition - startPosition;
        dest.setDataPosition(startPosition);
        dest.writeInt(i);
        dest.setDataPosition(iDataPosition);
        dest.setDataSize(iDataPosition);
        return i;
    }

    private final void writeSharedMemoryCompatibleToParcel(Parcel dest, SharedMemory memory, int flags) {
        if (memory == null) {
            dest.writeInt(FD_HEADER);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(FD_HEADER);
        memory.writeToParcel(dest, flags);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        SharedMemory sharedMemory;
        synchronized (this.mLock) {
            sharedMemory = this.mSharedMemory;
            this.mSharedMemory = null;
        }
        if (sharedMemory != null) {
            sharedMemory.close();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return FD_HEADER;
    }

    public abstract void deserialize(@NotNull Parcel src);

    public abstract void serialize(@NotNull Parcel dest, int flags);

    public abstract void serializeNullPayload(@NotNull Parcel dest);

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        SharedMemory sharedMemory;
        dest.getClass();
        int iDataPosition = dest.dataPosition();
        synchronized (this.mLock) {
            sharedMemory = this.mSharedMemory;
        }
        if (sharedMemory != null) {
            int iSerializeMemoryFdOrPayloadToParcel = serializeMemoryFdOrPayloadToParcel(dest, flags, sharedMemory);
            if (DBG_PAYLOAD) {
                Logger logger = Logger.INSTANCE;
                String tag = logger.getTag();
                if (logger.getDEBUG()) {
                    logger.d(tag, e3.e(iDataPosition, iSerializeMemoryFdOrPayloadToParcel, "Write, reusing shared memory, start:", " totalPayloadSize:"));
                    return;
                }
                return;
            }
            return;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.getClass();
        int iSerializeMemoryFdOrPayloadToParcel2 = serializeMemoryFdOrPayloadToParcel(parcelObtain, flags, null);
        boolean z = iSerializeMemoryFdOrPayloadToParcel2 <= 32768 ? true : FD_HEADER;
        if (z) {
            dest.appendFrom(parcelObtain, FD_HEADER, iSerializeMemoryFdOrPayloadToParcel2);
            parcelObtain.recycle();
        } else {
            INSTANCE.getClass();
            SharedMemory sharedMemorySerializeParcelToSharedMemory = Companion.serializeParcelToSharedMemory(parcelObtain);
            parcelObtain.recycle();
            synchronized (this.mLock) {
                if (this.mSharedMemory != null) {
                    this.mSharedMemory = sharedMemorySerializeParcelToSharedMemory;
                }
            }
            iSerializeMemoryFdOrPayloadToParcel2 = serializeMemoryFdOrPayloadToParcel(dest, flags, sharedMemorySerializeParcelToSharedMemory);
        }
        if (DBG_PAYLOAD) {
            Logger logger2 = Logger.INSTANCE;
            String tag2 = logger2.getTag();
            if (logger2.getDEBUG()) {
                int iDataSize = dest.dataSize();
                StringBuilder sbH = wa.h(iDataPosition, iSerializeMemoryFdOrPayloadToParcel2, "Write, start:", " totalPayloadSize:", " hasNonNullPayload:true hasSharedMemory:");
                sbH.append(!z);
                sbH.append("  dataSize: ");
                sbH.append(iDataSize);
                logger2.d(tag2, sbH.toString());
            }
        }
    }
}
