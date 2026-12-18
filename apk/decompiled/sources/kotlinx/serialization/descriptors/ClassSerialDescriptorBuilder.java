package kotlinx.serialization.descriptors;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;", "", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ClassSerialDescriptorBuilder {
    public final String a;
    public final ArrayList b = new ArrayList();
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();

    public ClassSerialDescriptorBuilder(String str) {
        this.a = str;
    }

    public final void a(String str, SerialDescriptor serialDescriptor, boolean z) {
        str.getClass();
        serialDescriptor.getClass();
        if (!this.c.add(str)) {
            StringBuilder sbS = l.s("Element with name '", str, "' is already registered in ");
            sbS.append(this.a);
            throw new IllegalArgumentException(sbS.toString().toString());
        }
        this.b.add(str);
        this.d.add(serialDescriptor);
        this.e.add(EmptyList.f);
        this.f.add(Boolean.valueOf(z));
    }
}
