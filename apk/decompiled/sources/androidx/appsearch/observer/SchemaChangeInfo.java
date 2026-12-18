package androidx.appsearch.observer;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class SchemaChangeInfo {
    public final String a;
    public final String b;
    public final Set c;

    public SchemaChangeInfo(String str, String str2, Set set) {
        str.getClass();
        this.a = str;
        str2.getClass();
        this.b = str2;
        set.getClass();
        this.c = Collections.unmodifiableSet(set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SchemaChangeInfo)) {
            return false;
        }
        SchemaChangeInfo schemaChangeInfo = (SchemaChangeInfo) obj;
        return this.a.equals(schemaChangeInfo.a) && this.b.equals(schemaChangeInfo.b) && this.c.equals(schemaChangeInfo.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }

    public final String toString() {
        return "SchemaChangeInfo{packageName='" + this.a + "', databaseName='" + this.b + "', changedSchemaNames='" + this.c + "'}";
    }
}
