package m1;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import l1.m;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f2168a;

    /* renamed from: b, reason: collision with root package name */
    public final TextUtils.TruncateAt f2169b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f2170c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f2171d;

    /* renamed from: e, reason: collision with root package name */
    public final Layout f2172e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2173f;

    /* renamed from: g, reason: collision with root package name */
    public final int f2174g;

    /* renamed from: h, reason: collision with root package name */
    public final int f2175h;

    /* renamed from: i, reason: collision with root package name */
    public final float f2176i;

    /* renamed from: j, reason: collision with root package name */
    public final float f2177j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f2178k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint.FontMetricsInt f2179l;

    /* renamed from: m, reason: collision with root package name */
    public final int f2180m;

    /* renamed from: n, reason: collision with root package name */
    public final n1.h[] f2181n;

    /* renamed from: o, reason: collision with root package name */
    public final Rect f2182o = new Rect();

    /* renamed from: p, reason: collision with root package name */
    public m f2183p;

    /* JADX WARN: Removed duplicated region for block: B:61:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public k(java.lang.CharSequence r22, float r23, android.text.TextPaint r24, int r25, android.text.TextUtils.TruncateAt r26, int r27, boolean r28, int r29, int r30, int r31, int r32, int r33, int r34, m1.e r35) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.k.<init>(java.lang.CharSequence, float, android.text.TextPaint, int, android.text.TextUtils$TruncateAt, int, boolean, int, int, int, int, int, int, m1.e):void");
    }

    public final int a() {
        boolean z4 = this.f2171d;
        Layout layout = this.f2172e;
        return (z4 ? layout.getLineBottom(this.f2173f - 1) : layout.getHeight()) + this.f2174g + this.f2175h + this.f2180m;
    }

    public final m b() {
        m mVar = this.f2183p;
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m(this.f2172e);
        this.f2183p = mVar2;
        return mVar2;
    }

    public final float c(int i4) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f2174g + ((i4 != this.f2173f + (-1) || (fontMetricsInt = this.f2179l) == null) ? this.f2172e.getLineBaseline(i4) : f(i4) - fontMetricsInt.ascent);
    }

    public final float d(int i4) {
        Paint.FontMetricsInt fontMetricsInt;
        int i5 = this.f2173f;
        int i6 = i5 - 1;
        Layout layout = this.f2172e;
        if (i4 != i6 || (fontMetricsInt = this.f2179l) == null) {
            return this.f2174g + layout.getLineBottom(i4) + (i4 == i5 + (-1) ? this.f2175h : 0);
        }
        return layout.getLineBottom(i4 - 1) + fontMetricsInt.bottom;
    }

    public final int e(int i4) {
        j jVar = l.f2184a;
        Layout layout = this.f2172e;
        return (layout.getEllipsisCount(i4) <= 0 || this.f2169b != TextUtils.TruncateAt.END) ? layout.getLineEnd(i4) : layout.getText().length();
    }

    public final float f(int i4) {
        return this.f2172e.getLineTop(i4) + (i4 == 0 ? 0 : this.f2174g);
    }

    public final float g(int i4, boolean z4) {
        return (this.f2172e.getLineForOffset(i4) == this.f2173f - 1 ? this.f2176i + this.f2177j : 0.0f) + b().d(i4, true, z4);
    }

    public final float h(int i4, boolean z4) {
        return (this.f2172e.getLineForOffset(i4) == this.f2173f + (-1) ? this.f2176i + this.f2177j : 0.0f) + b().d(i4, false, z4);
    }
}
