package n1;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a implements t {

    /* renamed from: a, reason: collision with root package name */
    private final u1.e f3571a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3572b;

    /* renamed from: c, reason: collision with root package name */
    private final int f3573c;

    /* renamed from: d, reason: collision with root package name */
    private final long f3574d;

    /* renamed from: e, reason: collision with root package name */
    private final o1.h1 f3575e;

    /* renamed from: f, reason: collision with root package name */
    private final CharSequence f3576f;

    /* renamed from: g, reason: collision with root package name */
    private final List f3577g;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: n1.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0070a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3578a;

        static {
            int[] iArr = new int[x1.h.values().length];
            try {
                iArr[x1.h.f6044m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x1.h.f6045n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3578a = iArr;
        }
    }

    public /* synthetic */ a(u1.e eVar, int i5, int i6, long j5, v3.h hVar) {
        this(eVar, i5, i6, j5);
    }

    static /* synthetic */ o1.h1 A(a aVar, int i5, int i6, TextUtils.TruncateAt truncateAt, int i7, int i8, int i9, int i10, int i11, CharSequence charSequence, int i12, Object obj) {
        return aVar.z(i5, i6, truncateAt, i7, i8, i9, i10, i11, (i12 & 256) != 0 ? aVar.f3576f : charSequence);
    }

    private final w1.d[] D(o1.h1 h1Var) {
        if (!(h1Var.C() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceC = h1Var.C();
        v3.n.c(charSequenceC, "null cannot be cast to non-null type android.text.Spanned");
        if (!F((Spanned) charSequenceC, w1.d.class)) {
            return null;
        }
        CharSequence charSequenceC2 = h1Var.C();
        v3.n.c(charSequenceC2, "null cannot be cast to non-null type android.text.Spanned");
        return (w1.d[]) ((Spanned) charSequenceC2).getSpans(0, h1Var.C().length(), w1.d.class);
    }

    private final boolean F(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    private final void G(p0.q0 q0Var) {
        Canvas canvasC = p0.e0.c(q0Var);
        if (o()) {
            canvasC.save();
            canvasC.clipRect(0.0f, 0.0f, b(), a());
        }
        this.f3575e.F(canvasC);
        if (o()) {
            canvasC.restore();
        }
    }

    private final o1.h1 z(int i5, int i6, TextUtils.TruncateAt truncateAt, int i7, int i8, int i9, int i10, int i11, CharSequence charSequence) {
        return new o1.h1(charSequence, b(), E(), i5, truncateAt, this.f3571a.i(), 1.0f, 0.0f, u1.c.b(this.f3571a.h()), true, i7, i9, i10, i11, i8, i6, null, null, this.f3571a.g(), 196736, null);
    }

    public float B(int i5, boolean z4) {
        return z4 ? o1.h1.z(this.f3575e, i5, false, 2, null) : o1.h1.B(this.f3575e, i5, false, 2, null);
    }

    public float C(int i5) {
        return this.f3575e.j(i5);
    }

    public final u1.i E() {
        return this.f3571a.j();
    }

    @Override // n1.t
    public float a() {
        return this.f3575e.e();
    }

    @Override // n1.t
    public float b() {
        return y1.b.l(this.f3574d);
    }

    @Override // n1.t
    public float c() {
        return this.f3571a.c();
    }

    @Override // n1.t
    public o0.g d(int i5) {
        boolean z4 = false;
        if (i5 >= 0 && i5 < this.f3576f.length()) {
            z4 = true;
        }
        if (!z4) {
            s1.a.a("offset(" + i5 + ") is out of bounds [0," + this.f3576f.length() + ')');
        }
        RectF rectFB = this.f3575e.b(i5);
        return new o0.g(rectFB.left, rectFB.top, rectFB.right, rectFB.bottom);
    }

    @Override // n1.t
    public List f() {
        return this.f3577g;
    }

    @Override // n1.t
    public int g(int i5) {
        return this.f3575e.u(i5);
    }

    @Override // n1.t
    public int h(int i5, boolean z4) {
        return z4 ? this.f3575e.w(i5) : this.f3575e.o(i5);
    }

    @Override // n1.t
    public void i(p0.q0 q0Var, p0.o0 o0Var, float f5, p0.u1 u1Var, x1.j jVar, r0.g gVar, int i5) {
        int iC = E().c();
        u1.i iVarE = E();
        float fB = b();
        float fA = a();
        iVarE.f(o0Var, o0.k.d((Float.floatToRawIntBits(fA) & 4294967295L) | (Float.floatToRawIntBits(fB) << 32)), f5);
        iVarE.j(u1Var);
        iVarE.k(jVar);
        iVarE.i(gVar);
        iVarE.e(i5);
        G(q0Var);
        E().e(iC);
    }

    @Override // n1.t
    public int j() {
        return this.f3575e.l();
    }

    @Override // n1.t
    public float k(int i5) {
        return this.f3575e.t(i5);
    }

    @Override // n1.t
    public void l(p0.q0 q0Var, long j5, p0.u1 u1Var, x1.j jVar, r0.g gVar, int i5) {
        int iC = E().c();
        u1.i iVarE = E();
        iVarE.h(j5);
        iVarE.j(u1Var);
        iVarE.k(jVar);
        iVarE.i(gVar);
        iVarE.e(i5);
        G(q0Var);
        E().e(iC);
    }

    @Override // n1.t
    public void m(long j5, float[] fArr, int i5) {
        this.f3575e.a(m2.j(j5), m2.i(j5), fArr, i5);
    }

    @Override // n1.t
    public x1.h n(int i5) {
        return this.f3575e.x(this.f3575e.p(i5)) == 1 ? x1.h.f6044m : x1.h.f6045n;
    }

    @Override // n1.t
    public boolean o() {
        return this.f3575e.c();
    }

    @Override // n1.t
    public float p(int i5) {
        return this.f3575e.v(i5);
    }

    @Override // n1.t
    public float q() {
        return C(j() - 1);
    }

    @Override // n1.t
    public o0.g r(int i5) {
        if (!(i5 >= 0 && i5 <= this.f3576f.length())) {
            s1.a.a("offset(" + i5 + ") is out of bounds [0," + this.f3576f.length() + ']');
        }
        float fZ = o1.h1.z(this.f3575e, i5, false, 2, null);
        int iP = this.f3575e.p(i5);
        return new o0.g(fZ, this.f3575e.v(iP), fZ, this.f3575e.k(iP));
    }

    @Override // n1.t
    public int s(float f5) {
        return this.f3575e.q((int) f5);
    }

    @Override // n1.t
    public int t(int i5) {
        return this.f3575e.p(i5);
    }

    @Override // n1.t
    public float u() {
        return C(0);
    }

    @Override // n1.t
    public x1.h w(int i5) {
        return this.f3575e.E(i5) ? x1.h.f6045n : x1.h.f6044m;
    }

    @Override // n1.t
    public float x(int i5) {
        return this.f3575e.k(i5);
    }

    @Override // n1.t
    public float y(int i5) {
        return this.f3575e.s(i5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private a(u1.e r23, int r24, int r25, long r26) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.a.<init>(u1.e, int, int, long):void");
    }
}
