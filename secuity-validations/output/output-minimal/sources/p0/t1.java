package p0;

import android.graphics.Shader;
import p0.x0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class t1 extends o0 {

    /* renamed from: c, reason: collision with root package name */
    private z1 f4059c;

    /* renamed from: d, reason: collision with root package name */
    private long f4060d;

    /* renamed from: e, reason: collision with root package name */
    private float[] f4061e;

    public t1() {
        super(null);
        this.f4060d = o0.k.f3837b.a();
    }

    private final z1 c() {
        z1 z1Var = this.f4059c;
        if (z1Var != null) {
            return z1Var;
        }
        z1 z1Var2 = new z1();
        this.f4059c = z1Var2;
        return z1Var2;
    }

    @Override // p0.o0
    public final void a(long j5, k1 k1Var, float f5) {
        z1 z1VarC = this.f4059c;
        if (z1VarC == null || !o0.k.f(this.f4060d, j5)) {
            if (o0.k.i(j5)) {
                this.f4059c = null;
                this.f4060d = o0.k.f3837b.a();
                z1VarC = null;
            } else {
                z1VarC = c();
                float[] fArr = this.f4061e;
                if (fArr != null) {
                    z1VarC.d(fArr);
                }
                z1VarC.c(b(j5));
                this.f4059c = z1VarC;
                this.f4060d = j5;
            }
        }
        long jE = k1Var.e();
        x0.a aVar = x0.f4075b;
        if (!x0.l(jE, aVar.a())) {
            k1Var.C(aVar.a());
        }
        if (!v3.n.a(k1Var.G(), z1VarC != null ? z1VarC.a() : null)) {
            k1Var.F(z1VarC != null ? z1VarC.a() : null);
        }
        if (k1Var.d() == f5) {
            return;
        }
        k1Var.a(f5);
    }

    public abstract Shader b(long j5);
}
