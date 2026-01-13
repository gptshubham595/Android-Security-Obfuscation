package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class r1 {

    /* renamed from: a, reason: collision with root package name */
    public x f3336a;

    /* renamed from: b, reason: collision with root package name */
    public int f3337b;

    /* renamed from: c, reason: collision with root package name */
    public a f3338c;

    /* renamed from: d, reason: collision with root package name */
    public o3.e f3339d;

    /* renamed from: e, reason: collision with root package name */
    public int f3340e;

    /* renamed from: f, reason: collision with root package name */
    public i.a0 f3341f;

    /* renamed from: g, reason: collision with root package name */
    public i.f0 f3342g;

    public r1(x xVar) {
        this.f3336a = xVar;
    }

    public static boolean a(e0 e0Var, i.f0 f0Var) {
        p3.g.c(e0Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        return !p3.g.a(e0Var.h().f3176f, f0Var.g(e0Var));
    }

    public final boolean b() {
        if (this.f3336a != null) {
            a aVar = this.f3338c;
            if (aVar != null ? aVar.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final o0 c(Object obj) {
        o0 o0VarR;
        x xVar = this.f3336a;
        return (xVar == null || (o0VarR = xVar.r(this, obj)) == null) ? o0.f3281d : o0VarR;
    }

    public final void d() {
        x xVar = this.f3336a;
        if (xVar != null) {
            xVar.f3403r = true;
            xVar.f3406u.g();
        }
        this.f3336a = null;
        this.f3341f = null;
        this.f3342g = null;
        this.f3339d = null;
    }

    public final void e(boolean z4) {
        int i4 = this.f3337b;
        this.f3337b = z4 ? i4 | 32 : i4 & (-33);
    }
}
