package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class JsonObject extends JsonElement {
    public final LinkedTreeMap f;

    public JsonObject() {
        Comparator comparator = LinkedTreeMap.n;
        this.f = new LinkedTreeMap(false);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof JsonObject) && ((JsonObject) obj).f.equals(this.f);
        }
        return true;
    }

    public final int hashCode() {
        return this.f.hashCode();
    }
}
