package com.airbnb.lottie;

import androidx.annotation.RestrictTo;
import com.airbnb.lottie.network.NetworkCache;
import com.airbnb.lottie.network.NetworkFetcher;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class L {
    public static int a;
    public static volatile NetworkFetcher b;
    public static volatile NetworkCache c;

    public static void a() {
        int i = a;
        if (i > 0) {
            a = i - 1;
        }
    }
}
