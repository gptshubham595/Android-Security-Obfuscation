package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class o {

    /* renamed from: d, reason: collision with root package name */
    private static final ThreadLocal f1071d = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    private final int f1072a;

    /* renamed from: b, reason: collision with root package name */
    private final n f1073b;

    /* renamed from: c, reason: collision with root package name */
    private volatile int f1074c = 0;

    o(n nVar, int i5) {
        this.f1073b = nVar;
        this.f1072a = i5;
    }

    private q2.a g() {
        ThreadLocal threadLocal = f1071d;
        q2.a aVar = (q2.a) threadLocal.get();
        if (aVar == null) {
            aVar = new q2.a();
            threadLocal.set(aVar);
        }
        this.f1073b.d().j(aVar, this.f1072a);
        return aVar;
    }

    public void a(Canvas canvas, float f5, float f6, Paint paint) {
        Typeface typefaceG = this.f1073b.g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(typefaceG);
        canvas.drawText(this.f1073b.c(), this.f1072a * 2, 2, f5, f6, paint);
        paint.setTypeface(typeface);
    }

    public int b(int i5) {
        return g().h(i5);
    }

    public int c() {
        return g().i();
    }

    public int d() {
        return this.f1074c & 3;
    }

    public int e() {
        return g().k();
    }

    public int f() {
        return g().l();
    }

    public short h() {
        return g().m();
    }

    public int i() {
        return g().n();
    }

    public boolean j() {
        return g().j();
    }

    public boolean k() {
        return (this.f1074c & 4) > 0;
    }

    public void l(boolean z4) {
        int iD = d();
        if (z4) {
            this.f1074c = iD | 4;
        } else {
            this.f1074c = iD;
        }
    }

    public void m(boolean z4) {
        int i5 = this.f1074c & 4;
        this.f1074c = z4 ? i5 | 2 : i5 | 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sb.append(Integer.toHexString(f()));
        sb.append(", codepoints:");
        int iC = c();
        for (int i5 = 0; i5 < iC; i5++) {
            sb.append(Integer.toHexString(b(i5)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
