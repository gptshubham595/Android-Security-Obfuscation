package androidx.compose.ui.unit;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: TextUnit.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087@\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b\u0007\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0086\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\rH\u0086\n¢\u0006\u0004\b\u000b\u0010\u000eJ\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b\u000b\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0086\n¢\u0006\u0004\b\u0012\u0010\fJ\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\rH\u0086\n¢\u0006\u0004\b\u0012\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u000fH\u0086\n¢\u0006\u0004\b\u0012\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010*\u001a\u00020\"2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u000fHÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u00020\u00038@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0005R\u0011\u0010\u001e\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010\u0005R\u0011\u0010!\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b&\u0010$R\u0011\u0010'\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b(\u0010)\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006-"}, d2 = {"Landroidx/compose/ui/unit/TextUnit;", "", "packedValue", "", "constructor-impl", "(J)J", "unaryMinus", "unaryMinus-XSAIIZE", "div", "other", "", "div-kPz2Gy4", "(JF)J", "", "(JD)J", "", "(JI)J", "times", "times-kPz2Gy4", "compareTo", "compareTo--R2X_6o", "(JJ)I", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "rawType", "getRawType$annotations", "()V", "getRawType-impl", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "Landroidx/compose/ui/unit/TextUnitType;", "getType-UIouoOA", "isSp", "", "isSp-impl", "(J)Z", "isEm", "isEm-impl", "value", "getValue-impl", "(J)F", "equals", "hashCode", "Companion", "ui-unit"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
/* loaded from: classes.dex */
public final class TextUnit {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final TextUnitType[] TextUnitTypes = {TextUnitType.m7020boximpl(TextUnitType.INSTANCE.m7029getUnspecifiedUIouoOA()), TextUnitType.m7020boximpl(TextUnitType.INSTANCE.m7028getSpUIouoOA()), TextUnitType.m7020boximpl(TextUnitType.INSTANCE.m7027getEmUIouoOA())};
    private static final long Unspecified = TextUnitKt.pack(0, Float.NaN);
    private final long packedValue;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TextUnit m6985boximpl(long j) {
        return new TextUnit(j);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6987constructorimpl(long j) {
        return j;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m6991equalsimpl(long j, Object obj) {
        return (obj instanceof TextUnit) && j == ((TextUnit) obj).getPackedValue();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6992equalsimpl0(long j, long j2) {
        return j == j2;
    }

    public static /* synthetic */ void getRawType$annotations() {
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m6996hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    public boolean equals(Object other) {
        return m6991equalsimpl(this.packedValue, other);
    }

    public int hashCode() {
        return m6996hashCodeimpl(this.packedValue);
    }

    /* renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    private /* synthetic */ TextUnit(long packedValue) {
        this.packedValue = packedValue;
    }

    /* renamed from: unaryMinus-XSAIIZE, reason: not valid java name */
    public static final long m7003unaryMinusXSAIIZE(long arg0) {
        TextUnitKt.m7008checkArithmeticR2X_6o(arg0);
        return TextUnitKt.pack(m6993getRawTypeimpl(arg0), -m6995getValueimpl(arg0));
    }

    /* renamed from: div-kPz2Gy4, reason: not valid java name */
    public static final long m6989divkPz2Gy4(long arg0, float other) {
        TextUnitKt.m7008checkArithmeticR2X_6o(arg0);
        return TextUnitKt.pack(m6993getRawTypeimpl(arg0), m6995getValueimpl(arg0) / other);
    }

    /* renamed from: div-kPz2Gy4, reason: not valid java name */
    public static final long m6988divkPz2Gy4(long arg0, double other) {
        TextUnitKt.m7008checkArithmeticR2X_6o(arg0);
        return TextUnitKt.pack(m6993getRawTypeimpl(arg0), (float) (m6995getValueimpl(arg0) / other));
    }

    /* renamed from: div-kPz2Gy4, reason: not valid java name */
    public static final long m6990divkPz2Gy4(long arg0, int other) {
        TextUnitKt.m7008checkArithmeticR2X_6o(arg0);
        return TextUnitKt.pack(m6993getRawTypeimpl(arg0), m6995getValueimpl(arg0) / other);
    }

    /* renamed from: times-kPz2Gy4, reason: not valid java name */
    public static final long m7000timeskPz2Gy4(long arg0, float other) {
        TextUnitKt.m7008checkArithmeticR2X_6o(arg0);
        return TextUnitKt.pack(m6993getRawTypeimpl(arg0), m6995getValueimpl(arg0) * other);
    }

    /* renamed from: times-kPz2Gy4, reason: not valid java name */
    public static final long m6999timeskPz2Gy4(long arg0, double other) {
        TextUnitKt.m7008checkArithmeticR2X_6o(arg0);
        return TextUnitKt.pack(m6993getRawTypeimpl(arg0), (float) (m6995getValueimpl(arg0) * other));
    }

    /* renamed from: times-kPz2Gy4, reason: not valid java name */
    public static final long m7001timeskPz2Gy4(long arg0, int other) {
        TextUnitKt.m7008checkArithmeticR2X_6o(arg0);
        return TextUnitKt.pack(m6993getRawTypeimpl(arg0), m6995getValueimpl(arg0) * other);
    }

    /* renamed from: compareTo--R2X_6o, reason: not valid java name */
    public static final int m6986compareToR2X_6o(long arg0, long other) {
        TextUnitKt.m7009checkArithmeticNB67dxo(arg0, other);
        return Float.compare(m6995getValueimpl(arg0), m6995getValueimpl(other));
    }

    public String toString() {
        return m7002toStringimpl(this.packedValue);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m7002toStringimpl(long arg0) {
        long jM6994getTypeUIouoOA = m6994getTypeUIouoOA(arg0);
        return TextUnitType.m7023equalsimpl0(jM6994getTypeUIouoOA, TextUnitType.INSTANCE.m7029getUnspecifiedUIouoOA()) ? "Unspecified" : TextUnitType.m7023equalsimpl0(jM6994getTypeUIouoOA, TextUnitType.INSTANCE.m7028getSpUIouoOA()) ? m6995getValueimpl(arg0) + ".sp" : TextUnitType.m7023equalsimpl0(jM6994getTypeUIouoOA, TextUnitType.INSTANCE.m7027getEmUIouoOA()) ? m6995getValueimpl(arg0) + ".em" : "Invalid";
    }

    /* compiled from: TextUnit.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u000f\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/unit/TextUnit$Companion;", "", "<init>", "()V", "TextUnitTypes", "", "Landroidx/compose/ui/unit/TextUnitType;", "getTextUnitTypes$ui_unit", "()[Landroidx/compose/ui/unit/TextUnitType;", "[Landroidx/compose/ui/unit/TextUnitType;", "Unspecified", "Landroidx/compose/ui/unit/TextUnit;", "getUnspecified-XSAIIZE$annotations", "getUnspecified-XSAIIZE", "()J", "J", "ui-unit"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: getUnspecified-XSAIIZE$annotations, reason: not valid java name */
        public static /* synthetic */ void m7005getUnspecifiedXSAIIZE$annotations() {
        }

        private Companion() {
        }

        public final TextUnitType[] getTextUnitTypes$ui_unit() {
            return TextUnit.TextUnitTypes;
        }

        /* renamed from: getUnspecified-XSAIIZE, reason: not valid java name */
        public final long m7006getUnspecifiedXSAIIZE() {
            return TextUnit.Unspecified;
        }
    }

    /* renamed from: getRawType-impl, reason: not valid java name */
    public static final long m6993getRawTypeimpl(long arg0) {
        return 1095216660480L & arg0;
    }

    /* renamed from: getType-UIouoOA, reason: not valid java name */
    public static final long m6994getTypeUIouoOA(long arg0) {
        return TextUnitTypes[(int) (m6993getRawTypeimpl(arg0) >>> 32)].getType();
    }

    /* renamed from: isSp-impl, reason: not valid java name */
    public static final boolean m6998isSpimpl(long arg0) {
        return m6993getRawTypeimpl(arg0) == 4294967296L;
    }

    /* renamed from: isEm-impl, reason: not valid java name */
    public static final boolean m6997isEmimpl(long arg0) {
        return m6993getRawTypeimpl(arg0) == 8589934592L;
    }

    /* renamed from: getValue-impl, reason: not valid java name */
    public static final float m6995getValueimpl(long arg0) {
        int bits$iv = (int) (4294967295L & arg0);
        return Float.intBitsToFloat(bits$iv);
    }
}
