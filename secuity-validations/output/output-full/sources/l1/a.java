package l1;

import android.graphics.Canvas;
import android.text.TextUtils;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final s1.d f1924a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1925b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1926c;

    /* renamed from: d, reason: collision with root package name */
    public final m1.k f1927d;

    /* renamed from: e, reason: collision with root package name */
    public final CharSequence f1928e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f1929f;

    /* JADX WARN: Removed duplicated region for block: B:102:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(s1.d r21, int r22, int r23, long r24) {
        /*
            Method dump skipped, instructions count: 839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.a.<init>(s1.d, int, int, long):void");
    }

    public final m1.k a(int i4, int i5, TextUtils.TruncateAt truncateAt, int i6, int i7, int i8, int i9, int i10, CharSequence charSequence) {
        s sVar;
        float fC = c();
        s1.d dVar = this.f1924a;
        s1.e eVar = dVar.f2846g;
        int i11 = dVar.f2851l;
        m1.e eVar2 = dVar.f2848i;
        g0 g0Var = dVar.f2841b;
        s1.a aVar = s1.b.f2838a;
        t tVar = g0Var.f1979c;
        return new m1.k(charSequence, fC, eVar, i4, truncateAt, i11, (tVar == null || (sVar = tVar.f2015a) == null) ? false : sVar.f2014a, i6, i8, i9, i10, i7, i5, eVar2);
    }

    public final float b() {
        return this.f1927d.a();
    }

    public final float c() {
        return w1.a.f(this.f1926c);
    }

    public final void d(n0.j jVar) {
        Canvas canvasA = n0.b.a(jVar);
        m1.k kVar = this.f1927d;
        if (kVar.f2171d) {
            canvasA.save();
            canvasA.clipRect(0.0f, 0.0f, c(), b());
        }
        int i4 = kVar.f2174g;
        if (canvasA.getClipBounds(kVar.f2182o)) {
            if (i4 != 0) {
                canvasA.translate(0.0f, i4);
            }
            m1.j jVar2 = m1.l.f2184a;
            jVar2.f2167a = canvasA;
            kVar.f2172e.draw(jVar2);
            if (i4 != 0) {
                canvasA.translate(0.0f, (-1) * i4);
            }
        }
        if (kVar.f2171d) {
            canvasA.restore();
        }
    }
}
