package com.google.thirdparty.publicsuffix;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableMap;
import defpackage.j;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
final class TrieParser {
    public static final Joiner a = new Joiner("");

    public static int a(ArrayDeque arrayDeque, String str, int i, ImmutableMap.Builder builder) {
        PublicSuffixType publicSuffixType;
        int length = str.length();
        int i2 = 0;
        int i3 = i;
        char cCharAt = 0;
        while (i3 < length && (cCharAt = str.charAt(i3)) != '&' && cCharAt != '?' && cCharAt != '!' && cCharAt != ':' && cCharAt != ',') {
            i3++;
        }
        arrayDeque.push(new StringBuilder(str.subSequence(i, i3)).reverse());
        if (cCharAt == '!' || cCharAt == '?' || cCharAt == ':' || cCharAt == ',') {
            Joiner joiner = a;
            joiner.getClass();
            Iterator it = arrayDeque.iterator();
            StringBuilder sb = new StringBuilder();
            try {
                joiner.a(sb, it);
                String string = sb.toString();
                if (string.length() > 0) {
                    PublicSuffixType[] publicSuffixTypeArrValues = PublicSuffixType.values();
                    int length2 = publicSuffixTypeArrValues.length;
                    while (true) {
                        if (i2 >= length2) {
                            throw new IllegalArgumentException("No enum corresponding to given code: " + cCharAt);
                        }
                        publicSuffixType = publicSuffixTypeArrValues[i2];
                        if (publicSuffixType.f == cCharAt || publicSuffixType.g == cCharAt) {
                            break;
                        }
                        i2++;
                    }
                    builder.b(string, publicSuffixType);
                }
            } catch (IOException e) {
                j.i(e);
                return 0;
            }
        }
        int iA = i3 + 1;
        if (cCharAt != '?' && cCharAt != ',') {
            while (iA < length) {
                iA += a(arrayDeque, str, iA, builder);
                if (str.charAt(iA) == '?' || str.charAt(iA) == ',') {
                    iA++;
                    break;
                }
            }
        }
        arrayDeque.pop();
        return iA - i;
    }

    public static void b(CharSequence... charSequenceArr) {
        Joiner joiner = a;
        joiner.getClass();
        Iterator it = Arrays.asList(charSequenceArr).iterator();
        StringBuilder sb = new StringBuilder();
        try {
            joiner.a(sb, it);
            String string = sb.toString();
            ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
            int length = string.length();
            for (int iA = 0; iA < length; iA += a(new ArrayDeque(), string, iA, builder)) {
            }
            builder.a(true);
        } catch (IOException e) {
            j.i(e);
        }
    }
}
