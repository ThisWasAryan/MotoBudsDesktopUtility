package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import kotlin.Metadata;
import kotlin.PublishedApi;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0006B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lio/ktor/utils/io/DefaultJvmSerializerReplacement;", "", "T", "Ljava/io/Externalizable;", "<init>", "()V", "Companion", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@PublishedApi
public final class DefaultJvmSerializerReplacement<T> implements Externalizable {
    public JvmSerializer f = null;
    public Object g = null;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/utils/io/DefaultJvmSerializerReplacement$Companion;", "", "", "serialVersionUID", "J", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws ClassNotFoundException, IOException {
        objectInput.getClass();
        Object object = objectInput.readObject();
        object.getClass();
        JvmSerializer jvmSerializer = (JvmSerializer) object;
        this.f = jvmSerializer;
        Object object2 = objectInput.readObject();
        object2.getClass();
        this.g = jvmSerializer.f1((byte[]) object2);
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.getClass();
        objectOutput.writeObject(this.f);
        JvmSerializer jvmSerializer = this.f;
        jvmSerializer.getClass();
        Object obj = this.g;
        obj.getClass();
        objectOutput.writeObject(jvmSerializer.E0(obj));
    }
}
