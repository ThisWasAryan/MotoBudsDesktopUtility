package com.motorola.metrics.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.p9;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0002\u0016\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/motorola/metrics/models/Token;", "", "Lcom/motorola/metrics/models/TokenType;", "tokenType", "Lcom/motorola/metrics/models/TokenType;", "d", "()Lcom/motorola/metrics/models/TokenType;", "", "authToken", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)V", "", "issuedDate", "Ljava/lang/Long;", "c", "()Ljava/lang/Long;", "f", "(Ljava/lang/Long;)V", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class Token {

    @NotNull
    private String authToken;

    @Nullable
    private Long issuedDate;

    @NotNull
    private final TokenType tokenType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    @NotNull
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.a(LazyThreadSafetyMode.f, new p9(21)), null, null};

    public /* synthetic */ Token(int i, TokenType tokenType, String str, Long l) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.a(i, 3, Token$$serializer.INSTANCE.getB());
            throw null;
        }
        this.tokenType = tokenType;
        this.authToken = str;
        if ((i & 4) == 0) {
            this.issuedDate = null;
        } else {
            this.issuedDate = l;
        }
    }

    public static final /* synthetic */ void g(Token token, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.y(serialDescriptor, 0, (SerializationStrategy) $childSerializers[0].getValue(), token.tokenType);
        compositeEncoder.t(serialDescriptor, 1, token.authToken);
        if (!compositeEncoder.E(serialDescriptor) && token.issuedDate == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 2, LongSerializer.a, token.issuedDate);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAuthToken() {
        return this.authToken;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getIssuedDate() {
        return this.issuedDate;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final TokenType getTokenType() {
        return this.tokenType;
    }

    public final void e(String str) {
        str.getClass();
        this.authToken = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Token)) {
            return false;
        }
        Token token = (Token) obj;
        return this.tokenType == token.tokenType && Intrinsics.a(this.authToken, token.authToken) && Intrinsics.a(this.issuedDate, token.issuedDate);
    }

    public final void f(Long l) {
        this.issuedDate = l;
    }

    public final int hashCode() {
        int iE = l.e(this.authToken, this.tokenType.hashCode() * 31, 31);
        Long l = this.issuedDate;
        return iE + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Token(tokenType=" + this.tokenType + ", authToken=" + this.authToken + ", issuedDate=" + this.issuedDate + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/Token$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/Token;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<Token> serializer() {
            return Token$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public Token(TokenType tokenType, String str) {
        tokenType.getClass();
        str.getClass();
        this.tokenType = tokenType;
        this.authToken = str;
        this.issuedDate = null;
    }
}
