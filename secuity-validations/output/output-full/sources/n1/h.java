package n1;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h implements LineHeightSpan {

    /* renamed from: d, reason: collision with root package name */
    public final float f2320d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2321e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f2322f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f2323g;

    /* renamed from: h, reason: collision with root package name */
    public final float f2324h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f2325i;

    /* renamed from: j, reason: collision with root package name */
    public int f2326j = Integer.MIN_VALUE;

    /* renamed from: k, reason: collision with root package name */
    public int f2327k = Integer.MIN_VALUE;

    /* renamed from: l, reason: collision with root package name */
    public int f2328l = Integer.MIN_VALUE;

    /* renamed from: m, reason: collision with root package name */
    public int f2329m = Integer.MIN_VALUE;

    /* renamed from: n, reason: collision with root package name */
    public int f2330n;

    /* renamed from: o, reason: collision with root package name */
    public int f2331o;

    public h(float f4, int i4, boolean z4, boolean z5, float f5, boolean z6) {
        this.f2320d = f4;
        this.f2321e = i4;
        this.f2322f = z4;
        this.f2323g = z5;
        this.f2324h = f5;
        this.f2325i = z6;
        if ((0.0f > f5 || f5 > 1.0f) && f5 != -1.0f) {
            q1.a.b("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i4, int i5, int i6, int i7, Paint.FontMetricsInt fontMetricsInt) {
        int i8 = fontMetricsInt.descent;
        int i9 = fontMetricsInt.ascent;
        if (i8 - i9 <= 0) {
            return;
        }
        boolean z4 = i4 == 0;
        boolean z5 = i5 == this.f2321e;
        boolean z6 = this.f2323g;
        boolean z7 = this.f2322f;
        if (z4 && z5 && z7 && z6) {
            return;
        }
        if (this.f2326j == Integer.MIN_VALUE) {
            int i10 = i8 - i9;
            int iCeil = (int) Math.ceil(this.f2320d);
            int i11 = iCeil - i10;
            if (!this.f2325i || i11 > 0) {
                float fAbs = this.f2324h;
                if (fAbs == -1.0f) {
                    fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
                }
                int iCeil2 = (int) (i11 <= 0 ? Math.ceil(i11 * fAbs) : Math.ceil((1.0f - fAbs) * i11));
                int i12 = fontMetricsInt.descent;
                int i13 = iCeil2 + i12;
                this.f2328l = i13;
                int i14 = i13 - iCeil;
                this.f2327k = i14;
                if (z7) {
                    i14 = fontMetricsInt.ascent;
                }
                this.f2326j = i14;
                if (z6) {
                    i13 = i12;
                }
                this.f2329m = i13;
                this.f2330n = fontMetricsInt.ascent - i14;
                this.f2331o = i13 - i12;
            } else {
                int i15 = fontMetricsInt.ascent;
                this.f2327k = i15;
                int i16 = fontMetricsInt.descent;
                this.f2328l = i16;
                this.f2326j = i15;
                this.f2329m = i16;
                this.f2330n = 0;
                this.f2331o = 0;
            }
        }
        fontMetricsInt.ascent = z4 ? this.f2326j : this.f2327k;
        fontMetricsInt.descent = z5 ? this.f2329m : this.f2328l;
    }
}
