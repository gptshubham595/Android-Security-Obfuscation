package o1;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c1 {

    /* renamed from: a, reason: collision with root package name */
    public static final c1 f3847a = new c1();

    /* renamed from: b, reason: collision with root package name */
    private static final d1 f3848b = new o0();

    /* renamed from: c, reason: collision with root package name */
    public static final int f3849c = 8;

    private c1() {
    }

    public static /* synthetic */ StaticLayout b(c1 c1Var, CharSequence charSequence, TextPaint textPaint, int i5, int i6, int i7, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i8, TextUtils.TruncateAt truncateAt, int i9, float f5, float f6, int i10, boolean z4, boolean z5, int i11, int i12, int i13, int i14, int[] iArr, int[] iArr2, int i15, Object obj) {
        int[] iArr3;
        c1 c1Var2;
        CharSequence charSequence2;
        TextPaint textPaint2;
        int i16;
        int i17 = (i15 & 8) != 0 ? 0 : i6;
        int length = (i15 & 16) != 0 ? charSequence.length() : i7;
        TextDirectionHeuristic textDirectionHeuristicB = (i15 & 32) != 0 ? e0.f3855a.b() : textDirectionHeuristic;
        Layout.Alignment alignmentA = (i15 & 64) != 0 ? e0.f3855a.a() : alignment;
        int i18 = (i15 & 128) != 0 ? Integer.MAX_VALUE : i8;
        TextUtils.TruncateAt truncateAt2 = (i15 & 256) != 0 ? null : truncateAt;
        int i19 = (i15 & 512) != 0 ? i5 : i9;
        float f7 = (i15 & 1024) != 0 ? 1.0f : f5;
        float f8 = (i15 & 2048) != 0 ? 0.0f : f6;
        int i20 = (i15 & 4096) != 0 ? 0 : i10;
        boolean z6 = (i15 & 8192) != 0 ? false : z4;
        boolean z7 = (i15 & 16384) != 0 ? true : z5;
        int i21 = (32768 & i15) != 0 ? 0 : i11;
        int i22 = (65536 & i15) != 0 ? 0 : i12;
        int i23 = (131072 & i15) != 0 ? 0 : i13;
        int i24 = (262144 & i15) != 0 ? 0 : i14;
        int[] iArr4 = (524288 & i15) != 0 ? null : iArr;
        if ((i15 & 1048576) != 0) {
            iArr3 = null;
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            i16 = i5;
            c1Var2 = c1Var;
        } else {
            iArr3 = iArr2;
            c1Var2 = c1Var;
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            i16 = i5;
        }
        return c1Var2.a(charSequence2, textPaint2, i16, i17, length, textDirectionHeuristicB, alignmentA, i18, truncateAt2, i19, f7, f8, i20, z6, z7, i21, i22, i23, i24, iArr4, iArr3);
    }

    public final StaticLayout a(CharSequence charSequence, TextPaint textPaint, int i5, int i6, int i7, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i8, TextUtils.TruncateAt truncateAt, int i9, float f5, float f6, int i10, boolean z4, boolean z5, int i11, int i12, int i13, int i14, int[] iArr, int[] iArr2) {
        return f3848b.a(new e1(charSequence, i6, i7, textPaint, i5, textDirectionHeuristic, alignment, i8, truncateAt, i9, f5, f6, i10, z4, z5, i11, i12, i13, i14, iArr, iArr2));
    }

    public final boolean c(StaticLayout staticLayout, boolean z4) {
        return f3848b.b(staticLayout, z4);
    }
}
