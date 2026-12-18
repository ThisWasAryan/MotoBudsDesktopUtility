package androidx.window.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.y5;
import java.util.Arrays;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/core/FailedSpecification;", "", "T", "Landroidx/window/core/SpecificationComputer;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class FailedSpecification<T> extends SpecificationComputer<T> {
    public final Object a;
    public final String b;
    public final String c;
    public final Logger d;
    public final VerificationMode e;
    public final WindowStrictModeException f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[VerificationMode.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                VerificationMode verificationMode = VerificationMode.f;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                VerificationMode verificationMode2 = VerificationMode.f;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public FailedSpecification(Object obj, String str, String str2, Logger logger, VerificationMode verificationMode) {
        Collection collectionAsList;
        obj.getClass();
        this.a = obj;
        this.b = str;
        this.c = str2;
        this.d = logger;
        this.e = verificationMode;
        WindowStrictModeException windowStrictModeException = new WindowStrictModeException(str2 + " value: " + obj);
        StackTraceElement[] stackTrace = windowStrictModeException.getStackTrace();
        stackTrace.getClass();
        int length = stackTrace.length + (-2);
        length = length < 0 ? 0 : length;
        if (length < 0) {
            j.v(e3.j("Requested element count ", length, " is less than zero."));
            throw null;
        }
        if (length == 0) {
            collectionAsList = EmptyList.f;
        } else {
            int length2 = stackTrace.length;
            if (length >= length2) {
                collectionAsList = ArraysKt.V(stackTrace);
            } else if (length == 1) {
                collectionAsList = CollectionsKt.G(stackTrace[length2 - 1]);
            } else {
                collectionAsList = Arrays.asList(ArraysKt.s(length2 - length, length2, stackTrace));
                collectionAsList.getClass();
            }
        }
        windowStrictModeException.setStackTrace((StackTraceElement[]) collectionAsList.toArray(new StackTraceElement[0]));
        this.f = windowStrictModeException;
    }

    @Override // androidx.window.core.SpecificationComputer
    /* JADX INFO: renamed from: a */
    public final Object getA() throws WindowStrictModeException {
        int iOrdinal = this.e.ordinal();
        if (iOrdinal == 0) {
            throw this.f;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return null;
            }
            y5.d();
            return null;
        }
        Object obj = this.a;
        obj.getClass();
        this.d.a(this.b, this.c + " value: " + obj);
        return null;
    }

    @Override // androidx.window.core.SpecificationComputer
    public final SpecificationComputer b(String str, Function1 function1) {
        return this;
    }
}
