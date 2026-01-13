package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class j extends ReplacementSpan {

    /* renamed from: n, reason: collision with root package name */
    private final o f1046n;

    /* renamed from: m, reason: collision with root package name */
    private final Paint.FontMetricsInt f1045m = new Paint.FontMetricsInt();

    /* renamed from: o, reason: collision with root package name */
    private short f1047o = -1;

    /* renamed from: p, reason: collision with root package name */
    private short f1048p = -1;

    /* renamed from: q, reason: collision with root package name */
    private float f1049q = 1.0f;

    j(o oVar) {
        j2.c.d(oVar, "rasterizer cannot be null");
        this.f1046n = oVar;
    }

    public final o a() {
        return this.f1046n;
    }

    final int b() {
        return this.f1047o;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i5, int i6, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f1045m);
        Paint.FontMetricsInt fontMetricsInt2 = this.f1045m;
        this.f1049q = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f1046n.e();
        this.f1048p = (short) (this.f1046n.e() * this.f1049q);
        short sI = (short) (this.f1046n.i() * this.f1049q);
        this.f1047o = sI;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f1045m;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sI;
    }
}
