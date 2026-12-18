package com.motorola.otalib.cdsservice.webdataobjects;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.td;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.motorola.otalib.cdsservice.webdataobjects.WebRequestPayloadType[], still in use, count: 1, list:
  (r0v1 com.motorola.otalib.cdsservice.webdataobjects.WebRequestPayloadType[]) from 0x0024: INVOKE (r0v1 com.motorola.otalib.cdsservice.webdataobjects.WebRequestPayloadType[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:37)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/motorola/otalib/cdsservice/webdataobjects/WebRequestPayloadType;", "", "<init>", "(Ljava/lang/String;I)V", "file", "pb", "string", "Companion", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
public final class WebRequestPayloadType {
    file,
    pb,
    string;

    private static final /* synthetic */ EnumEntries $ENTRIES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.a(LazyThreadSafetyMode.f, new td(2));

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/cdsservice/webdataobjects/WebRequestPayloadType$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/cdsservice/webdataobjects/WebRequestPayloadType;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<WebRequestPayloadType> serializer() {
            return (KSerializer) WebRequestPayloadType.$cachedSerializer$delegate.getValue();
        }
    }

    static {
        $ENTRIES = EnumEntriesKt.a(new WebRequestPayloadType[]{r0, r1, r2});
    }

    private WebRequestPayloadType() {
        super(str, i);
    }

    public static WebRequestPayloadType valueOf(String str) {
        return (WebRequestPayloadType) Enum.valueOf(WebRequestPayloadType.class, str);
    }

    public static WebRequestPayloadType[] values() {
        return (WebRequestPayloadType[]) $VALUES.clone();
    }
}
