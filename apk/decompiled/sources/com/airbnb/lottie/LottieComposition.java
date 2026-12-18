package com.airbnb.lottie;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class LottieComposition {
    public HashMap c;
    public HashMap d;
    public HashMap e;
    public ArrayList f;
    public SparseArrayCompat g;
    public LongSparseArray h;
    public ArrayList i;
    public Rect j;
    public float k;
    public float l;
    public float m;
    public final PerformanceTracker a = new PerformanceTracker();
    public final HashSet b = new HashSet();
    public int n = 0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Deprecated
    public static class Factory {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static final class ListenerAdapter implements LottieListener<LottieComposition>, Cancellable {
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                throw null;
            }
        }
    }

    public final void a(String str) {
        Logger.b(str);
        this.b.add(str);
    }

    public final float b() {
        return (long) (((this.l - this.k) / this.m) * 1000.0f);
    }

    public final Marker c(String str) {
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            Marker marker = (Marker) this.f.get(i);
            String str2 = marker.a;
            if (str2.equalsIgnoreCase(str) || (str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return marker;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append(((Layer) obj).a("\t"));
        }
        return sb.toString();
    }
}
